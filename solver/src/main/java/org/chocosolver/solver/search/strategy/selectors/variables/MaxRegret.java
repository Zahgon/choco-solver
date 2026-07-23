/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.selectors.variables;

import org.chocosolver.solver.variables.IntVar;

/**
 * <b>Max regret</b> variable selector.
 * It chooses the variable with the largest difference between the two smallest values in its domain
 * (instantiated variables are ignored).
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 2 juil. 2010
 */
public class MaxRegret implements VariableSelector<IntVar>, VariableEvaluator<IntVar> {

    @Override
    public IntVar getVariable(IntVar[] variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double evaluate(IntVar variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
