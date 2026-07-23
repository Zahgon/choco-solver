/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.extension;

import org.chocosolver.solver.Settings;
import org.chocosolver.solver.constraints.Operator;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;
import static org.chocosolver.util.tools.ArrayUtils.concat;

/**
 * A Factory to ease generation of tuples.
 * One may keep in mind that tuples generation directly depends on the product of domain cardinality, but also on the algorithm defines in the filter.
 * and thus may be time consuming!
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 24/04/2014
 */
public class TuplesFactory {

    TuplesFactory() {
    }

    public static Tuples generateTuples(TupleValidator filter, boolean feasible, int[]... doms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples generateTuples(TupleValidator filter, boolean feasible, IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // BEWARE: PLEASE, keep signatures sorted by increasing arity and alphabetical order!!
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // BINARIES
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Tuples absolute(IntVar VAR1, IntVar VAR2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples arithm(IntVar VAR1, String OP, IntVar VAR2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples element(IntVar VALUE, int[] TABLE, IntVar INDEX, int OFFSET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples element(IntVar VALUE, int[][] MATRIX, IntVar ROWINDEX, int ROWOFFSET, IntVar COLINDEX, int COLOFFSET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples modulo(IntVar VAR1, int m, IntVar VAR2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples power(IntVar VAR1, IntVar VAR2, final int POWER) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples square(IntVar VAR1, IntVar VAR2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // TERNARIES
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Tuples eucl_div(IntVar DIVIDEND, IntVar DIVISOR, IntVar RESULT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples maximum(IntVar VAR1, IntVar VAR2, IntVar MAX) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples minimum(IntVar VAR1, IntVar VAR2, IntVar MIN) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples modulo(IntVar VAR1, IntVar VAR2, IntVar RES) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples minus(IntVar VAR1, IntVar VAR2, IntVar RESULT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples plus(IntVar VAR1, IntVar VAR2, IntVar RESULT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples times(IntVar VAR1, IntVar VAR2, IntVar RESULT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // NARIES
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static Tuples allDifferent(IntVar... VARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples allEquals(IntVar... VARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples lex_chain_less(IntVar... VARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples lex_chain_less_eq(IntVar... VARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples scalar(IntVar[] VARS, final int[] COEFFS, IntVar SCALAR, final int SCALAR_COEFF) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples scalar(IntVar[] VARS, final int[] COEFFS, final String OPERATOR, IntVar SCALAR, final int SCALAR_COEFF, int CSTE) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Tuples sum(IntVar[] VARS, final String OPERATOR, IntVar SUM, int CSTE) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean canBeTupled(IntVar... VARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
