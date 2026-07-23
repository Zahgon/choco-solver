/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.nvalue.amnv.mis;

import org.chocosolver.util.objects.graphs.UndirectedGraph;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import java.util.BitSet;

/**
 * Min Degree heuristic
 *
 * @since 01/01/2014
 * @author Jean-Guillaume Fages
 */
public class MD implements F {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    protected UndirectedGraph graph;

    protected int n;

    protected BitSet out, inMIS;

    protected int[] nbNeighbours, fifo;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates an instance of the Min Degree heuristic to compute independent sets on graph
     * @param graph the graph
     */
    public MD(UndirectedGraph graph) {
        this.graph = graph;
        n = graph.getNbMaxNodes();
        out = new BitSet(n);
        inMIS = new BitSet(n);
        nbNeighbours = new int[n];
        fifo = new int[n];
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public void prepare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void computeMIS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addToMIS(int node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // ACCESSORS
    //***********************************************************************************
    @Override
    public BitSet getMIS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNextMIS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
