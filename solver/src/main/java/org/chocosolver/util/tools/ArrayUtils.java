/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.tools;

import static java.lang.reflect.Array.newInstance;
import gnu.trove.list.array.TIntArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;

/**
 * This class contains various methods for manipulating arrays.
 * <br/>
 *
 * @author Charles Prud'homme, Jean-Guillaume Fages, Rene Helmke
 * @since 17 sept. 2010
 */
public enum ArrayUtils {
    ;

    public static int[] array(int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] linspace(int begin, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "RedundantCast" })
    public static int[] getColumn(final int[][] array, final int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "RedundantCast" })
    public static double[] getColumn(final double[][] array, final int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "RedundantCast" })
    public static <T> T[] getColumn(final T[][] array, final int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "RedundantCast" })
    public static <T> T[] getColumn(final T[][] array, final int c, Class<? extends T[]> newType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> int length(final T[]... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> boolean contains(T[] array, T obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> T get(int index, final T[]... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> T get(int index, final List<T>... arrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] append(T[]... toAppend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static IntVar[] append(IntVar[]... toAppend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static BoolVar[] append(BoolVar[]... toAppend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] concat(T[] array, T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static IntVar[] concat(IntVar[] array, IntVar... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static BoolVar[] concat(BoolVar[] array, BoolVar... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static int[] append(int[]... toAppend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static int[] concat(int[] array, int... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void inverseSign(int[] tab) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void reverse(int[] tab) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> void reverse(T[] tab) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> void permutation(int[] permutation, T[] tab) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> List<T> toList(T[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] toArray(Class c, List<T> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> T[] toArray(T... elt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T[] toArray(List<T> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[][] transpose(T[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[][] transpose(int[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] flatten(T[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] flatten(T[][][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T[] flattenSubMatrix(int iMin, int iLength, int jMin, int jLength, T[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] flatten(int[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] createNonRedundantSortedValues(TIntArrayList values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T extends Comparable<T>> T[] sort(Set<T> set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[][][][] swallowCopy(int[][][][] arr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[][][] swallowCopy(int[][][] arr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] zeroToNShuffle(int nb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] zeroToNShuffle(int nb, long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void randomPermutations(int[] tab, Random r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void randomPermutations(int[] tab, long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> void randomPermutations(E[] tab, Random r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <E> void randomPermutations(E[] tab, long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int binarySearchInc(int[] a, int fromIndex, int toIndex, int key, boolean gq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] mergeAndSortIfNot(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
