/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.clauses;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.learn.XParameters;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.ShrinkableList;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.tree.Interval;
import org.chocosolver.util.objects.tree.IntervalTree;
import org.chocosolver.util.tools.ArrayUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import static org.chocosolver.util.ESat.FALSE;
import static org.chocosolver.util.ESat.TRUE;
import static org.chocosolver.util.ESat.UNDEFINED;

/**
 * A class to manage life of sclauses during resolution. TODO
 *
 * <p> Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 27/10/2016.
 */
public class ClauseStore extends Propagator<IntVar> {

    /**
     * Signed clause unique ID -- for toString() mainly
     */
    private static int SID = 1;

    /**
     * Solver that handles the clauses
     */
    private Solver mSolver;

    /**
     * List of current sclauses
     */
    private List<SignedClause> clauses;

    /**
     * List of current sclauses
     */
    private List<SignedClause> learnts;

    /**
     * Number of learnts signed clauses to not exceed
     */
    private final int nbMaxLearnts;

    /**
     * Ratio of clauses to keep on removal
     */
    private final double ratio;

    private final int domPerimeter;

    /**
     * Reference to the last learnt signed clause, for checking routine
     */
    private SignedClause last;

    private HashMap<IntVar, IntervalTree<Container>> watches;

    /**
     * Amount to bump clause with.
     */
    private double clauseInc = 1d;

    /**
     * Create a Nogood store connected to a model.
     *
     * @param mModel model to be connected with
     */
    ClauseStore(Model mModel) {
        super(new IntVar[] { mModel.intVar(0) }, PropagatorPriority.LINEAR, true, false);
        this.vars = new IntVar[0];
        this.mSolver = mModel.getSolver();
        this.nbMaxLearnts = model.getSettings().getNbMaxLearntClauses();
        this.ratio = model.getSettings().getRatioForClauseStoreReduction();
        this.domPerimeter = model.getSettings().getLearntClausesDominancePerimeter();
        this.clauses = new ArrayList<>();
        this.learnts = new ArrayList<>();
        last = null;
        this.watches = new HashMap<>();
        setActive0();
    }

