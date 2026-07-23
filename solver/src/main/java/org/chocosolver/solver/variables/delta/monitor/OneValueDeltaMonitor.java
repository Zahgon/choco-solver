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
import org.chocosolver.solver.variables.delta.IEnumDelta;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.util.procedure.IntProcedure;
import org.chocosolver.util.procedure.SafeIntProcedure;

/**
 * A monitor for OneValueDelta
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 07/12/11
 */
public class OneValueDeltaMonitor extends TimeStampedObject implements IIntDeltaMonitor {

    protected final IEnumDelta delta;

    protected boolean used;

    protected ICause propagator;

    public OneValueDeltaMonitor(IEnumDelta delta, ICause propagator) {
        super(delta.getEnvironment());
        this.delta = delta;
        this.used = false;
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
    public void forEachRemVal(SafeIntProcedure proc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachRemVal(IntProcedure proc) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int sizeApproximation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
