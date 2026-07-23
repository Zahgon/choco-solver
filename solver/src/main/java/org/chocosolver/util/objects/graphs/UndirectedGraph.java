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
 * Specific implementation of an undirected graph
 *
 * @author Jean-Guillaume Fages, Xavier Lorca
 */
public class UndirectedGraph implements IGraph {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private ISet[] neighbors;

    private ISet nodes;

    private int n;

    private SetType type;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates an empty backtrable undirected graph.
     * Allocates memory for n nodes (but they should then be added explicitly,
     * unless allNodes is true).
     *
     * @param model   model providing the backtracking environment
     * @param n        max number of nodes
     * @param type     data structure storing for node neighbors
     * @param allNodes true iff all nodes will always remain in the graph
     */
    public UndirectedGraph(Model model, int n, SetType type, boolean allNodes) {
        this.type = type;
        this.n = n;
        neighbors = new ISet[n];
        for (int i = 0; i < n; i++) {
            neighbors[i] = SetFactory.makeStoredSet(type, 0, model);
        }
        if (allNodes) {
            this.nodes = SetFactory.makeConstantSet(0, n - 1);
        } else {
            this.nodes = SetFactory.makeStoredSet(SetType.BITSET, 0, model);
        }
    }

    /**
     * Creates an empty (non-backtrackable) undirected graph.
     * Allocates memory for n nodes (but they should then be added explicitly,
     * unless allNodes is true).
     *
     * @param n        max number of nodes
     * @param type     data structure used for storing node neighbors
     * @param allNodes true iff all nodes will always remain in the graph
     */
    public UndirectedGraph(int n, SetType type, boolean allNodes) {
        this.type = type;
        this.n = n;
        neighbors = new ISet[n];
        for (int i = 0; i < n; i++) {
            neighbors[i] = SetFactory.makeSet(type, 0);
        }
        if (allNodes) {
            this.nodes = SetFactory.makeConstantSet(0, n - 1);
        } else {
            this.nodes = SetFactory.makeBitSet(0);
        }
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public /**
     * @inheritedDoc
     */
    int getNbMaxNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public /**
     * @inheritedDoc
     */
    ISet getNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public /**
     * @inheritedDoc
     */
    SetType getType() {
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

    public boolean addEdge(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean edgeExists(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isArcOrEdge(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeEdge(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ISet getNeighOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getPredOrNeighOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getSuccOrNeighOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDirected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
