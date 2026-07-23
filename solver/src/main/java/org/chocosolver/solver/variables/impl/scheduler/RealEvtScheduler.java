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

import org.chocosolver.solver.variables.events.RealEventType;
import org.chocosolver.util.iterators.EvtScheduler;

/**
 * Created by cprudhom on 17/06/15.
 * Project: choco.
 */
public class RealEvtScheduler implements EvtScheduler<RealEventType> {

    private final int[] DIS = new int[] { // INCLOW
    0, // INCLOW
    1, // INCLOW
    2, // INCLOW
    3, // INCLOW
    -1, // DECUPP
    1, // DECUPP
    3, // DECUPP
    -1, // BOUND
    0, // BOUND
    3, // BOUND
    -1 };

    private int i = 0;

    private static final int[] IDX = new int[] { -1, 0, 5, 8, -1 };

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
