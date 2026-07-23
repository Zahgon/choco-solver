/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.automata;

import gnu.trove.iterator.TIntIterator;
import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.set.hash.TIntHashSet;
import gnu.trove.stack.TIntStack;
import gnu.trove.stack.array.TIntArrayStack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.constraints.nary.automata.FA.ICostAutomaton;
import org.chocosolver.solver.constraints.nary.automata.FA.utils.Bounds;
import org.chocosolver.solver.constraints.nary.automata.FA.utils.ICounter;
import org.chocosolver.solver.constraints.nary.automata.structure.Node;
import org.chocosolver.solver.constraints.nary.automata.structure.multicostregular.FastPathFinder;
import org.chocosolver.solver.constraints.nary.automata.structure.multicostregular.StoredDirectedMultiGraph;
import org.chocosolver.solver.constraints.nary.automata.structure.regular.Arc;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.events.PropagatorEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.iterators.DisposableIntIterator;
import org.chocosolver.util.objects.StoredIndexedBipartiteSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableBitSet;
import org.chocosolver.util.procedure.UnaryIntProcedure;
import org.chocosolver.util.tools.ArrayUtils;
import org.jgrapht.graph.DirectedMultigraph;

/**
 * Created by IntelliJ IDEA.
 * User: julien          S
 * Date: Jul 16, 2008
 * Time: 5:56:50 PM
 * <p/>
 * Multi-Cost-Regular is a propagator for the constraint ensuring that, given :
 * an automaton Pi;
 * a sequence of domain variables X;
 * a set of bound variables Z;
 * a assignment cost matrix for each bound variable C;
 * <p/>
 * The word formed by the sequence of assigned variables is accepted by Pi;
 * for each z^k in Z, sum_i(C_i(x_k)k) = z^k
 * <p/>
 * AC is NP hard for such a constraint.
 * The propagation is based on a Lagrangian Relaxation approach of the underlying
 * Resource constrained  shortest/longest path problems
 */
public final class PropMultiCostRegular extends Propagator<IntVar> {

    private static final boolean DEBUG = false;

    /**
     * Maximum number of iteration during a bound computation
     */
    public static final int MAXBOUNDITER = 10;

    /**
     * Maximum number of non improving iteration while computing a bound
     */
    public static final int MAXNONIMPROVEITER = 15;

    /**
     * Constant coefficient of the lagrangian relaxation
     */
    public static final double U0 = 10.0;

    /**
     * Lagrangian multiplier decreasing factor
     */
    public static final double RO = 0.7;

    /**
     * Map to retrieve rapidly the index of a given variable.
     */
    public final TObjectIntHashMap<IntVar> map;

    /**
     * Decision variables
     */
    private final IntVar[] vs;

    private final int offset;

    /**
     * Cost variables
     */
    private final IntVar[] z;

    /**
     * The finite automaton which defines the regular language the variable sequence must belong
     */
    private final ICostAutomaton pi;

    /**
     * Layered graph of the unfolded automaton
     */
    private StoredDirectedMultiGraph graph;

    /**
     * Boolean array which record whether a bound has been modified by the propagator
     */
    private final boolean[] modifiedBound;

    /**
     * Lagrangian multiplier container to compute an UB
     */
    private final double[] uUb;

    /**
     * Lagrangian multiplier container to compute a LB
     */
    private final double[] uLb;

    /**
     * Instance of the class containing all path finding algorithms
     * Also contains graph filtering algorithms
     */
    private FastPathFinder slp;

    /**
     * Store the number of resources = z.length
     */
    private final int nbR;

    /**
     * Stack to store removed edges index, for delayed update
     */
    private final TIntStack toRemove;

    private final TIntStack[] toUpdateLeft;

    private final TIntStack[] toUpdateRight;

    private int lastWorld = -1;

    private long lastNbOfBacktracks = -1;

    private long lastNbOfRestarts = -1;

    private TIntHashSet boundUpdate;

    private boolean computed;

    private final IIntDeltaMonitor[] idms;

    private final RemProc rem_proc;

    public final double _MCR_DECIMAL_PREC;

    private final IntIterableBitSet vrms;

