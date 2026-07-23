/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.automata.structure.multicostregular;

import gnu.trove.set.hash.TIntHashSet;
import gnu.trove.stack.TIntStack;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Set;
import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.nary.automata.FA.ICostAutomaton;
import org.chocosolver.solver.constraints.nary.automata.structure.Node;
import org.chocosolver.solver.constraints.nary.automata.structure.regular.Arc;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.iterators.DisposableIntIterator;
import org.chocosolver.util.objects.StoredIndexedBipartiteSetWithOffset;
import org.jgrapht.graph.DirectedMultigraph;

/**
 * Created by IntelliJ IDEA.
 * User: julien
 * Mail: julien.menana{at}emn.fr
 * Date: Nov 4, 2009
 * Time: 1:07:19 PM
 */
public class StoredDirectedMultiGraph {

    private int[] starts;

    private int[] offsets;

    public int sourceIndex;

    public int tinIndex;

    public int nbR;

    private StoredIndexedBipartiteSetWithOffset[] supports;

    public StoredIndexedBipartiteSetWithOffset[] layers;

    private FastPathFinder pf;

    public BitSet inStack;

    private IntVar[] z;

    public Nodes GNodes;

    public Arcs GArcs;

    public void delayedBoundUpdate(TIntStack toRemove, IntVar[] z, int... dim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class Nodes {

        public int[] states;

        public int[] layers;

        public StoredIndexedBipartiteSetWithOffset[] outArcs;

        public StoredIndexedBipartiteSetWithOffset[] inArcs;

        public int[] nextSP;

        public int[] prevSP;

        public int[] nextLP;

        public int[] prevLP;

        public double[] spfs;

        public double[] spft;

        public double[] lpfs;

        public double[] lpft;

        public int[][] nextSPI;

        public int[][] prevSPI;

        public int[][] nextLPI;

        public int[][] prevLPI;

        public double[][] spfsI;

        public double[][] spftI;

        public double[][] lpfsI;

        public double[][] lpftI;
    }

    public class Arcs {

        public int[] values;

        public int[] dests;

        public int[] origs;

        public double[][] originalCost;

        public double[] temporaryCost;
    }

    public StoredDirectedMultiGraph(IEnvironment environment, DirectedMultigraph<Node, Arc> graph, int[][] layers, int[] starts, int[] offsets, int supportLength, ICostAutomaton pi, IntVar[] z) {
        this.nbR = pi.getNbResources();
        this.z = z;
        this.starts = starts;
        this.offsets = offsets;
        this.layers = new StoredIndexedBipartiteSetWithOffset[layers.length];
        for (int i = 0; i < layers.length; i++) {
            this.layers[i] = new StoredIndexedBipartiteSetWithOffset(environment, layers[i]);
        }
        this.sourceIndex = layers[0][0];
        this.tinIndex = layers[layers.length - 1][0];
        this.GNodes = new Nodes();
        this.GArcs = new Arcs();
        TIntHashSet[] sups = new TIntHashSet[supportLength];
        this.supports = new StoredIndexedBipartiteSetWithOffset[supportLength];
        Set<Arc> arcs = graph.edgeSet();
        //environment.makeBitSet(arcs.size());
        this.inStack = new BitSet(arcs.size());
        GArcs.values = new int[arcs.size()];
        GArcs.dests = new int[arcs.size()];
        GArcs.origs = new int[arcs.size()];
        GArcs.originalCost = new double[arcs.size()][nbR];
        GArcs.temporaryCost = new double[arcs.size()];
        for (Arc a : arcs) {
            GArcs.values[a.id] = a.value;
            GArcs.dests[a.id] = a.dest.id;
            GArcs.origs[a.id] = a.orig.id;
            int state = a.orig.state;
            int layer = a.orig.layer;
            for (int r = 0; r < nbR; r++) {
                GArcs.originalCost[a.id][r] = layer < layers.length - 2 ? pi.getCostByResourceAndState(layer, a.value, r, state) : 0.0;
            }
            if (a.orig.layer < starts.length) {
                int idx = starts[a.orig.layer] + a.value - offsets[a.orig.layer];
                if (sups[idx] == null)
                    sups[idx] = new TIntHashSet();
                sups[idx].add(a.id);
            }
        }
        for (int i = 0; i < sups.length; i++) {
            if (sups[i] != null)
                supports[i] = new StoredIndexedBipartiteSetWithOffset(environment, sups[i].toArray());
        }
        Set<Node> nodes = graph.vertexSet();
        GNodes.outArcs = new StoredIndexedBipartiteSetWithOffset[nodes.size()];
        GNodes.inArcs = new StoredIndexedBipartiteSetWithOffset[nodes.size()];
        GNodes.layers = new int[nodes.size()];
        GNodes.states = new int[nodes.size()];
        GNodes.prevLP = new int[nodes.size()];
        Arrays.fill(GNodes.prevLP, Integer.MIN_VALUE);
        GNodes.nextLP = new int[nodes.size()];
        Arrays.fill(GNodes.nextLP, Integer.MIN_VALUE);
        GNodes.prevSP = new int[nodes.size()];
        Arrays.fill(GNodes.prevSP, Integer.MIN_VALUE);
        GNodes.nextSP = new int[nodes.size()];
        Arrays.fill(GNodes.nextSP, Integer.MIN_VALUE);
        GNodes.lpfs = new double[nodes.size()];
        GNodes.lpft = new double[nodes.size()];
        GNodes.spfs = new double[nodes.size()];
        GNodes.spft = new double[nodes.size()];
        GNodes.lpfsI = new double[nodes.size()][nbR];
        GNodes.lpftI = new double[nodes.size()][nbR];
        GNodes.spfsI = new double[nodes.size()][nbR];
        GNodes.spftI = new double[nodes.size()][nbR];
        GNodes.prevLPI = new int[nodes.size()][nbR];
        GNodes.nextLPI = new int[nodes.size()][nbR];
        GNodes.prevSPI = new int[nodes.size()][nbR];
        GNodes.nextSPI = new int[nodes.size()][nbR];
        for (int k = 0; k < nbR; k++) {
            Arrays.fill(GNodes.prevLPI[k], Integer.MIN_VALUE);
            Arrays.fill(GNodes.nextLPI[k], Integer.MIN_VALUE);
            Arrays.fill(GNodes.prevSPI[k], Integer.MIN_VALUE);
            Arrays.fill(GNodes.nextSPI[k], Integer.MIN_VALUE);
        }
        for (Node n : nodes) {
            GNodes.layers[n.id] = n.layer;
            GNodes.states[n.id] = n.state;
            int i;
            Set<Arc> outarc = graph.outgoingEdgesOf(n);
            if (!outarc.isEmpty()) {
                int[] out = new int[outarc.size()];
                i = 0;
                for (Arc a : outarc) {
                    out[i++] = a.id;
                }
                GNodes.outArcs[n.id] = new StoredIndexedBipartiteSetWithOffset(environment, out);
            }
            Set<Arc> inarc = graph.incomingEdgesOf(n);
            if (!inarc.isEmpty()) {
                int[] in = new int[inarc.size()];
                i = 0;
                for (Arc a : inarc) {
                    in[i++] = a.id;
                }
                GNodes.inArcs[n.id] = new StoredIndexedBipartiteSetWithOffset(environment, in);
            }
        }
    }

    public final void makePathFinder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final StoredIndexedBipartiteSetWithOffset getUBport(int i, int j) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final FastPathFinder getPathFinder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeArc(int arcId, TIntStack toRemove, TIntStack[] updateLeft, TIntStack[] updateRight, Propagator<IntVar> propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateRight(TIntStack updateRight, TIntStack toRemove, int dim, boolean[] modBound, Propagator<IntVar> propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateLeft(TIntStack updateLeft, TIntStack toRemove, int dim, boolean[] modBound, Propagator<IntVar> propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final BitSet getInStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isInStack(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setInStack(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRegret(int layer, int value, int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinPathCostForAssignment(int layer, int value, int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int[] minmax = new int[2];

    public int[] getMinMaxPathCostForAssignment(int layer, int value, int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] getInstantiatedLayerCosts(int layer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinPathCost(int... resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
