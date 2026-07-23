/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.view;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.impl.scheduler.IntEvtScheduler;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.iterators.EvtScheduler;
import static org.chocosolver.solver.variables.events.IntEventType.BOUND;
import static org.chocosolver.solver.variables.events.IntEventType.DECUPP;
import static org.chocosolver.solver.variables.events.IntEventType.INCLOW;
import static org.chocosolver.solver.variables.events.IntEventType.INSTANTIATE;

/**
 * View for -V, where V is a IntVar or view
 * <p>
 * <p>
 * Based on "Views and Iterators for Generic Constraint Implementations" <br/>
 * C. Shulte and G. Tack.<br/>
 * Eleventh International Conference on Principles and Practice of Constraint Programming
 *
 * @author Charles Prud'homme
 * @since 23/08/11
 */
public class MinusView extends IntView<IntVar> {

    /**
     * Create a -<i>var<i/> view
     * @param var a integer variable
     */
    public MinusView(final IntVar var) {
        super("-(" + var.getName() + ")", var);
    }

    @Override
    public IIntDeltaMonitor monitorDelta(ICause propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateBounds(int lb, int ub, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean doInstantiateVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean doUpdateLowerBoundOfVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean doUpdateUpperBoundOfVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean doRemoveValueFromVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean doRemoveIntervalFromVar(int from, int to) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiatedTo(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getUB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValue(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValueOut(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValue(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValueOut(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DisposableValueIterator getValueIterator(boolean bottomUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DisposableRangeIterator getRangeIterator(boolean bottomUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IEventType transformEvent(IEventType evt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void justifyEvent(IntEventType mask, int one, int two, int three) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
