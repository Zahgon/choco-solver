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

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.Variable;
import java.io.Serializable;

/**
 * An abstract which defines a Decision
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 2 juil. 2010
 * @param <E> type of variable handle by this decision
 */
public abstract class Decision<E extends Variable> implements ICause, Serializable {

    /**
     * Variable of this decision
     */
    transient protected E var;

    /**
     * Number of time a decision can be applied.
     * For unary decision set to 1 , for binary decision, set to 2, ...
     */
    protected int max_branching;

    /**
     * Indication of the decision state.
     * 0: not yet applied
     * 1: applied once
     * 2: refuter once, ...
     */
    protected int branch;

    /**
     * Indicate the position of this decision in the decision path.
     */
    private int position;

    /**
     * Create a <i>arity</i>-decision.
     * @param arity how many time this decision can be applied (and then refuted)
     */
    public Decision(int arity) {
        this.max_branching = arity;
    }

    public final void setPosition(int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void buildNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int triesLeft() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Decision<E> setRefutable(boolean isRefutable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getArity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Apply the current decision
     *
     * @throws ContradictionException if the application of this decision fails
     */
    public abstract void apply() throws ContradictionException;

    public final void rewind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void set(E var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final E getDecisionVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the value object involves in the decision
     *
     * @return a value object
     */
    public abstract Object getDecisionValue();

    /**
     * Free the decision, ie, it can be reused
     */
    public abstract void free();

    public void reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Decision<E> duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEquivalentTo(Decision dec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
