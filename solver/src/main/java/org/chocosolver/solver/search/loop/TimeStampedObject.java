/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop;

import org.chocosolver.memory.IEnvironment;

/**
 * Class for factorizing code of time stamped objects
 * <br/>
 *
 * @author Jean-Guillaume Fages
 * @since 24/04/2014
 */
public abstract class TimeStampedObject {

    private int timestamp = -1;

    private final IEnvironment environment;

    public TimeStampedObject(IEnvironment environment) {
        this.environment = environment;
    }

    public final IEnvironment getEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTimeStamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean needReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void resetStamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
