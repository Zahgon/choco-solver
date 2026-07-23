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

import org.chocosolver.memory.IStateDoubleVector;
import org.chocosolver.memory.trailing.trail.StoredDoubleVectorTrail;

/**
 * Implements a backtrackable search vector.
 * <p/>
 * Cette classe permet de stocker facilment des entiers dans un tableau
 * backtrackable d'entiers.
 */
public final class StoredDoubleVector extends IStateDoubleVector {

    /**
     * Contains time stamps for all entries (the world index of the last update for each entry)
     */
    public int[] worldStamps;

    protected final StoredDoubleVectorTrail myTrail;

    /**
     * Constructs a stored search vector with an initial size, and initial values.
     *
     * @param env          The current environment.
     * @param initialSize  The initial size.
     * @param initialValue The initial common value.
     */
    public StoredDoubleVector(EnvironmentTrailing env, int initialSize, double initialValue) {
        super(env, initialSize, initialValue);
        int initialCapacity = Math.max(MIN_CAPACITY, initialSize);
        int w = env.getWorldIndex();
        this.worldStamps = new int[initialCapacity];
        for (int i = 0; i < initialSize; i++) {
            this.worldStamps[i] = w;
        }
        this.myTrail = env.getDoubleVectorTrail();
    }

    public void ensureCapacity(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(double i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double set(int index, double val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double quickSet(int index, double val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double _set(int index, double val, int stamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
