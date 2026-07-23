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

import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.constraints.Operator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.PropagatorEventType;

/**
 * A propagator for SUM(x_i) = y + b, where x_i are boolean variables, maintained incrementally.
 * <br/>
 * Based on "Bounds Consistency Techniques for Long Linear Constraint" </br>
 * W. Harvey and J. Schimpf
 * <p>
 *
 * @author Charles Prud'homme
 * @since 18/03/11
 */
public class PropSumBoolIncr extends PropSumBool {

    /**
     * Sum of lower bounds maintained incrementally.
     * Main reason this version exists.
     */
    private IStateInt bLB;

    /**
     * Sum of upper bounds maintained incrementally.
     * Main reason this version exists.
     */
    private IStateInt bUB;

    /**
     * The filtering algorithm is triggered on some particular events.
     * This boolean indicates when the propagation should be executed.
     */
    private boolean doFilter;

    /**
     * Creates a sum propagator: SUM(x_i) Op sum + b, where x_i are boolean variables, maintained incrementally.
     * Coefficients are induced by <code>pos</code>:
     * those before <code>pos</code> (included) are equal to 1,
     * the other ones are equal to -1.
     * @param variables list of boolean variables
     * @param pos position of the last positive (induced) coefficient
     * @param o operator
     * @param sum resulting variable
     * @param b bound to respect
     */
    public PropSumBoolIncr(BoolVar[] variables, int pos, Operator o, IntVar sum, int b) {
        super(variables, pos, o, sum, b, true);
        this.bLB = model.getEnvironment().makeInt();
        this.bUB = model.getEnvironment().makeInt();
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
    protected void prepare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected PropSum opposite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
