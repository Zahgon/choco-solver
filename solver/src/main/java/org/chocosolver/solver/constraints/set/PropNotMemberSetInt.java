/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.set;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.delta.ISetDeltaMonitor;
import org.chocosolver.solver.variables.events.SetEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.procedure.IntProcedure;

/**
 * 	Not Member propagator filtering Set->Int
 *  @author Jean-Guillaume Fages
 */
public class PropNotMemberSetInt extends Propagator<SetVar> {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private IntVar iv;

    private SetVar sv;

    private ISetDeltaMonitor sdm;

    private IntProcedure elemRem;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public PropNotMemberSetInt(IntVar intVar, SetVar setVar) {
        super(new SetVar[] { setVar }, PropagatorPriority.UNARY, true);
        this.iv = intVar;
        this.sv = setVar;
        this.sdm = sv.monitorDelta(this);
        this.elemRem = i -> iv.removeValue(i, this);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public int getPropagationConditions(int vidx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int idxVarInProp, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
