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

import org.chocosolver.solver.constraints.real.PropMixed;
import org.chocosolver.solver.constraints.real.PropMixedElement;
import org.chocosolver.solver.constraints.real.PropScalarMixed;
import org.chocosolver.solver.constraints.real.RealConstraint;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.Variable;

/**
 * Interface to make constraints over RealVar
 *
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 * @since 4.0.0
 */
public interface IRealConstraintFactory {

    default RealConstraint realIbexGenericConstraint(String functions, Variable... rvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealConstraint ibex(String functions, Variable... rvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint scalar(Variable[] vars, double[] coeffs, String op, double bound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint eq(RealVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint element(RealVar value, double[] table, IntVar index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
