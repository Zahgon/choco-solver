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

import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import java.util.Arrays;

/**
 * <p>
 * Project: choco.
 * @author Charles Prud'homme
 * @since 25/01/2016.
 */
public class IntIterableSetUtils {

    public static IntIterableRangeSet extract(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void copyIn(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntIterableRangeSet complement(IntIterableRangeSet set, int lbu, int ubu) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntIterableRangeSet plus(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void plus(IntIterableRangeSet setr, IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void plus(IntIterableRangeSet setr, IntIterableRangeSet set1, int l, int u) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntIterableRangeSet minus(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void minus(IntIterableRangeSet setr, IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void minus(IntIterableRangeSet setr, IntIterableRangeSet set1, int l, int u) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntIterableRangeSet intersection(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static void intersection(IntIterableRangeSet setr, IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static void intersection(IntIterableRangeSet setr, IntIterableRangeSet set1, int from, int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean intersectionOf(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntIterableRangeSet union(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static void union(IntIterableRangeSet setr, IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean unionOf(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void union(IntIterableRangeSet set, IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean includedIn(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean includedIn(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean notIncludedIn(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean intersect(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    public static boolean intersect(IntIterableRangeSet set1, IntIterableRangeSet set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
