/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.cumulative;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;

/**
 * Filtering (sweep-based) algorithm to filter task maximum heights
 * @author Jean-Guillaume Fages, Thierry Petit
 * @since 16/10/13
 */
public class HeightCumulFilter extends SweepCumulFilter {

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public HeightCumulFilter(int n) {
        super(n);
        FIXPOINT = false;
    }

    //***********************************************************************************
    // SWEEP ALGORITHM
    //***********************************************************************************
    // do not filter min and max (heights only)
    protected void pruneMin(IntVar[] s) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void pruneMax(IntVar[] e) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean sweep(IntVar capamax, IntVar[] h, int nbT, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateMinEvents(int nbT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