    /**
     * Constructs a multi-cost-regular propagator
     *
     * @param variables     decision variables
     * @param costvariables cost variables
     * @param cauto         finite automaton with costs
     */
    public PropMultiCostRegular(IntVar[] variables, final IntVar[] costvariables, ICostAutomaton cauto, double precision) {
        super(ArrayUtils.append(variables, costvariables), PropagatorPriority.CUBIC, true);
        _MCR_DECIMAL_PREC = precision;
        this.vs = Arrays.copyOfRange(vars, 0, variables.length);
        this.offset = vs.length;
        this.z = Arrays.copyOfRange(vars, offset, vars.length);
        this.nbR = this.z.length - 1;
        this.idms = new IIntDeltaMonitor[this.vars.length];
        for (int i = 0; i < this.vars.length; i++) {
            idms[i] = this.vars[i].monitorDelta(this);
        }
        this.modifiedBound = new boolean[] { true, true };
        this.uUb = new double[2 * nbR];
        this.uLb = new double[2 * nbR];
        this.map = new TObjectIntHashMap<>();
        for (int i = 0; i < vars.length; i++) {
            this.map.put(vars[i], i);
        }
        this.toRemove = new TIntArrayStack();
        this.toUpdateLeft = new TIntArrayStack[nbR + 1];
        this.toUpdateRight = new TIntArrayStack[nbR + 1];
        for (int i = 0; i <= nbR; i++) {
            this.toUpdateLeft[i] = new TIntArrayStack();
            this.toUpdateRight[i] = new TIntArrayStack();
        }
        this.boundUpdate = new TIntHashSet();
        this.pi = cauto;
        rem_proc = new RemProc(this);
        vrms = new IntIterableBitSet();
    }

