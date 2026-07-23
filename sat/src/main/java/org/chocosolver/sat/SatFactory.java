/*
 * This file is part of choco-sat, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.sat;

import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import static org.chocosolver.sat.SatSolver.makeLiteral;
import static org.chocosolver.sat.SatSolver.negated;

/**
 * <p>
 * Project: choco-sat.
 *
 * @author Charles Prud'homme
 * @since 07/03/2016.
 */
public interface SatFactory {

    SatSolver _me();

    default boolean addClause(int[] POSVARS, int[] NEGVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addTrue(int BOOLVAR) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addFalse(int BOOLVAR) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolEq(int LEFT, int RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolLe(int LEFT, int RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolLt(int LEFT, int RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolNot(int LEFT, int RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolOrArrayEqVar(int[] BOOLVARS, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolAndArrayEqVar(int[] BOOLVARS, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolOrEqVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolAndEqVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolXorEqVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolIsEqVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolIsNeqVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolIsLeVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolIsLtVar(int LEFT, int RIGHT, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolOrArrayEqualTrue(int... BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addBoolAndArrayEqualFalse(int... BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addAtMostOne(int... BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addAtMostNMinusOne(int... BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addSumBoolArrayGreaterEqVar(int[] BOOLVARS, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addMaxBoolArrayLessEqVar(int[] BOOLVARS, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addSumBoolArrayLessEqVar(int[] BOOLVARS, int TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
