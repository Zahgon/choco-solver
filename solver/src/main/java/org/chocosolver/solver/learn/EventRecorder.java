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
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.view.IView;
import java.util.Optional;

/**
 * An explanation engine that learns general constraint from failures.
 * <p>
 * Project: choco-solver.
 * @author Charles Prud'homme
 * @since 25/01/2017.
 */
public class EventRecorder extends AbstractEventObserver {

    /**
     * The implication graph
     */
    private final Implications mIG;

    /**
     * Create an explanation engine which is able to learn general constraint on conflict
     * @param solver solver this class relies on
     */
    public EventRecorder(Solver solver) {
        mIG = new LazyImplications(solver.getModel());
        solver.setEventObserver(this);
    }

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

    @Override
    public void pushDecisionLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Implications> getGI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void undo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
