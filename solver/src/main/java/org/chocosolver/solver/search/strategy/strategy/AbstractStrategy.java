/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.strategy;

import org.chocosolver.solver.search.strategy.assignments.DecisionOperatorFactory;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.decision.IntDecision;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;

/**
 * A search strategy provides decisions to go down in the search space.
 * The main method is {@link #computeDecision(Variable)} which returns the next decision to apply.
 *
 * @author Charles Prud'homme
 * @since 1 juil. 2010
 */
public abstract class AbstractStrategy<V extends Variable> {

    protected final V[] vars;

    @SafeVarargs
    protected AbstractStrategy(V... variables) {
        this.vars = variables.clone();
    }

    public boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Provides access to the current decision in the strategy.
     * If there are no more decision to provide, it returns <code>null</code>.
     *
     * @return the current decision
     */
    public abstract Decision<V> getDecision();

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Decision<V> computeDecision(V var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V[] getVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final IntDecision makeIntDecision(IntVar var, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
