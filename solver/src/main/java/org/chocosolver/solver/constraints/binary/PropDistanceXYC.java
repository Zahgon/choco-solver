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

import org.chocosolver.solver.constraints.Operator;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.procedure.UnaryIntProcedure;

/**
 * | X - Y | op C <br/> op = {"==", "<", ">", "=/="} <br/>
 *
 * @author Charles Prud'homme
 * @since 21/03/12
 */
public class PropDistanceXYC extends Propagator<IntVar> {

    private final Operator operator;

    private final int cste;

    private final RemProc remproc;

    private final IIntDeltaMonitor[] idms;

    public PropDistanceXYC(IntVar[] vars, Operator operator, int cste) {
        super(vars, PropagatorPriority.BINARY, true);
        if (operator == Operator.EQ) {
            this.idms = new IIntDeltaMonitor[this.vars.length];
            for (int i = 0; i < this.vars.length; i++) {
                idms[i] = vars[i].hasEnumeratedDomain() ? this.vars[i].monitorDelta(this) : IIntDeltaMonitor.Default.NONE;
            }
        } else {
            this.idms = new IIntDeltaMonitor[0];
        }
        this.operator = operator;
        this.cste = cste;
        this.remproc = new RemProc(this);
    }

    @Override
    public int getPropagationConditions(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    //*************************************************************//
    //        Methods for filtering                                //
    //*************************************************************//
    public void filterFromVarToVar(IntVar var1, IntVar var2) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterGT() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterGTonVar(IntVar v0, IntVar v1) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterLT() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterLTonVar(IntVar v0, IntVar v1) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterOnInf(IntVar v0, IntVar v1) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterOnSup(IntVar v0, IntVar v1) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterOnInst(IntVar v, int val) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void filterNeq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class RemProc implements UnaryIntProcedure<Integer> {

        private int idx;

        private final PropDistanceXYC p;

        public RemProc(PropDistanceXYC p) {
            this.p = p;
        }

        @Override
        public UnaryIntProcedure set(Integer integer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void execute(int i) throws ContradictionException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
