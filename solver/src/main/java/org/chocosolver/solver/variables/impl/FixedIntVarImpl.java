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
import org.chocosolver.solver.variables.IVariableMonitor;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.impl.scheduler.IntEvtScheduler;
import org.chocosolver.solver.variables.view.IView;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.iterators.IntVarValueIterator;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSet;
import java.util.Iterator;

/**
 * A IntVar with one domain value.
 * <p>
 * Based on "Views and Iterators for Generic Constraint Implementations",
 * C. Schulte and G. Tack
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 04/02/11
 */
public class FixedIntVarImpl extends AbstractVariable implements IntVar {

    /**
     * The constant this variable relies on.
     */
    protected final int constante;

    /**
     * Reusable iterator over values.
     */
    private DisposableValueIterator _viterator;

    /**
     * Reusable iterator over ranges.
     */
    private DisposableRangeIterator _riterator;

    /**
     * Value iterator allowing for(int i:this) loops
     */
    private IntVarValueIterator _javaIterator = new IntVarValueIterator(this);

    /**
     * Creates a variable whom domain is natively reduced to the singleton {<code>constante</code>}.
     * @param name name of the variable
     * @param constante value its domain is reduced to
     * @param model the declaring model
     */
    public FixedIntVarImpl(String name, int constante, Model model) {
        super(name, model);
        this.constante = constante;
    }

    @Override
    public boolean removeValue(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeValues(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAllValuesBut(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeInterval(int from, int to, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean instantiateTo(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateLowerBound(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateUpperBound(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateBounds(int lb, int ub, ICause cause) throws ContradictionException {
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
    public int getDomainSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRange() {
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
    public boolean hasEnumeratedDomain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NoDelta getDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //void (a constant receives no event)
    @Override
    public void addMonitor(IVariableMonitor monitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //void (a constant receives no event)
    @Override
    public void removeMonitor(IVariableMonitor monitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //void (a constant receives no event)
    @Override
    public void subscribeView(IView view) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public IIntDeltaMonitor monitorDelta(ICause propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //void (a constant receives no event)
    @Override
    public void notifyPropagators(IEventType event, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //void (a constant receives no event)
    @Override
    public void notifyMonitors(IEventType event) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //void (a constant receives no event)
    @Override
    public void notifyViews(IEventType event, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public DisposableValueIterator getValueIterator(boolean bottomUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DisposableRangeIterator getRangeIterator(boolean bottomUp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Integer> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
