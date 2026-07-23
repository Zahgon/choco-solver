/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.memory;

/**
 * An abstract class for backtrackable boolean.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 29/04/13
 */
public abstract class IStateBool {

    protected final IEnvironment environment;

    protected boolean currentValue;

    protected int timeStamp;

    public IStateBool(IEnvironment env, boolean i) {
        environment = env;
        currentValue = i;
        timeStamp = environment.getWorldIndex();
    }

    public final boolean get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Modifies the value and stores if needed the former value on the
     * trailing stack.
     */
    public abstract void set(boolean y);

    public void _set(final boolean y, final int wstamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void overrideTimeStamp(int aTimeStamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
