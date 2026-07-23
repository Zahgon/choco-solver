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

import org.chocosolver.solver.variables.events.SetEventType;
import org.chocosolver.util.iterators.EvtScheduler;

/**
 * Created by cprudhom on 17/06/15.
 * Project: choco.
 */
public class SetEvtScheduler implements EvtScheduler<SetEventType> {

    private final int[] DIS = new int[] { // ADD_TO_KER
    0, // ADD_TO_KER
    1, // ADD_TO_KER
    2, // ADD_TO_KER
    3, // ADD_TO_KER
    -1, // REM_FROM_ENV
    1, // REM_FROM_ENV
    3, // REM_FROM_ENV
    -1, // ADD_TO_KER and REM_FROM_ENV
    0, // ADD_TO_KER and REM_FROM_ENV
    3, // ADD_TO_KER and REM_FROM_ENV
    -1 };

    private int i = 0;

    private static final int[] IDX = new int[] { -1, 0, 5, 8 };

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
