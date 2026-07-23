/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.cumulative;

import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.events.PropagatorEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetFactory;
import org.chocosolver.util.objects.setDataStructures.SetType;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.tools.ArrayUtils;
import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Cumulative propagator
 * Performs energy checking and mandatory part based filtering
 * BEWARE : not idempotent, use two propagators to get the fix point
 *
 * @author Jean-Guillaume Fages
 * @since 31/01/13
 */
public class PropCumulative extends Propagator<IntVar> {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    protected final int n;

    protected final IntVar[] s, d, e, h;

    protected final IntVar capa;

    protected CumulFilter[] filters;

    protected ISet allTasks;

    protected final IStateInt lastCapaMax;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * protected constructor, should not be called by a user
     */
    protected PropCumulative(IntVar[] s, IntVar[] d, IntVar[] e, IntVar[] h, IntVar capa, boolean reactToFineEvt, CumulFilter... filters) {
        super(ArrayUtils.append(s, d, e, h, new IntVar[] { capa }), PropagatorPriority.QUADRATIC, reactToFineEvt);
        this.n = s.length;
        if (!(n == d.length && n == e.length && n == h.length)) {
            throw new UnsupportedOperationException();
        }
        this.s = Arrays.copyOfRange(vars, 0, n);
        this.d = Arrays.copyOfRange(vars, n, n * 2);
        this.e = Arrays.copyOfRange(vars, n * 2, n * 3);
        this.h = Arrays.copyOfRange(vars, n * 3, n * 4);
        this.capa = this.vars[4 * n];
        this.filters = filters;
        lastCapaMax = model.getEnvironment().makeInt(capa.getUB() + 1);
        allTasks = SetFactory.makeStoredSet(SetType.BIPARTITESET, 0, getModel());
        for (int t = 0; t < n; t++) {
            allTasks.add(t);
        }
    }

    /**
     * Classical cumulative propagator
     *
     * @param s       start 		variables
     * @param d       duration	variables
     * @param e       end			variables
     * @param h       height		variables
     * @param capa    capacity	variable
     *                (only reacts to instantiation events)
     * @param filters filtering algorithm to use
     */
    public PropCumulative(IntVar[] s, IntVar[] d, IntVar[] e, IntVar[] h, IntVar capa, CumulFilter... filters) {
        this(s, d, e, h, capa, false, filters);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public int getPropagationConditions(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void propIni() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateMaxCapa() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filter(ISet tasks) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private IntVar pivotDuration(int[] ind, IntVar pivot) {
        IntVar duration = pivot;
        for (int i : ind) {
            if (vars[i] == pivot) {
                duration = vars[i + n];
            }
        }
        return duration;
    }

    private int getInd(IntVar pivot) {
        int ind = -1;
        for (int i = 0; i < vars.length; i++) {
            if (vars[i] == pivot) {
                ind = i;
            }
        }
        if (ind == -1) {
            throw new UnsupportedOperationException("Unfindable variable ");
        }
        return ind;
    }

    private void explainInc(ExplanationForSignedClause e, ValueSortedMap<IntVar> front, Implications ig, IntVar pivot, int[] indS, int[] indD, int[] indE, int val) {
        boolean flag = false;
        for (int i : indS) {
            if (ig.getDomainAt(front.getValue(pivot)).min() >= (val - ig.getDomainAt(front.getValue(pivotDuration(indD, pivot))).min()) && ig.getDomainAt(front.getValue(vars[i])).min() >= (val - ig.getDomainAt(front.getValue(vars[indD[i]])).min()) && ig.getDomainAt(front.getValue(vars[i])).max() < val) {
                IntIterableRangeSet set = e.getRootSet(vars[i]);
                set.removeBetween(val - ig.getDomainAt(front.getValue(vars[indD[i]])).min(), val - 1);
                e.addLiteral(vars[i], set, false);
                flag = true;
            }
        }
        if (flag) {
            IntIterableRangeSet set = e.getRootSet(pivot);
            //pivot apparais 2 fois, on fais l'union des sets
            set.removeBetween(val - ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min(), val - 1);
            e.addLiteral(pivot, set, true);
        }
    }

    private void explainDec(ExplanationForSignedClause e, ValueSortedMap<IntVar> front, Implications ig, IntVar pivot, int[] indS, int[] indD, int[] indE, int val) {
        boolean flag = false;
        for (int i : indS) {
            if (ig.getDomainAt(front.getValue(pivot)).min() < (val + ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min()) && ig.getDomainAt(front.getValue(vars[i])).min() >= (val - ig.getDomainAt(front.getValue(vars[indD[i]])).min() + ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min()) && ig.getDomainAt(front.getValue(vars[i])).max() < (val + ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min())) {
                IntIterableRangeSet set = e.getRootSet(vars[i]);
                set.removeBetween(val - ig.getDomainAt(front.getValue(vars[indD[i]])).min() + ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min(), val + ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min() - 1);
                e.addLiteral(vars[i], set, false);
                flag = true;
            }
        }
        if (flag) {
            IntIterableRangeSet set = e.getRootSet(pivot);
            //pivot apparais 2 fois, on fais l'union des sets
            set.removeBetween(val, val + ig.getDomainAt(front.getValue(pivotDuration(indS, pivot))).min() - 1);
            e.addLiteral(pivot, set, true);
        }
    }

    @Override
    public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
