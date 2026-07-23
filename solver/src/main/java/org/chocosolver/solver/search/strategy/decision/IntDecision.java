/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.decision;

import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperator;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperatorFactory;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.PoolManager;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils;
import java.util.function.Consumer;

/**
 * A decision based on a {@link IntVar}
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 2 juil. 2010
 */
public class IntDecision extends Decision<IntVar> {

    private static final long serialVersionUID = 4319290465131546449L;

    /**
     * The decision value
     */
    private int value;

    /**
     * The assignment operator
     */
    private DecisionOperator<IntVar> assignment;

    /**
     * Decision pool manager, to recycle decisions
     */
    transient private final PoolManager<IntDecision> poolManager;

    /**
     * Create an decision based on an {@link IntVar}
     * @param poolManager decision pool manager, to recycle decisions
     */
    public IntDecision(PoolManager<IntDecision> poolManager) {
        super(2);
        this.poolManager = poolManager;
    }

    @Override
    public Integer getDecisionValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(IntVar v, int value, DecisionOperator<IntVar> assignment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public void reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void free() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntDecision duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEquivalentTo(Decision dec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DecisionOperator<IntVar> getDecOp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public IntDecision flip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachIntVar(Consumer<IntVar> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
