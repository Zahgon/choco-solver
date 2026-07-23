/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.view;

import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.util.procedure.IntProcedure;
import org.chocosolver.util.procedure.SafeIntProcedure;

/**
 * A delta monitor dedicated to views
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 11/01/13
 */
public abstract class ViewDeltaMonitor implements IIntDeltaMonitor {

    private class Filler implements SafeIntProcedure {

        @Override
        public void execute(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private IIntDeltaMonitor deltamonitor;

    private TIntArrayList values;

    private Filler filler;

    public ViewDeltaMonitor(IIntDeltaMonitor deltamonitor) {
        this.deltamonitor = deltamonitor;
        values = new TIntArrayList(8);
        filler = new Filler();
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

    protected abstract int transform(int value);
}
