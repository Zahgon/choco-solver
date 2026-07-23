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
 * An abstract class for backtrackable long.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 29/04/13
 */
public abstract class IStateLong {

    protected final IEnvironment environment;

    protected long currentValue;

    protected int timeStamp;

    public IStateLong(IEnvironment env, long i) {
        environment = env;
        currentValue = i;
        timeStamp = environment.getWorldIndex();
    }

    public final long get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Modifies the value and stores if needed the former value on the
     * trailing stack.
     */
    public abstract void set(long y);

    public void _set(final long y, final int wstamp) {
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