    @Override
    public int getPropagationConditions(int vIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initialize() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int varIdx, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private void initGraph() {
        int aid = 0;
        int nid = 0;
        int[] offsets = new int[offset];
        int[] sizes = new int[offset];
        int[] starts = new int[offset];
        int totalSizes = 0;
        starts[0] = 0;
        for (int i = 0; i < offset; i++) {
            offsets[i] = vs[i].getLB();
            sizes[i] = vs[i].getUB() - vs[i].getLB() + 1;
            if (i > 0)
                starts[i] = sizes[i - 1] + starts[i - 1];
            totalSizes += sizes[i];
        }
        DirectedMultigraph<Node, Arc> graph;
        int n = offset;
        graph = new DirectedMultigraph<>(null, null, false);
        ArrayList<HashSet<Arc>> tmp = new ArrayList<>(totalSizes);
        for (int i = 0; i < totalSizes; i++) {
            tmp.add(new HashSet<>());
        }
        int i, j, k;
        TIntIterator layerIter;
        TIntIterator qijIter;
        ArrayList<TIntHashSet> layer = new ArrayList<>();
        TIntHashSet[] tmpQ = new TIntHashSet[totalSizes];
        // DLList[vars.length+1];
        for (i = 0; i <= n; i++) {
            // = new DLList(nbNodes);
            layer.add(new TIntHashSet());
        }
        //forward pass, construct all paths described by the automaton for word of length nbVars.
        layer.get(0).add(pi.getInitialState());
        TIntHashSet nexts = new TIntHashSet();
        for (i = 0; i < n; i++) {
            int UB = vs[i].getUB();
            for (j = vs[i].getLB(); j <= UB; j = vs[i].nextValue(j)) {
                //getIterator();
                layerIter = layer.get(i).iterator();
                while (layerIter.hasNext()) {
                    k = layerIter.next();
                    nexts.clear();
                    pi.delta(k, j, nexts);
                    TIntIterator it = nexts.iterator();
                    for (; it.hasNext(); ) {
                        int succ = it.next();
                        layer.get(i + 1).add(succ);
                    }
                    if (!nexts.isEmpty()) {
                        int idx = starts[i] + j - offsets[i];
                        if (tmpQ[idx] == null)
                            tmpQ[idx] = new TIntHashSet();
                        tmpQ[idx].add(k);
                    }
                }
            }
        }
        //removing reachable non accepting states
        layerIter = layer.get(n).iterator();
        while (layerIter.hasNext()) {
            k = layerIter.next();
            if (pi.isNotFinal(k)) {
                layerIter.remove();
            }
        }
        //backward pass, removing arcs that does not lead to an accepting state
        int nbNodes = pi.getNbStates();
        BitSet mark = new BitSet(nbNodes);
        Node[] in = new Node[pi.getNbStates() * (n + 1)];
        Node tink = new Node(pi.getNbStates() + 1, n + 1, nid++);
        graph.addVertex(tink);
        for (i = n - 1; i >= 0; i--) {
            mark.clear(0, nbNodes);
            int UB = vs[i].getUB();
            for (j = vs[i].getLB(); j <= UB; j = vs[i].nextValue(j)) {
                int idx = starts[i] + j - offsets[i];
                TIntHashSet l = tmpQ[idx];
                if (l != null) {
                    qijIter = l.iterator();
                    while (qijIter.hasNext()) {
                        k = qijIter.next();
                        nexts.clear();
                        pi.delta(k, j, nexts);
                        if (nexts.size() > 1)
                            System.err.println("STOP");
                        boolean added = false;
                        for (TIntIterator it = nexts.iterator(); it.hasNext(); ) {
                            int qn = it.next();
                            if (layer.get(i + 1).contains(qn)) {
                                added = true;
                                Node a = in[i * pi.getNbStates() + k];
                                if (a == null) {
                                    a = new Node(k, i, nid++);
                                    in[i * pi.getNbStates() + k] = a;
                                    graph.addVertex(a);
                                }
                                Node b = in[(i + 1) * pi.getNbStates() + qn];
                                if (b == null) {
                                    b = new Node(qn, i + 1, nid++);
                                    in[(i + 1) * pi.getNbStates() + qn] = b;
                                    graph.addVertex(b);
                                }
                                Arc arc = new Arc(a, b, j, aid++);
                                graph.addEdge(a, b, arc);
                                tmp.get(idx).add(arc);
                                mark.set(k);
                            }
                        }
                        if (!added)
                            qijIter.remove();
                    }
                }
            }
            layerIter = layer.get(i).iterator();
            // If no more arcs go out of a given state in the layer, then we remove the state from that layer
            while (layerIter.hasNext()) if (!mark.get(layerIter.next()))
                layerIter.remove();
        }
        TIntHashSet th = new TIntHashSet();
        int[][] intLayer = new int[n + 2][];
        for (k = 0; k < pi.getNbStates(); k++) {
            Node o = in[n * pi.getNbStates() + k];
            {
                if (o != null) {
                    Arc a = new Arc(o, tink, 0, aid++);
                    graph.addEdge(o, tink, a);
                }
            }
        }
        for (i = 0; i <= n; i++) {
            th.clear();
            for (k = 0; k < pi.getNbStates(); k++) {
                Node o = in[i * pi.getNbStates() + k];
                if (o != null) {
                    th.add(o.id);
                }
            }
            intLayer[i] = th.toArray();
        }
        intLayer[n + 1] = new int[] { tink.id };
        if (intLayer[0].length > 0) {
            IEnvironment environment = model.getEnvironment();
            this.graph = new StoredDirectedMultiGraph(environment, graph, intLayer, starts, offsets, totalSizes, pi, z);
            this.graph.makePathFinder();
        }
    }

    private void filter() throws ContradictionException {
        checkWorld();
        this.delayedBoundUpdate();
        this.delayedGraphUpdate();
        this.modifiedBound[0] = true;
        this.modifiedBound[1] = true;
        this.computeSharpBounds();
        assert (toRemove.size() == 0);
        assert (check());
        assert (isGraphConsistent());
    }

    protected void updateUpperBound() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateLowerBound() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean prefilter() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterDown(final double realsp) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterUp(final double reallp) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkWorld() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void delayedGraphUpdate() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeSharpBounds() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean remContains(int e) {
        int[] element = toRemove.toArray();
        for (int i = 0; i < toRemove.size(); i++) if (element[i] == e)
            return true;
        return false;
    }

    private void checkBounds() throws ContradictionException {
        List<ICounter> counters = pi.getCounters();
        int nbCounters = pi.getNbResources();
        for (int i = 0; i < nbCounters; i++) {
            IntVar z = this.z[i];
            Bounds bounds = counters.get(i).bounds();
            //, false);
            z.updateBounds(bounds.min.value, bounds.max.value, this);
        }
    }

    private void delayedBoundUpdate() throws ContradictionException {
        if (!computed && boundUpdate.size() > 0) {
            this.getGraph().delayedBoundUpdate(toRemove, z, boundUpdate.toArray());
            boundUpdate.clear();
        }
    }

    public void rebuildCostRegInfo() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean needPropagation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGraphConsistent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final StoredDirectedMultiGraph getGraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getRegret(int layer, int value, int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSatisfied() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean check(int[] word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinPathCostForAssignment(int col, int val, int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getMinMaxPathCostForAssignment(int col, int val, int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinPathCost(int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] getInstantiatedLayerCosts(int layer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forcePathRecomputation() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class RemProc implements UnaryIntProcedure<Integer> {

        private final PropMultiCostRegular p;

        private int idxVar;

        public RemProc(PropMultiCostRegular p) {
            this.p = p;
        }

        @Override
        public UnaryIntProcedure set(Integer idxVar) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void execute(int i) throws ContradictionException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
