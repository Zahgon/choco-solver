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
import org.chocosolver.memory.IStateInt;

/**
 * Implementation based on "Maintaining GAC on adhoc r-ary constraints", Cheng and Yap, CP12.
 * <p/>
 * <p/>
 * Created by cprudhom on 04/11/14.
 * Project: choco.
 */
public class StoredSparseSet {

    private int[] sparse;

    private int[] dense;

    private IStateInt members;

    public StoredSparseSet(IEnvironment environment) {
        members = environment.makeInt(0);
        sparse = new int[16];
        dense = new int[16];
    }

    public boolean contains(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void ensureCapacity(int k) {
        if (k > sparse.length) {
            int[] tmp = sparse;
            int nsize = Math.max(k + 1, tmp.length * 3 / 2 + 1);
            sparse = new int[nsize];
            sparse = new int[nsize];
            System.arraycopy(tmp, 0, sparse, 0, tmp.length);
            tmp = dense;
            dense = new int[nsize];
            System.arraycopy(tmp, 0, dense, 0, tmp.length);
        }
    }
}
