/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.setDataStructures.swapList;

import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;

/**
 * Bipartite set of integers:
 *
 * add : O(1)
 * contain: O(1)
 * remove: O(1)
 * iteration : O(m)
 *
 * @author : Jean-Guillaume Fages
 */
public class Set_Swap implements ISet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private int size, mapOffset;

    private int[] values, map;

    private ISetIterator iter = newIterator();

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Creates an empty bipartite set having numbers greater or equal than <code>offSet</code> (possibly < 0)
     * @param offSet smallest allowed value in this set (possibly < 0)
     */
    public Set_Swap(int offSet) {
        mapOffset = offSet;
        size = 0;
        values = new int[16];
        map = new int[16];
        for (int i = 0; i < map.length; i++) map[i] = -1;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public int getNth(int nth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setSize(int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSize(int delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetType getSetType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // ITERATOR
    //***********************************************************************************
    @Override
    public ISetIterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISetIterator newIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
