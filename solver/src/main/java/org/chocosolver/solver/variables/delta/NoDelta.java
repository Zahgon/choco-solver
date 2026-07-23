/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.delta;

import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.SolverException;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 10/02/11
 */
public enum NoDelta implements IEnumDelta, IIntervalDelta, ISetDelta {

    singleton;

    @Override
    public void add(int value, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void lazyClear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IEnvironment getEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int lb, int ub, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLB(int idx) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getUB(int idx) throws IndexOutOfBoundsException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int get(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ICause getCause(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getSize(int kerOrEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int get(int index, int kerOrEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ICause getCause(int index, int kerOrEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
