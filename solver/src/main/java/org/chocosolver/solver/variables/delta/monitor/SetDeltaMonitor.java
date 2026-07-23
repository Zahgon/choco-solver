/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.delta.monitor;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.search.loop.TimeStampedObject;
import org.chocosolver.solver.variables.delta.ISetDelta;
import org.chocosolver.solver.variables.delta.ISetDeltaMonitor;
import org.chocosolver.solver.variables.events.SetEventType;
import org.chocosolver.util.procedure.IntProcedure;

/**
 * @author Jean-Guillaume Fages
 * @since Oct 2012
 */
public class SetDeltaMonitor extends TimeStampedObject implements ISetDeltaMonitor {

    private final ISetDelta delta;

    // references, in variable delta value to propagate, to un propagated values
    private final int[] first;

    // same as previous while the recorder is frozen, to allow "concurrent modifications"
    private final int[] frozenFirst, frozenLast;

    private final ICause propagator;

    public SetDeltaMonitor(ISetDelta delta, ICause propagator) {
        super(delta.getEnvironment());
        this.delta = delta;
        this.first = new int[2];
        this.frozenFirst = new int[2];
        this.frozenLast = new int[2];
        this.propagator = propagator;
    }

    @Override
    public void freeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unfreeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEach(IntProcedure proc, SetEventType evt) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