    public int getNbClauses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbLearntClauses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(IntVar[] vars, IntIterableRangeSet[] ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void attach(Watcher w) {
        IntVar var = w.c.v(w.p);
        IntervalTree<Container> wm = watches.get(var);
        if (wm == null) {
            wm = new IntervalTree<>();
            watches.put(var, wm);
            this.addVariable(var);
        }
        Container ct = wm.get(w.c.l(w.p), w.c.u(w.p));
        if (ct == null) {
            ct = new Container(w.c.l(w.p), w.c.u(w.p));
            wm.insert(ct);
        }
        ct.add(w);
    }

    /**
     * Remove the nogood at position <i>idx</i>
     *
     * @param idx position of the nogood in {@link #learnts}.
     */
    private void remove(int idx) {
        SignedClause ng = learnts.remove(idx);
        mSolver.getEngine().dynamicDeletion(ng);
        // to remove it from watchers
        ng.pos[0] = ng.pos[1] = -1;
    }

    private void check(SignedClause ng) {
        if (mSolver.getDecisionPath().size() > 1) {
            // if at root node)
            // collect variables related to UNDEF lits.
            // If only one variable is concerned, then we can force the clause to filter.
            IntVar uni = null;
            int usl = 0;
            int fsl = 0;
            for (int i = 0; i < ng.pos.length; i++) {
                switch(ng.check(i)) {
                    case TRUE:
                        throw new SolverException("Learn a satisfied signed clause: " + ng);
                    case FALSE:
                        fsl++;
                        break;
                    case UNDEFINED:
                        if (usl == 0 && uni == null) {
                            uni = ng.mvars[i];
                            usl++;
                        } else if (usl > 0 && uni != ng.mvars[i]) {
                            uni = null;
                        }
                        break;
                }
            }
            if (fsl < ng.cardinality() - 1) {
                if (uni == null) {
                    throw new SolverException("Learn a weak clause (" + fsl + "/" + ng.cardinality() + ")");
                }
            }
            if (fsl == ng.cardinality()) {
                throw new SolverException("wrong clause asserting level");
            }
        }
    }

    public void forget() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void decayActivity() {
        // Increase the increment by 0.1%.  This introduces "activity
        // inflation", making all previous activity counts have less value.
        clauseInc *= 1.001;
        // If inflation has become too much, normalise all the activity
        // counts by scaling everything down by a factor of 1e20.
        if (clauseInc > 1e20) {
            clauseInc *= 1e-20;
            for (int i = 0; i < learnts.size(); i++) {
                learnts.get(i).activity *= 1e-20;
            }
        }
    }

    /**
     * Top level clean up. At root node, remove clauses entailed to true.
     */
    private void simplifyDB() {
        int size = learnts.size();
        for (int i = size - 1; i >= 0; i--) {
            SignedClause ng = learnts.get(i);
            if (ng.isNotLocked() && ng.isEntailed() == ESat.TRUE) {
                remove(i);
            }
        }
        if (size > learnts.size() && model.getSettings().warnUser()) {
            System.out.printf("Simplify DB: %d -> %d\n", size, learnts.size());
        }
    }

    /**
     * Remove sclauses with a lifespan greater than <i>lifespan</i> and which did not filtered in
     * the current branch.
     */
    private void reduceDB() {
        int size = learnts.size();
        if (size >= nbMaxLearnts) {
            learnts.sort(Comparator.comparingDouble(c -> -c.activity));
            long to = Math.round(ratio * size);
            for (int i = size - 1; i >= to; i--) {
                SignedClause ng = learnts.get(i);
                if (ng.isNotLocked() && ng != last) {
                    remove(i);
                }
            }
            if (size > learnts.size() && model.getSettings().warnUser()) {
                System.out.printf("Reduce DB: %d -> %d\n", size, learnts.size());
            }
            for (IntervalTree<Container> t : watches.values()) {
                Stack<Container> del = new Stack<>();
                for (Container c : t) {
                    c.watchers.removeIf(w -> !w.c.isConnected());
                    if (c.watchers.isEmpty()) {
                        del.push(c);
                    }
                }
                while (!del.isEmpty()) {
                    t.delete(del.pop());
                }
            }
        }
    }

    private void detectDominance() {
        int size = learnts.size();
        SignedClause ng0 = learnts.get(size - 1);
        for (int i = size - 2; i >= Math.max(0, size - domPerimeter - 1); i--) {
            SignedClause ng = learnts.get(i);
            if (ng.isNotLocked() && ng0.dominate(ng) > 0) {
                remove(i);
            }
        }
        if (size > learnts.size() && model.getSettings().warnUser()) {
            System.out.printf("Dominance DB: %d -> %d\n", size, learnts.size());
        }
    }

    public void printStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int idxVarInProp, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void sweep(Iterator<Container> it, IntVar v, int lb, int ub) {
        while (it.hasNext()) {
            checkCont(it.next(), v, lb, ub);
        }
    }

    private void checkCont(Container ct, IntVar v, int lb, int ub) {
        if (!ct.isActive())
            return;
        ESat check = check(lb, ub, ct.s, ct.e, v);
        if (check != UNDEFINED) {
            if (check == FALSE) {
                ct.sweepOnFalse();
            } else {
                ct.sweepOnTrue();
            }
            model.getEnvironment().save(ct::setActive);
            ct.setPassive();
        }
    }

    private final class Container implements Interval {

        int s, e;

        ShrinkableList<Watcher> watchers;

        boolean active = true;

        Container(int s, int e) {
            this.s = s;
            this.e = e;
            this.watchers = new ShrinkableList<>();
        }

        @Override
        public int start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int end() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void add(Watcher w) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isActive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setPassive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setActive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void sweepOnFalse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void sweepOnTrue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final class Watcher {

        int p;

        // clause watch by c.mvars[p]
        SignedClause c;

        Watcher(int p, SignedClause c) {
            this.p = p;
            this.c = c;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static PropagatorPriority computePriority(int nbvars) {
        if (nbvars == 2) {
            return PropagatorPriority.BINARY;
        } else if (nbvars == 3) {
            return PropagatorPriority.TERNARY;
        } else {
            return PropagatorPriority.LINEAR;
        }
    }

    private static ESat check(int lv, int uv, int l, int u, IntVar v) {
        if (l <= lv && uv <= u) {
            // v in [l,u]
            return ESat.TRUE;
        } else if (l > uv || lv > u || (v.hasEnumeratedDomain() && v.nextValue(l - 1) > u)) {
            // v does not intersect [l,u]
            return ESat.FALSE;
        }
        return ESat.UNDEFINED;
    }

    public class SignedClause extends Propagator<IntVar> {

        static final short LOCK = 4;

        /**
         * Free mask
         */
        private static final byte F0 = 0b00;

        /**
         * Mask that indicates pos[0] as false
         */
        private static final byte F1 = 0b01;

        /**
         * Mask that indicates pos[1] as false
         */
        protected static final byte F2 = 0b10;

        /**
         * Store which pos, among 0 and 1, are false
         */
        private byte FL;

        /**
         * List of variables this propagators deal with.
         */
        private final IntVar[] mvars;

        private final int[] bounds;

        /**
         * Literals of the clauses. Use to always get at position 0 a free literal.
         */
        private final int[] pos;

        private double activity = 0d;

        private int rawActivity = 0;

        private int id;

        SignedClause(IntVar[] vars, IntIterableRangeSet[] ranges) {
            super(new IntVar[] { vars[0], vars[0] }, computePriority(vars.length), false, false);
            this.vars = new IntVar[0];
            setActive0();
            this.id = SID++;
            // TODO: accurately select literals
            int size = 0;
            for (int i = 0; i < ranges.length; i++) {
                size += ranges[i].getNbRanges();
            }
            this.pos = ArrayUtils.array(0, size - 1);
            this.mvars = new IntVar[size];
            this.bounds = new int[size << 1];
            for (int i = 0, k = -1; i < ranges.length; i++) {
                for (int r = 0; r < ranges[i].getNbRanges(); r++) {
                    this.mvars[++k] = vars[i];
                    this.bounds[k << 1] = ranges[i].minOfRange(r);
                    this.bounds[(k << 1) + 1] = ranges[i].maxOfRange(r);
                }
            }
            if (ranges[0].getNbRanges() > 1) {
                //                 synchronize positions of var[0] and var[1]
                int nbr = ranges[0].getNbRanges();
                int p = this.pos[1];
                this.pos[1] = this.pos[nbr];
                this.pos[nbr] = p;
            }
        }

        public final int cardinality() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ESat check(int p) {
            return ClauseStore.check(mvars[p].getLB(), mvars[p].getUB(), bounds[p << 1], bounds[(p << 1) + 1], mvars[p]);
        }

        private boolean restrict(int p) throws ContradictionException {
            return mvars[p].updateBounds(bounds[p << 1], bounds[(p << 1) + 1], this);
        }

        public final boolean isConnected() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("Duplicates")
        public final void propagate(int evtmask) throws ContradictionException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Detect hidden "unit under assignment" case.
         * This is supposed to be called only at coarse propagation (so mainly on backtrack).
         * It collects variables related to UNDEF lits.
         * If only one variable is concerned, then we can force the clause to filter.
         * @throws ContradictionException not supposed to happen
         */
        private void detectHiddenUUA() throws ContradictionException {
            IntVar one = null;
            IntIterableRangeSet set = new IntIterableRangeSet();
            fl: for (int i = 0; i < pos.length; i++) {
                switch(check(i)) {
                    case UNDEFINED:
                        if (one == null || one == mvars[i]) {
                            one = mvars[i];
                            set.addBetween(bounds[i << 1], bounds[(i << 1) + 1]);
                        } else {
                            one = null;
                            break fl;
                        }
                        break;
                    case TRUE:
                        one = null;
                        break fl;
                }
            }
            if (one != null) {
                if (one.removeAllValuesBut(set, this)) {
                    setPassiveAndLock();
                } else
                    setPassive();
            }
        }

        /**
         * Condition: at least one lit is false and none is true among l0 and l1.
         */
        private void propagateClause() throws ContradictionException {
            int k = 2;
            int to = pos.length;
            do {
                int p;
                if ((FL & F2) != 0) {
                    p = 1;
                    FL ^= F2;
                } else {
                    p = 0;
                    FL ^= F1;
                }
                // assertion: p is false
                int l0 = pos[0];
                int l1 = pos[1];
                if (p == 0) {
                    // Make sure the false literal is pos[1]:
                    int t = l0;
                    pos[0] = l0 = l1;
                    pos[1] = l1 = t;
                }
                // Look for new watch:
                boolean cont = false;
                for (; k < to; k++) {
                    int l = pos[k];
                    ESat b = check(l);
                    if (b != FALSE) {
                        // update watcher -- preserve the operations order
                        // remove current watcher
                        //                        detach(this, pos[1]); // useless, will be removed later on
                        pos[1] = l;
                        pos[k] = pos[--to];
                        pos[to] = l1;
                        attach(new Watcher(l, this));
                        if (b == TRUE) {
                            setPassive();
                            FL = F0;
                            assert this.isEntailed() == TRUE;
                            return;
                        }
                        cont = true;
                        break;
                    }
                }
                // Did not find watch -- clause is unit under assignment:
                if (!cont) {
                    FL = F0;
                    if (restrict(l0)) {
                        assert this.isEntailed() == TRUE;
                        setPassiveAndLock();
                        return;
                    } else {
                        assert this.isEntailed() != FALSE;
                    }
                }
            } while (FL != F0);
        }

        private void setPassiveAndLock() {
            state = LOCK;
            model.getEnvironment().save(operations[ACTIVE]);
        }

        int getNbFalsified() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int getNbSatisfied() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isNotLocked() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        IntVar v(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int l(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int u(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final int dominate(SignedClause cj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Considering |ci| < |cj|, test if ci outshines cj.
         *
         * @param ci a clause
         * @param cj another clause
         * @return 1 if ci outshines cj, 0 otherwise
         * @implSpec variables, in each clause, are supposed to be sorted wrt to increasing ID.
         */
        private int outhsine0(SignedClause ci, SignedClause cj) {
            int[] idx = { 0, 0 };
            boolean outs = true;
            while (idx[0] <= ci.mvars.length - 1 && idx[1] <= cj.mvars.length - 1 && outs) {
                int idi = ci.mvars[idx[0]].getId();
                int idj = cj.mvars[idx[1]].getId();
                if (idi == idj) {
                    outs = includedIn(ci, cj, idi, idj, idx);
                } else if (idj < idi) {
                    idx[1]++;
                    outs = idx[1] >= idx[0];
                } else {
                    outs = false;
                }
            }
            return outs ? 1 : 0;
        }

        /**
         * Considering two clauses with same cardinality, check which one outshines the other, if
         * any.
         *
         * @param ci a clause
         * @param cj another clause
         * @return 1, 0 or -1 as ci outshines cj, ci and cj are incomparable or cj oushines ci.
         * @implSpec variables, in each clause, are supposed to be sorted wrt to increasing ID.
         */
        private int outhsine1(SignedClause ci, SignedClause cj) {
            int k = ci.mvars.length - 1;
            int outi = 0, outj = 0;
            byte skip = 0b00;
            while (k >= 0 && skip < 0b11) {
                int idi = ci.mvars[k].getId();
                int idj = cj.mvars[k].getId();
                if (idi == idj) {
                    if (outi >= outj && cj.l(k) <= ci.l(k) && ci.u(k) <= cj.u(k)) {
                        outi++;
                    } else {
                        skip |= 0b01;
                    }
                    if (outj >= outi - 1 && /* -1: because of previous condition */
                    ci.l(k) <= cj.l(k) && cj.u(k) <= ci.u(k)) {
                        outj++;
                    } else {
                        skip |= 0b10;
                    }
                    k--;
                } else
                    break;
            }
            if (outi == ci.mvars.length) {
                return 1;
            } else if (outj == cj.mvars.length) {
                return -1;
            }
            return 0;
        }

        boolean includedIn(SignedClause ci, SignedClause cj, int idi, int idj, int[] idx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public final ESat isEntailed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
