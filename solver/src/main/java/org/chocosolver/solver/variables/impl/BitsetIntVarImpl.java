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

import org.chocosolver.memory.IEnvironment;
import org.chocosolver.memory.IStateBitSet;
import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.EnumDelta;
import org.chocosolver.solver.variables.delta.IEnumDelta;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.delta.monitor.EnumDeltaMonitor;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.impl.scheduler.IntEvtScheduler;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.iterators.IntVarValueIterator;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSet;
import java.util.Iterator;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 18 nov. 2010
 */
public final class BitsetIntVarImpl extends AbstractVariable implements IntVar {

    /**
     * Set to <tt>true</tt> if this variable reacts is associated with at least one propagator which reacts
     * on value removal
     */
    private boolean reactOnRemoval = false;

    /**
     * Bitset of available values -- includes offset
     */
    private final IStateBitSet VALUES;

    /**
     * Lower bound of the current domain -- includes offset
     */
    private final IStateInt LB;

    /**
     * Upper bound of the current domain -- includes offset
     */
    private final IStateInt UB;

    /**
     * Current size of domain
     */
    private final IStateInt SIZE;

    /**
     * offset of the lower bound and the first value in the domain
     */
    private final int OFFSET;

    /**
     * number of total bits used
     */
    private final int LENGTH;

    /**
     * To iterate over removed values
     */
    private IEnumDelta delta = NoDelta.singleton;

    /**
     * To iterate over values in the domain
     */
    private DisposableValueIterator _viterator;

    /**
     * To iterate over ranges
     */
    private DisposableRangeIterator _riterator;

    /**
     * Value iterator allowing for(int i:this) loops
     */
    private IntVarValueIterator _javaIterator;

    /**
     * Create an enumerated IntVar based on a bitset
     * @param name name of the variable
     * @param sortedValues original domain values
     * @param model declaring model
     */
    public BitsetIntVarImpl(String name, int[] sortedValues, Model model) {
        super(name, model);
        IEnvironment env = model.getEnvironment();
        OFFSET = sortedValues[0];
        int capacity = sortedValues[sortedValues.length - 1] - OFFSET + 1;
        this.VALUES = env.makeBitSet(capacity);
        for (int sortedValue : sortedValues) {
            this.VALUES.set(sortedValue - OFFSET);
        }
        this.LB = env.makeInt(0);
        this.UB = env.makeInt(capacity - 1);
        this.SIZE = env.makeInt(VALUES.cardinality());
        LENGTH = capacity;
    }

    /**
     * Create an enumerated IntVar based on a bitset
     * @param name name of the variable
     * @param min lower bound
     * @param max upper bound
     * @param model declaring model
     */
    public BitsetIntVarImpl(String name, int min, int max, Model model) {
        super(name, model);
        IEnvironment env = this.model.getEnvironment();
        this.OFFSET = min;
        int capacity = max - min + 1;
        this.VALUES = env.makeBitSet(capacity);
        this.VALUES.set(0, max - min + 1);
        this.LB = env.makeInt(0);
        this.UB = env.makeInt(max - min);
        this.SIZE = env.makeInt(capacity);
        LENGTH = capacity;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public boolean removeValue(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeValues(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void notifyRemovals(int count, ICause cause) throws ContradictionException {
        SIZE.set(count);
        IntEventType e = IntEventType.REMOVE;
        if (count == 1) {
            e = IntEventType.INSTANTIATE;
        }
        this.notifyPropagators(e, cause);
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
    public boolean isInstantiated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiatedTo(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(int aValue) {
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
    public int nextValue(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValueOut(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValue(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValueOut(int aValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasEnumeratedDomain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IEnumDelta getDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////
    ///// methode liees au fait qu'une variable est observable /////
    ////////////////////////////////////////////////////////////////
    @Override
    public void createDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public IIntDeltaMonitor monitorDelta(ICause propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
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
