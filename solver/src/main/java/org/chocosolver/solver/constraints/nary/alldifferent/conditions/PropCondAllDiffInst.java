/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.alldifferent.conditions;

import org.chocosolver.solver.constraints.nary.alldifferent.PropAllDiffInst;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;

/**
 * Propagator for ConditionnalAllDifferent that only reacts on instantiation
 *
 * @author Jean-Guillaume Fages
 */
public class PropCondAllDiffInst extends PropAllDiffInst {

    private Condition condition;

    private boolean mode;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * ConditionnalAllDifferent constraint for integer variables
     * enables to control the cardinality of the matching
     *
     * IF mode
     * 	for all X in vars, condition(X) => X != Y, for all Y in vars
     * ELSE
     * 	for all X,Y in vars, condition(X) AND condition(Y) => X != Y
     *
     * @param variables array of integer variables
     * @param c a condition to define the subset of variables subject to the AllDiff cstr
     * @param mode defines how to apply filtering
     */
    public PropCondAllDiffInst(IntVar[] variables, Condition c, boolean mode) {
        super(variables);
        this.condition = c;
        this.mode = mode;
    }

    //***********************************************************************************
    // PROPAGATION
    //***********************************************************************************
    protected void fixpoint() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
