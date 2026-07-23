/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.learn;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.variables.IntVar;
import java.util.Optional;

/**
 * An abstract class for event recording utility.
 * <p>
 * Created by cprudhom on 09/12/14.
 * Project: choco.
 */
public abstract class AbstractEventObserver {

    /**
     * A default observer that does nothing on events
     */
    public static final AbstractEventObserver SILENT_OBSERVER = new AbstractEventObserver() {
    };

    public void removeValue(IntVar var, int val, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateLowerBound(IntVar var, int value, int old, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateUpperBound(IntVar var, int value, int old, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void instantiateTo(IntVar var, int val, ICause cause, int oldLB, int oldUB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pushDecisionLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void undo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Implications> getGI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
