/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.setDataStructures.iterable;

import org.chocosolver.util.objects.setDataStructures.bitset.Set_BitSet;

/**
 * An IntIterableBitSet based on a BitSet
 *
 * Created by cprudhom on 09/07/15.
 * Project: choco.
 * @author Charles Prud'homme
 */
public class IntIterableBitSet extends Set_BitSet implements IntIterableSet {

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Creates an IntIterable object relying on an offseted bitset implementation.
     */
    public IntIterableBitSet() {
        super(0);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public void setOffset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(int... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(IntIterableSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(IntIterableSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(IntIterableSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeBetween(int f, int t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValue(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValueOut(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValue(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValueOut(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntIterableSet duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void plus(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void minus(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
