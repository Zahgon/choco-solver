/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.binary;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableBitSet;
import org.chocosolver.util.procedure.UnaryIntProcedure;
import org.chocosolver.util.tools.ArrayUtils;

/**
 * Enforces X = Y^2
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 18/05/11
 */
public class PropSquare extends Propagator<IntVar> {

    private final RemProc rem_proc;

    private final IIntDeltaMonitor[] idms;

    private final IntIterableBitSet vrms;

    public PropSquare(IntVar X, IntVar Y) {
        super(ArrayUtils.toArray(X, Y), PropagatorPriority.BINARY, true);
        this.idms = new IIntDeltaMonitor[vars.length];
        for (int i = 0; i < vars.length; i++) {
            idms[i] = vars[i].hasEnumeratedDomain() ? vars[i].monitorDelta(this) : IIntDeltaMonitor.Default.NONE;
        }
        vrms = new IntIterableBitSet();
        rem_proc = new RemProc(this);
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int varIdx, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int floor_sqrt(int n) {
        if (n < 0)
            return 0;
        return (int) Math.floor(Math.sqrt(n));
    }

    private static int ceil_sqrt(int n) {
        if (n < 0)
            return 0;
        return (int) Math.ceil(Math.sqrt(n));
    }

    private static int sqr(int n) {
        if (n > Integer.MAX_VALUE / 2 || n < Integer.MIN_VALUE / 2) {
            return Integer.MAX_VALUE;
        }
        return n * n;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    protected void updateLowerBoundofX() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateUpperBoundofX() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateHolesinX() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateHoleinX(int remVal) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateLowerBoundofY() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateUpperBoundofY() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateHolesinY() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateHoleinY(int remVal) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class RemProc implements UnaryIntProcedure<Integer> {

        private final PropSquare p;

        private int idxVar;

        public RemProc(PropSquare p) {
            this.p = p;
        }

        @Override
        public UnaryIntProcedure set(Integer idxVar) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void execute(int i) throws ContradictionException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
