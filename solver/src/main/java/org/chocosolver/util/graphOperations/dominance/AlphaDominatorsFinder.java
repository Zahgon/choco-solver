/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.graphOperations.dominance;

import org.chocosolver.util.objects.graphs.DirectedGraph;

/**
 * Class that finds dominators of a given flow graph g(s)
 * Uses the LT algorithm which runs in O(alpha.m)
 */
public class AlphaDominatorsFinder extends AbstractLengauerTarjanDominatorsFinder {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private int[] size, child;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Object that finds dominators of the given flow graph g(s)
     * It uses the LT algorithm which runs in O(alpha.m)
     */
    public AlphaDominatorsFinder(int s, DirectedGraph g) {
        super(s, g);
        size = new int[n];
        child = new int[n];
    }

    //***********************************************************************************
    // INITIALIZATION
    //***********************************************************************************
    @Override
    protected void initParams(boolean inverseGraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // link-eval
    //***********************************************************************************
    protected void link(int v, int w) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int eval(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void compress(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
