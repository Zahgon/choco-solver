/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects;

import org.chocosolver.memory.IEnvironment;

/**
 * Created by IntelliJ IDEA.
 * User: julien
 * Mail: julien.menana{at}emn.fr
 * Date: Nov 5, 2009
 * Time: 12:40:42 PM
 */
public class StoredIndexedBipartiteSetWithOffset extends StoredIndexedBipartiteSet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private int offset;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    public StoredIndexedBipartiteSetWithOffset(IEnvironment environment, int[] values) {
        super(environment, values);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public void buildList(IEnvironment environment, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contain(int object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(int object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
