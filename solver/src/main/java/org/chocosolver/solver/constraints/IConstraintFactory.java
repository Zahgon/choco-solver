/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints;

import org.chocosolver.solver.constraints.reification.PropConditional;
import org.chocosolver.solver.variables.Variable;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Interface to make constraints over BoolVar, IntVar, RealVar and SetVar
 * <p>
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 */
public interface IConstraintFactory extends IIntConstraintFactory, IRealConstraintFactory, ISetConstraintFactory {

    default Constraint conditional(Variable[] scope, Function<Variable[], Boolean> checker, Supplier<Constraint[]> provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
