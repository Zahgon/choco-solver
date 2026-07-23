/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.impl.scheduler;

import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.iterators.EvtScheduler;

/**
 * Created by cprudhom on 17/06/15.
 * Project: choco.
 */
public class IntEvtScheduler implements EvtScheduler<IntEventType> {

    private static final int[] DIS = new int[] { //REMOVE
    4, //REMOVE
    5, //REMOVE
    -1, // INCLOW
    1, // INCLOW
    2, // INCLOW
    3, // INCLOW
    5, // INCLOW
    -1, // DECUPP
    2, // DECUPP
    5, // DECUPP
    -1, // BOUND
    1, // BOUND
    5, // BOUND
    -1, // INSTANTIATE
    0, // INSTANTIATE
    5, // INSTANTIATE
    -1 };

    private static final int[] IDX = new int[] { -1, 0, 3, 3, 8, 8, 11, 11, 14, 14, 14, 14, 14, 14, 14, 14 };

    private int i = 0;

    @Override
    public void init(int mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int select(int mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
