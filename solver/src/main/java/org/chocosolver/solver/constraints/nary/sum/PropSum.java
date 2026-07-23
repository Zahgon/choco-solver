/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.sum;

import static org.chocosolver.solver.constraints.Operator.EQ;
import static org.chocosolver.solver.constraints.Operator.GE;
import static org.chocosolver.solver.constraints.Operator.LE;
import org.chocosolver.solver.constraints.Operator;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.constraints.nary.clauses.ClauseBuilder;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;

/**
 * A propagator for SUM(x_i) o b
 * <br/>
 * Based on "Bounds Consistency Techniques for Long Linear Constraint" </br>
 * W. Harvey and J. Schimpf
 * <p>
 *
 * @author Charles Prud'homme
 * @since 18/03/11
 */
public class PropSum extends Propagator<IntVar> {

    /**
     * The position of the last positive coefficient
     */
    protected final int pos;

    /**
     * Number of variables
     */
    protected final int l;

    /**
     * Bound to respect
     */
    protected final int b;

    /**
     * Variability of each variable (ie domain amplitude)
     */
    protected final int[] I;

    /**
     * Stores the maximal variability
     */
    protected int maxI;

    /**
     * SUm of lower bounds
     */
    protected int sumLB;

    /**
     * Sum of upper bounds
     */
    protected int sumUB;

    /**
     * The operator among EQ, LE, GE and NE
     */
    protected final Operator o;

    /**
     * Creates a sum propagator: SUM(x_i) o b
     * Coefficients are induced by <code>pos</code>:
     * those before <code>pos</code> (included) are equal to 1,
     * the other ones are equal to -1.
     *
     * @param variables list of integer variables
     * @param pos position of the last positive coefficient
     * @param o operator amng EQ, LE, GE and NE
     * @param b bound to respect
     */
    public PropSum(IntVar[] variables, int pos, Operator o, int b) {
        this(variables, pos, o, b, computePriority(variables.length), false);
    }

    PropSum(IntVar[] variables, int pos, Operator o, int b, PropagatorPriority priority, boolean reactOnFineEvent) {
        super(variables, priority, reactOnFineEvent);
        this.pos = pos;
        this.o = o;
        this.b = b;
        l = variables.length;
        I = new int[l];
        maxI = 0;
    }

    protected static PropagatorPriority computePriority(int nbvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPropagationConditions(int vIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prepare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filter() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnEq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnLeq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnGeq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnNeq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ESat check(int sumLB, int sumUB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void doExplain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void doExplainGlobalFailure(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int F, int E) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void explainGlobal(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int F, int E) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int nb(Operator co) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Operator nop(Operator co) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PropSum opposite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
