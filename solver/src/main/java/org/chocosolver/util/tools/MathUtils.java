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

/**
 * various mathematics utilities. The functions do not exist in the basic math package Math.*
 *
 * @author Charles Prud'homme, Arnaud Malapert
 * @version 2.0.1
 * @since 8 dec. 2008 version 2.0.1</br>
 */
public final class MathUtils {

    /**
     * Precision for rounded logarithm.
     */
    public final static double ROUNDED_LOG_PRECISION = 10000;

    public final static double LOG10_2 = Math.log10(2);

    private MathUtils() {
        //do nothing
    }

    public static long factorial(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int combinaison(int n, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isPowerOfTwo(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int pow(int value, int exp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double log(double value, double exponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double roundedLog(double value, double exponent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int sum(int[] values, int begin, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int sumFrom(int[] values, int begin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int sumTo(int[] values, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int sum(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int sum(int[][] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int max(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int max(int[][] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int min(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int min(int[][] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int divFloor(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int divCeil(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int safeAdd(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int safeSubstract(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int safeMultiply(int x, int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int safeCast(long x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double log2(double a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
