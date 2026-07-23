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
import org.chocosolver.solver.search.strategy.assignments.DecisionOperator;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.util.PoolManager;

/**
 * A decision based on a {@link SetVar}
 *
 * @author Jean-Guillaume Fages
 * @since Jan. 2013
 */
public class SetDecision extends Decision<SetVar> {

    private static final long serialVersionUID = -7798444054596001059L;

    /**
     * The decision value
     */
    private int value;

    /**
     * The assignment operator
     */
    private DecisionOperator<SetVar> operator;

    /**
     * Decision pool manager, to recycle decisions
     */
    transient private final PoolManager<SetDecision> poolManager;

    /**
     * Create an decision based on an {@link SetVar}
     *
     * @param poolManager decision pool manager, to recycle decisions
     */
    public SetDecision(PoolManager<SetDecision> poolManager) {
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

    public void set(SetVar v, int value, DecisionOperator<SetVar> operator) {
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

    public DecisionOperator<SetVar> getDecOp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
