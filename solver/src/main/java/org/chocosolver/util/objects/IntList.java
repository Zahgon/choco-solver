/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects;

import java.util.Arrays;

/**
 * A specific implementation for list of integers.
 * Created by cprudhom on 20/10/2015.
 * Project: choco.
 */
public class IntList {

    /**
     * Default initial capacity.
     */
    private static final int DEFAULT_CAPACITY = 10;

    /**
     * The maximum size of array to allocate.
     * Some VMs reserve some header words in an array.
     * Attempts to allocate larger arrays may result in
     * OutOfMemoryError: Requested array size exceeds VM limit
     */
    private static final int MAX_ARRAY_SIZE = Integer.MAX_VALUE - 8;

    /**
     * The array buffer into which the elements of the ArrayList are stored.
     */
    private int[] elements;

    /**
     * The size of the ArrayList (the number of elements it contains).
     */
    private int size;

    /**
     * Constructs an empty list with the initial capacity of 10
     */
    public IntList() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Constructs an empty list with the specified initial capacity.
     */
    public IntList(int initialCapacity) {
        this.elements = new int[initialCapacity];
        this.size = 0;
    }

    /**
     * Constructs a list containing the elements of <code>values</code>.
     *
     * @param values the values that are to be placed in this list
     */
    public IntList(int... values) {
        this.size = values.length;
        this.elements = new int[size];
        System.arraycopy(values, 0, elements, 0, size);
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity - elements.length > 0) {
            int oldCapacity = elements.length;
            int newCapacity = oldCapacity + (oldCapacity >> 1);
            if (newCapacity - minCapacity < 0)
                newCapacity = minCapacity;
            if (newCapacity - MAX_ARRAY_SIZE > 0)
                newCapacity = MAX_ARRAY_SIZE;
            // minCapacity is usually close to size, so this is a win:
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getQuick(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void replace(int index, int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void replaceQuick(int index, int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addAt(int index, int element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addAll(IntList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeRange(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
