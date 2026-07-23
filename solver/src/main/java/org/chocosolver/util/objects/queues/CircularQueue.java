/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.queues;

/**
 * A fixed sized circular queue optimized for removing first and last elements.
 * Some few (essential regarding the usage) methods are implemented.
 * <br/>
 * Be aware of the size computation: the modulo operation is not efficient in java.
 * On the other hand, the modulo of powers of 2 can alternatively be expressed as a bitwise AND operation:
 * <br/>
 * x % 2n == x & (2n - 1)
 * <br/>
 * That is why the size of the data is automatically set to the closest greater powers of 2 value.
 *
 * @author Charles Prud'homme
 * @since 29 sept. 2010
 */
public class CircularQueue<E> {

    //***********************************************************************************
    // VARIABLE
    //***********************************************************************************
    private E[] elementData;

    // head points to the first logical element in the array, and
    // tail points to the element following the last.  This means
    // that the list is empty when head == tail.  It also means
    // that the elementData array has to have an extra space in it.
    private int head = 0;

    private int tail = 0;

    // Strictly speaking, we don't need to keep a handle to size,
    // as it can be calculated programmatically, but keeping it
    // makes the algorithms faster.
    private int size = 0;

    private int capacity;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    @SuppressWarnings({ "unchecked" })
    public CircularQueue(int size) {
        size = closestGreater2n(size);
        elementData = (E[]) new Object[size];
        capacity = size;
    }

    //***********************************************************************************
    // API
    //***********************************************************************************
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addFirst(E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean addLast(E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int indexOf(E elem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E pollFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E pollLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public E remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // PRIVATE METHODS
    //***********************************************************************************
    /**
     * Compute the powers of 2 value immediately greater to <code>size</code>
     *
     * @param size the curent number of element
     * @return the powers of 2 value immediately greater to <code>size</code>
     */
    private static int closestGreater2n(int size) {
        if (size == 0)
            return 2;
        int _size = Integer.highestOneBit(size) << 1;
        assert (_size >= size);
        return _size;
    }

    // The convert() method takes a logical index (as if head was
    // always 0) and calculates the index within elementData
    private int convert(int base, int delta) {
        return (base + delta) & (capacity - 1);
    }

    @SuppressWarnings("SameParameterValue")
    private E pollAndClean(boolean clean) {
        if (size == 0) {
            return null;
        }
        int pos = convert(head, 0);
        // an interesting application of try/finally is to avoid
        // having to use local variables
        E tmp = elementData[pos];
        if (clean) {
            // Let gc do its work
            elementData[pos] = null;
        }
        // optimized for FIFO access, i.e. adding to back and
        // removing from front
        if (pos == head) {
            head = convert(head, 1);
        }
        size--;
        return tmp;
    }

    /**
     * Double the capacity of this deque.  Call only when full, i.e.,
     * when head and tail have wrapped around to become equal.
     */
    private void doubleCapacity() {
        assert head == tail;
        int p = head;
        int n = capacity;
        // number of elements to the right of p
        int r = n - p;
        int newCapacity = n << 1;
        if (newCapacity < 0)
            throw new IllegalStateException("Sorry, deque too big");
        Object[] a = new Object[newCapacity];
        System.arraycopy(elementData, p, a, 0, r);
        System.arraycopy(elementData, 0, a, r, p);
        //noinspection unchecked
        elementData = (E[]) a;
        head = 0;
        tail = n;
        capacity = newCapacity;
    }
}
