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

import org.chocosolver.solver.variables.Variable;

/**
 * <b>Occurrence</b> variable selector.
 * It chooses the variable with the largest number of attached propagators (instantiated variables are ignored).
 * <br/>
 * TODO: could be based on the number of not entailed propagators
 *
 * @author Charles Prud'homme
 * @since 2 juil. 2010
 */
public class Occurrence<V extends Variable> implements VariableSelector<V>, VariableEvaluator<V> {

    @Override
    public V getVariable(V[] variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double evaluate(V variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
