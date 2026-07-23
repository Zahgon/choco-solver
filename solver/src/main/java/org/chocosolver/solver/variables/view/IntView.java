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
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.delta.IDelta;
import org.chocosolver.solver.variables.delta.IntDelta;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.impl.AbstractVariable;
import org.chocosolver.util.iterators.DisposableRangeBoundIterator;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.iterators.DisposableValueBoundIterator;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.iterators.IntVarValueIterator;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSet;
import java.util.Iterator;
import java.util.function.Consumer;

/**
 * "A view implements the same operations as a variable. A view stores a reference to a variable.
 * Invoking an operation on the view executes the appropriate operation on the view's variable."
 * <p/>
 * Based on "Views and Iterators for Generic Constraint Implementations" <br/>
 * C. Shulte and G. Tack.<br/>
 * Eleventh International Conference on Principles and Practice of Constraint Programming
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 18/03/11
 */
public abstract class IntView<I extends IntVar> extends AbstractVariable implements IView, IntVar {

    /**
     * Observed variable
     */
    protected final I var;

    /**
     * To store removed values
     */
    protected IntDelta delta;

    /**
     * Value iterator
     */
    DisposableValueIterator _viterator;

    /**
     * Range iterator
     */
    DisposableRangeIterator _riterator;

    /**
     * Value iterator allowing for(int i:this) loops
     */
    private IntVarValueIterator _javaIterator = new IntVarValueIterator(this);

    /**
     * Create a view based on {@code var}
     * @param name name of the view
     * @param var observed variable
     */
    IntView(String name, I var) {
        super(name, var.getModel());
        this.var = var;
        this.delta = NoDelta.singleton;
        this.var.subscribeView(this);
    }

    protected boolean doInstantiateVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doUpdateLowerBoundOfVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doUpdateUpperBoundOfVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doRemoveValueFromVar(int value) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean doRemoveIntervalFromVar(int from, int to) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public boolean removeInterval(int from, int to, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAllValuesBut(IntIterableSet values, ICause cause) throws ContradictionException {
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
    public int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar getVariable() {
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
    public boolean hasEnumeratedDomain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IDelta getDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Variable o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notify(IEventType event) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IEventType transformEvent(IEventType evt) {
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

    @Override
    public void forEachIntVar(Consumer<IntVar> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
