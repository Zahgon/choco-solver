/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables;

import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.Settings;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.impl.*;
import org.chocosolver.util.objects.setDataStructures.SetType;
import org.chocosolver.util.tools.ArrayUtils;
import org.chocosolver.util.tools.VariableUtils;

/**
 * Interface to make variables (BoolVar, IntVar, RealVar and SetVar)
 *
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 * @author Charles Prud'homme
 * @since 4.0.0
 */
@SuppressWarnings("unused")
public interface IVariableFactory extends ISelf<Model> {

    /**
     * Default prefix for constants
     */
    String CSTE_NAME = "cste -- ";

    //*************************************************************************************
    // BOOLEAN VARIABLES
    //*************************************************************************************
    default BoolVar boolVar(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar boolVar(String name, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar boolVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar boolVar(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ARRAY
    default BoolVar[] boolVarArray(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar[] boolVarArray(String name, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // MATRIX
    default BoolVar[][] boolVarMatrix(int dim1, int dim2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar[][] boolVarMatrix(String name, int dim1, int dim2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // INTEGER VARIABLES
    //*************************************************************************************
    // SINGLE
    default IntVar intVar(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(int lb, int ub, boolean boundedDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(String name, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(String name, int lb, int ub, boolean boundedDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(String name, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar intVar(String name, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ARRAY
    default IntVar[] intVarArray(int size, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] intVarArray(int size, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] intVarArray(int size, int lb, int ub, boolean boundedDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] intVarArray(String name, int size, int lb, int ub, boolean boundedDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] intVarArray(String name, int size, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] intVarArray(String name, int size, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // MATRIX
    default IntVar[][] intVarMatrix(int dim1, int dim2, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[][] intVarMatrix(int dim1, int dim2, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[][] intVarMatrix(int dim1, int dim2, int lb, int ub, boolean boundedDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[][] intVarMatrix(String name, int dim1, int dim2, int lb, int ub, boolean boundedDomain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[][] intVarMatrix(String name, int dim1, int dim2, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[][] intVarMatrix(String name, int dim1, int dim2, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // TASK VARIABLES
    //*************************************************************************************
    default Task taskVar(IntVar s, int d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Task taskVar(IntVar s, IntVar d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Task taskVar(IntVar s, int d, IntVar e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Task taskVar(IntVar s, IntVar d, IntVar e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Task[] taskVarArray(IntVar[] s, IntVar[] p, IntVar[] e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Task[][] taskVarMatrix(IntVar[][] s, IntVar[][] p, IntVar[][] e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // REAL VARIABLES
    //*************************************************************************************
    default RealVar realVar(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar realVar(String name, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar realVar(double value, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar realVar(double lb, double ub, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar realVar(String name, double lb, double ub, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ARRAY
    default RealVar[] realVarArray(int size, double lb, double ub, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar[] realVarArray(String name, int size, double lb, double ub, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // MATRIX
    default RealVar[][] realVarMatrix(int dim1, int dim2, double lb, double ub, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default RealVar[][] realVarMatrix(String name, int dim1, int dim2, double lb, double ub, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // SET VARIABLES
    //*************************************************************************************
    default SetVar setVar(int[] lb, int[] ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SetVar setVar(int... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SetVar setVar(String name, int[] lb, int[] ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SetVar setVar(String name, int... value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ARRAY
    default SetVar[] setVarArray(int size, int[] lb, int[] ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SetVar[] setVarArray(String name, int size, int[] lb, int[] ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // MATRIX
    default SetVar[][] setVarMatrix(int dim1, int dim2, int[] lb, int[] ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SetVar[][] setVarMatrix(String name, int dim1, int dim2, int[] lb, int[] ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //*************************************************************************************
    // UTILS
    //*************************************************************************************
    default void checkIntDomainRange(String NAME, int MIN, int MAX) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void checkRealDomainRange(String NAME, double MIN, double MAX) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BoolVar[] toBoolVar(IntVar... ivars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String generateName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String generateName(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
