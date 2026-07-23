/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.setDataStructures;

/**
 * Generic read-only view of a set
 *
 * @author Jean-Guillaume Fages
 * @since 2016
 */
public class Set_ReadOnly implements ISet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private ISet set;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    public Set_ReadOnly(ISet set) {
        super();
        this.set = set;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public ISetIterator newIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISetIterator iterator() {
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
}
