/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.setDataStructures.iterable;

import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;
import java.util.Arrays;
import java.util.function.IntConsumer;

/**
 * Concrete implementation of {@link IntIterableSet} wherein values are stored in range set.
 * A range is made of two ints, the lower bound and the upper bound of the range.
 * A range can be a singleton, in that case, the lb and the ub are equal.
 * If the upper bound of range A is equal to lower bound of range B, then the two ranges can be merged into a single one.
 * <p>
 * Project: choco.
 *
 * @author Charles Prud'homme
 * @since 14/01/2016.
 */
public class IntIterableRangeSet implements IntIterableSet {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    public static final int MIN = Integer.MAX_VALUE / -2;

    public static final int MAX = Integer.MAX_VALUE / 2;

    /**
     * Store elements
     */
    protected int[] ELEMENTS;

    /**
     * Used size in {@link #ELEMENTS}.
     * To get the number of range simply divide by 2.
     */
    protected int SIZE;

    /**
     * Total number of elements in the set
     */
    protected int CARDINALITY;

    /**
     * Create an ISet iterator
     */
    private ISetIterator iter;

    /**
     * Every public method must preserve these invariants.
     */
    private void checkInvariants() {
        assert SIZE <= ELEMENTS.length;
        // is even
        assert (SIZE & 1) == 0;
        assert CARDINALITY >= 0;
    }

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Create an interval-based ordered set
     */
    public IntIterableRangeSet() {
        ELEMENTS = new int[10];
        SIZE = 0;
        CARDINALITY = 0;
    }

    /**
     * Create an interval-based ordered set initialized to [a,b]
     *
     * @param a lower bound of the interval
     * @param b upper bound of the interval
     */
    public IntIterableRangeSet(int a, int b) {
        if (a > b) {
            throw new IndexOutOfBoundsException("Incorrect bounds [" + a + "," + b + "]");
        }
        ELEMENTS = new int[10];
        SIZE = 2;
        CARDINALITY = Math.addExact(b + 1, -a);
        ELEMENTS[0] = a;
        ELEMENTS[1] = b;
    }

    /**
     * Create an interval-based ordered set initialized to singleton {e}
     * @param e singleton value
     */
    public IntIterableRangeSet(int e) {
        ELEMENTS = new int[10];
        SIZE = 2;
        CARDINALITY = 1;
        ELEMENTS[0] = ELEMENTS[1] = e;
    }

    /**
     * Create an interval-based ordered set initialized to an array of values
     * @param values some values
     */
    public IntIterableRangeSet(int[] values) {
        this();
        addAll(values);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toSmartString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbRanges() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int cardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int minOfRange(int r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int maxOfRange(int r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(int... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(IntIterableSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addAll(IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(IntIterableSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean retainAll(IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(IntIterableSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeAll(IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetType getSetType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addBetween(int a, int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeBetween(int f, int t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean retainBetween(int f, int t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValue(int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValueOut(int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValue(int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValueOut(int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(int o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntIterableRangeSet duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet copyFrom(IntIterableRangeSet me) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISetIterator newIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void plus(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISetIterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void minus(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void times(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rangeOf(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int rangeOf(int x, int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void grow(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void pushRange(int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void compact() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet flip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet flip(int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEachValueIn(IntConsumer c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEachValueOut(IntConsumer c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
