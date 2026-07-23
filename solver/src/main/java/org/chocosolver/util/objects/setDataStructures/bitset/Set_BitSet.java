/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.setDataStructures.bitset;

import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;
import java.util.BitSet;

/**
 * BitSet implementation for a set of integers
 * Supports negative numbers when using int... constructor
 *
 * @author Jean-Guillaume Fages, Xavier Lorca
 */
public class Set_BitSet implements ISet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    protected int card;

    // allow using negative numbers
    protected int offset;

    protected BitSet values = new BitSet();

    private ISetIterator iter = newIterator();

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

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Creates an empty bitset having numbers greater or equal than <code>offSet</code> (possibly < 0)
     *
     * @param offSet minimum value in the set
     */
    public Set_BitSet(int offSet) {
        super();
        card = 0;
        offset = offSet;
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
    public int min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetType getSetType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
