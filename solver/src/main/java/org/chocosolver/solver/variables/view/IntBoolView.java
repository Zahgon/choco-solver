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

import org.chocosolver.memory.IStateBool;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.delta.IEnumDelta;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.delta.OneValueDelta;
import org.chocosolver.solver.variables.delta.monitor.OneValueDeltaMonitor;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.impl.AbstractVariable;
import org.chocosolver.solver.variables.impl.scheduler.BoolEvtScheduler;
import org.chocosolver.util.iterators.DisposableRangeBoundIterator;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.iterators.DisposableValueBoundIterator;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSet;

/**
 * An abstract class for boolean views over {@link org.chocosolver.solver.variables.IntVar}.
 *
 * @see EqView
 * @see LeqView
 * <p>
 * Project: choco-solver.
 * @author Charles Prud'homme
 * @since 04/12/2018.
 */
public abstract class IntBoolView extends IntView<IntVar> implements BoolVar {

    /**
     * indicate if the view is fixed
     */
    protected IStateBool fixed;

    /**
     * A constant value
     */
    public final int cste;

    /**
     * Associate boolean variable expressing not(this)
     */
    private BoolVar not;

    /**
     * For boolean expression purpose
     */
    private boolean isNot = false;

    /**
     * To iterate over removed values
     */
    IEnumDelta delta = NoDelta.singleton;

    /**
     * Set to <tt>true</tt> if this variable reacts is associated with at least one propagator which
     * reacts on value removal
     */
    boolean reactOnRemoval = false;

    /**
     * A view based on <i>var<i/> and a constant
     *
     * @param var  an integer variable
     * @param cste an int
     */
    IntBoolView(final IntVar var, String op, final int cste) {
        super("(" + var.getName() + op + cste + ")", var);
        this.cste = cste;
        this.fixed = var.getModel().getEnvironment().makeBool(false);
    }

    @Override
    public final void notify(IEventType event) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean setToTrue(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean setToFalse(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean removeValue(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean removeValues(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean removeAllValuesBut(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean removeInterval(int from, int to, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean updateLowerBound(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean updateUpperBound(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean updateBounds(int lb, int ub, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final DisposableValueIterator getValueIterator(boolean bottomUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final DisposableRangeIterator getRangeIterator(boolean bottomUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void createDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public final IIntDeltaMonitor monitorDelta(ICause propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void _setNot(BoolVar neg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final BoolVar not() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean hasNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isLit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void setNot(boolean isNot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
