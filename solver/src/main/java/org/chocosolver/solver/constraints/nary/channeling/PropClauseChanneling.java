/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.channeling;

import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.procedure.IntProcedure;
import org.chocosolver.util.tools.ArrayUtils;

/**
 * A propagator which links an IntVar with two arrays of BoolVar, one for EQ relations, the other for LQ relations.
 * Such a propagator is needed when clauses learning is on.
 * <p>
 * Created by cprudhom on 14/01/15.
 * Project: choco.
 */
public class PropClauseChanneling extends Propagator<IntVar> {

    private IntVar iv;

    private boolean bounded;

    private IIntDeltaMonitor dm;

    // EQ bool vars and LQ bool vars
    private BoolVar[] eqs, lqs;

    // keep trace of lb and ub of iv to ease propagation
    private IStateInt LB, UB;

    private int OFFSET, LENGTH;

    public PropClauseChanneling(IntVar iv, BoolVar[] eb, BoolVar[] lb) {
        super(ArrayUtils.append(new IntVar[] { iv }, eb, lb), PropagatorPriority.LINEAR, true);
        this.iv = iv;
        this.bounded = !iv.hasEnumeratedDomain();
        this.eqs = eb;
        this.lqs = lb;
        this.OFFSET = iv.getLB();
        this.LENGTH = iv.getUB() - iv.getLB() + 1;
        this.LB = model.getEnvironment().makeInt();
        this.UB = model.getEnvironment().makeInt(LENGTH);
        this.dm = iv.hasEnumeratedDomain() ? iv.monitorDelta(this) : IIntDeltaMonitor.Default.NONE;
        if (eb.length != LENGTH || lb.length != LENGTH) {
            throw new SolverException("BoolVar[] wrong dimension");
        }
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int vidx, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Actions to apply on int var instantiation
     *
     * @param value instantiated value (offsetted)
     * @throws ContradictionException
     */
    private void _inst(int value) throws ContradictionException {
        _ulb(value, LB.get());
        eqs[value].instantiateTo(1, this);
        lqs[value].instantiateTo(1, this);
        _uub(value, UB.get());
    }

    /**
     * Actions to apply on lower bound int var modification
     *
     * @param nlb new lower bound value (offsetted)
     * @param olb old lower bound (offsetted)
     * @throws ContradictionException
     */
    private void _ulb(int nlb, int olb) throws ContradictionException {
        for (int i = olb; i < nlb; i++) {
            eqs[i].instantiateTo(0, this);
            lqs[i].instantiateTo(0, this);
        }
        LB.set(nlb);
        if (eqs[nlb].isInstantiatedTo(0)) {
            nlb++;
            while (nlb < LENGTH && eqs[nlb].isInstantiatedTo(0)) {
                nlb++;
            }
            iv.updateLowerBound(nlb + OFFSET, this);
            if (iv.isInstantiated()) {
                _inst(iv.getValue() - OFFSET);
            } else {
                _ulb(iv.getLB() - OFFSET, LB.get());
            }
        }
    }

    /**
     * Actions to apply on upper bound int var modification
     *
     * @param nub new upper bound value (offsetted)
     * @param oub old upper bound (offsetted)
     * @throws ContradictionException
     */
    private void _uub(int nub, int oub) throws ContradictionException {
        for (int i = oub; i > nub; i--) {
            eqs[i].instantiateTo(0, this);
            lqs[i].instantiateTo(1, this);
        }
        lqs[nub].instantiateTo(1, this);
        UB.set(nub);
        if (eqs[nub].isInstantiatedTo(0)) {
            nub--;
            while (nub > -1 && eqs[nub].isInstantiatedTo(0)) {
                nub--;
            }
            iv.updateUpperBound(nub + OFFSET, this);
            if (iv.isInstantiated()) {
                _inst(iv.getValue() - OFFSET);
            } else {
                _uub(iv.getUB() - OFFSET, UB.get());
            }
        }
    }

    /**
     * Actions to apply on value removal from int var
     *
     * @param value removed value (offsetted)
     * @throws ContradictionException
     */
    private void _rem(int value) throws ContradictionException {
        eqs[value].instantiateTo(0, this);
        if (iv.isInstantiated()) {
            _inst(iv.getValue());
        }
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
