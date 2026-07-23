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

import gnu.trove.set.hash.TIntHashSet;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;
import java.util.Arrays;

/**
 * Fixed array of integers (cannot add nor remove items)
 *
 * @author : Jean-Guillaume Fages, jimmy
 */
public class Set_FixedArray implements ISet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    protected final int size;

    protected final int[] values;

    protected ISetIterator iter = newIterator();

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Creates an empty array of integers
     */
    public Set_FixedArray(int[] vls) {
        values = new TIntHashSet(vls).toArray();
        Arrays.sort(values);
        size = values.length;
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
    public String toString() {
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
