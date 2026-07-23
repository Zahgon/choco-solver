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

import org.chocosolver.solver.variables.SetVar;

/**
 * Selects the variables minimising envelopeSize-kernelSize (quite similar
 * to minDomain, or first-fail)
 *
 * @author Jean-Guillaume Fages
 * @since 6/10/13
 */
public class MinDelta implements VariableSelector<SetVar>, VariableEvaluator<SetVar> {

    @Override
    public SetVar getVariable(SetVar[] variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double evaluate(SetVar variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
