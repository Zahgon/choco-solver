/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.nvalue.amnv.graph;

import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;

/**
 * Intersection Graph
 *
 * @author Jean-Guillaume Fages
 * @since 01/01/2014
 */
public class Gi extends G {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    protected IntVar[] X;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates the intersection graph of X
     *
     * @param X integer variable
     */
    public Gi(IntVar[] X) {
        super(X[0].getModel(), X.length);
        this.X = X;
    }

    //***********************************************************************************
    // ALGORITHMS
    //***********************************************************************************
    public void build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void update(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean intersect(int i, int j) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
