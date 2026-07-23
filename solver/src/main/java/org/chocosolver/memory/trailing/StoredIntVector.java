/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.memory.trailing;

import org.chocosolver.memory.IStateIntVector;
import org.chocosolver.memory.trailing.trail.StoredIntVectorTrail;

/**
 * Implements a backtrackable search vector.
 * <p/>
 * Cette classe permet de stocker facilment des entiers dans un tableau
 * backtrackable d'entiers.
 */
public final class StoredIntVector extends IStateIntVector {

    /**
     * Contains time stamps for all entries (the world index of the last update for each entry)
     */
    public int[] worldStamps;

    protected final StoredIntVectorTrail myTrail;

    /**
     * Constructs a stored search vector with an initial size, and initial values.
     *
     * @param env          The current environment.
     * @param initialSize  The initial size.
     * @param initialValue The initial common value.
     */
    public StoredIntVector(EnvironmentTrailing env, int initialSize, int initialValue) {
        super(env, initialSize, initialValue);
        int initialCapacity = Math.max(MIN_CAPACITY, initialSize);
        int w = env.getWorldIndex();
        this.worldStamps = new int[initialCapacity];
        for (int i = 0; i < initialSize; i++) {
            this.worldStamps[i] = w;
        }
        this.myTrail = env.getIntVectorTrail();
    }

    public void ensureCapacity(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int set(int index, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int quickSet(int index, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int _set(int index, int val, int stamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
