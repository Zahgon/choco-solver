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

import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.objects.RealInterval;
import java.util.Arrays;
import java.util.stream.IntStream;
import static java.util.Arrays.stream;

/**
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 28/04/2016.
 */
public class VariableUtils {

    public static int[] boundsForAddition(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForScalar(IntVar[] vars, int[] coeffs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForAddition(RealVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int[] bound(long... values) {
        return new int[] { MathUtils.safeCast(stream(values).min().getAsLong()), MathUtils.safeCast(stream(values).max().getAsLong()) };
    }

    private static double[] bound(double... values) {
        return new double[] { stream(values).min().getAsDouble(), stream(values).max().getAsDouble() };
    }

    public static int[] boundsForSubstraction(IntVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForSubstraction(RealVar x, RealVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForMultiplication(IntVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForMultiplication(RealVar x, RealVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForDivision(IntVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForDivision(RealVar x, RealVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForModulo(IntVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForPow(IntVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForPow(RealVar x, RealVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForAtan2(RealVar x, RealVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForMinimum(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForMinimum(RealVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int[] boundsForMaximum(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] boundsForMaximum(RealVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long domainCardinality(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double searchSpaceSize(IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean intersect(IntVar x, IntVar y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntVar[] toIntVar(Model model, int... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isConstant(Variable var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isView(Variable var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInt(Variable var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSet(Variable var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isReal(Variable var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
