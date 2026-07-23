/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints;

import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.solver.constraints.nary.sat.PropSat;
import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.nary.cnf.ILogical;
import org.chocosolver.solver.constraints.nary.cnf.LogOp;
import org.chocosolver.solver.constraints.nary.cnf.LogicTreeToolBox;
import org.chocosolver.solver.constraints.reification.LocalConstructiveDisjunction;
import org.chocosolver.solver.variables.BoolVar;

/**
 * A factory dedicated to SAT.
 * <p/>
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 15/07/13
 */
public interface ISatFactory extends ISelf<Model> {

    default boolean addClauses(LogOp TREE) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClauses(BoolVar[] POSLITS, BoolVar[] NEGLITS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClauseTrue(BoolVar BOOLVAR) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClauseFalse(BoolVar BOOLVAR) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolEq(BoolVar LEFT, BoolVar RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolLe(BoolVar LEFT, BoolVar RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolLt(BoolVar LEFT, BoolVar RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolNot(BoolVar LEFT, BoolVar RIGHT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolOrArrayEqVar(BoolVar[] BOOLVARS, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolAndArrayEqVar(BoolVar[] BOOLVARS, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolOrEqVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolAndEqVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolXorEqVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolIsEqVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolIsNeqVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolIsLeVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolIsLtVar(BoolVar LEFT, BoolVar RIGHT, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolOrArrayEqualTrue(BoolVar[] BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesBoolAndArrayEqualFalse(BoolVar[] BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesAtMostOne(BoolVar[] BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesAtMostNMinusOne(BoolVar[] BOOLVARS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesSumBoolArrayGreaterEqVar(BoolVar[] BOOLVARS, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesMaxBoolArrayLessEqVar(BoolVar[] BOOLVARS, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addClausesSumBoolArrayLessEqVar(BoolVar[] BOOLVARS, BoolVar TARGET) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean addConstructiveDisjunction(Constraint... cstrs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
