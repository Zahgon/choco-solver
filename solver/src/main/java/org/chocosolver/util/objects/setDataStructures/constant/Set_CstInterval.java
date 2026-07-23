/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.setDataStructures.constant;

import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;

/**
 * Constant Interval set of the form [min, max]
 * BEWARE: Cannot add/remove elements
 *
 * @author Jean-Guillaume Fages
 */
public class Set_CstInterval implements ISet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private int lb, ub;

    private ISetIterator iter = newIterator();

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates a constant set of integers encoded as an interval [min, max]
     * @param min lowest value in the set
     * @param max highest value in the set
     */
    public Set_CstInterval(int min, int max) {
        if (min > max) {
            throw new UnsupportedOperationException("Wrong interval definition [" + min + ", " + max + "] for Set_CstInterval (lb should be lower or equal than ub)");
        }
        assert min != Integer.MIN_VALUE;
        assert max != Integer.MAX_VALUE;
        this.lb = min;
        this.ub = max;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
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

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetType getSetType() {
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
