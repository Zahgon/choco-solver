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

import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.memory.IEnvironment;
import org.chocosolver.memory.IStateInt;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;

/**
 * Set of integers based on BipartiteSet implementation for small sets (arraylist inside)
 * BEWARE : CANNOT BOTH ADD AND REMOVE ELEMENTS DURING SEARCH
 *
 * @author : Charles Prud'homme, Jean-Guillaume FAGES (fix remove)
 */
public class Set_Std_Swap2 implements ISet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    protected IStateInt size;

    protected TIntArrayList values;

    private ISetIterator iter = newIterator();

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Creates an empty bipartite set
     * @param e backtracking environment
     */
    public Set_Std_Swap2(IEnvironment e) {
        size = e.makeInt(0);
        values = new TIntArrayList(4);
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

    @Override
    public ISetIterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISetIterator newIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
