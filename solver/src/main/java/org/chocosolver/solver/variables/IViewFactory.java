/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables;

import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.view.*;
import static java.lang.Math.max;

/**
 * Interface to make views (BoolVar, IntVar, RealVar and SetVar)
 *
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 */
public interface IViewFactory extends ISelf<Model> {

    //*************************************************************************************
    // BOOLEAN VARIABLES
    //*************************************************************************************
    default BoolVar boolNotView(BoolVar bool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // INTEGER VARIABLES
    //*************************************************************************************
    default IntVar intOffsetView(IntVar var, int cste) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intMinusView(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intScaleView(IntVar var, int cste) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intAbsView(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intAffineView(int a, IntVar x, int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar intEqView(IntVar x, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar intNeView(IntVar x, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar intLeView(IntVar x, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar intGeView(IntVar x, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int checkDeclaredView(IntVar x, int c, Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // REAL VARIABLES
    //*************************************************************************************
    default RealVar realIntView(IntVar var, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar[] realIntViewArray(IntVar[] ints, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // MATRIX
    default RealVar[][] realIntViewMatrix(IntVar[][] ints, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    //*************************************************************************************
    // SET VARIABLES
    //*************************************************************************************
}
