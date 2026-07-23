/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.impl;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.impl.scheduler.BoolEvtScheduler;
import org.chocosolver.util.ESat;
import org.chocosolver.util.iterators.EvtScheduler;

/**
 * A constant view specific to boolean variable
 * <p/>
 * Based on "Views and Iterators for Generic Constraint Implementations",
 * C. Schulte and G. Tack
 *
 * @author Charles Prud'homme
 * @since 04/02/11
 */
public class FixedBoolVarImpl extends FixedIntVarImpl implements BoolVar {

    private BoolVar not;

    public FixedBoolVarImpl(String name, int constant, Model model) {
        super(name, constant, model);
        assert constant == 0 || constant == 1 : "FixedBoolVarImpl value should be taken in {0,1}";
    }

    @Override
    public int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat getBooleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean setToTrue(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean setToFalse(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar not() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void _setNot(BoolVar not) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNot(boolean isNot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
