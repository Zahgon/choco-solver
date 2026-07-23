/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.graphs;

import org.chocosolver.solver.Model;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetFactory;
import org.chocosolver.util.objects.setDataStructures.SetType;

/**
 * Directed graph implementation : arcs are indexed per endpoints
 * @author Jean-Guillaume Fages, Xavier Lorca
 */
public class DirectedGraph implements IGraph {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private ISet[] successors;

    private ISet[] predecessors;

    private ISet nodes;

    private int n;

    private SetType type;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates an empty graph.
     * Allocates memory for n nodes (but they should then be added explicitly,
     * unless allNodes is true).
     *
     * @param n        maximum number of nodes
     * @param type     data structure to use for representing node successors and predecessors
     * @param allNodes true iff all nodes must always remain present in the graph.
     *                 i.e. The node set is fixed to [0,n-1] and will never change
     */
    public DirectedGraph(int n, SetType type, boolean allNodes) {
        this.type = type;
        this.n = n;
        predecessors = new ISet[n];
        successors = new ISet[n];
        for (int i = 0; i < n; i++) {
            predecessors[i] = SetFactory.makeSet(type, 0);
            successors[i] = SetFactory.makeSet(type, 0);
        }
        if (allNodes) {
            this.nodes = SetFactory.makeConstantSet(0, n - 1);
        } else {
            this.nodes = SetFactory.makeBitSet(0);
        }
    }

    /**
     * Creates an empty backtrable graph of n nodes
     * Allocates memory for n nodes (but they should then be added explicitly,
     * unless allNodes is true).
     *
     * @param model   model providing the backtracking environment
     * @param n        maximum number of nodes
     * @param type     data structure to use for representing node successors and predecessors
     * @param allNodes true iff all nodes must always remain present in the graph
     */
    public DirectedGraph(Model model, int n, SetType type, boolean allNodes) {
        this.n = n;
        this.type = type;
        predecessors = new ISet[n];
        successors = new ISet[n];
        for (int i = 0; i < n; i++) {
            predecessors[i] = SetFactory.makeStoredSet(type, 0, model);
            successors[i] = SetFactory.makeStoredSet(type, 0, model);
        }
        if (allNodes) {
            this.nodes = SetFactory.makeConstantSet(0, n - 1);
        } else {
            this.nodes = SetFactory.makeStoredSet(SetType.BITSET, 0, model);
        }
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNbMaxNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addNode(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeNode(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeArc(int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean arcExists(int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isArcOrEdge(int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDirected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addArc(int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ISet getSuccOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getSuccOrNeighOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ISet getPredOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getPredOrNeighOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
