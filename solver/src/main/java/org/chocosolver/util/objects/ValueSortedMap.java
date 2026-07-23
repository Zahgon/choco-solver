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

import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Predicate;

/**
 * A map which ensures key uniqueness and order over values.
 *
 * @param <E> key's type
 * @author Charles Prud'homme
 * @implSpec The value is necessarily a primitive integer greater or equal to 0. <p> Project:
 * choco-solver.
 * @since 30/01/2017.
 */
public class ValueSortedMap<E> {

    /**
     * Default value for no entry
     */
    private static final int NO_ENTRY = -1;

    /**
     * Set : values -> E
     */
    TObjectIntHashMap<E> map;

    /**
     * Ordered set : values -> E
     */
    TreeMap<Integer, E> rmap;

    /**
     * Create a doubly-linked set E <-> value, where value is a int.
     * Keys are unique, so do values.
     * Value can be retrieved through key and key can be retrieved through value.
     * In addition, values are sorted.
     */
    public ValueSortedMap() {
        this.map = new TObjectIntHashMap<>(16, .5f, NO_ENTRY);
        this.rmap = new TreeMap<>();
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(E k, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void replace(E k, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getValue(E k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getValueOrDefault(E k, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLastValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLowerValue(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int pollLastValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(E k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean removeIf(Predicate<? super E> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
