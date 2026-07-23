/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.flatzinc.ast.expression;

import org.chocosolver.parser.Exit;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;

/*
* User : CPRUDHOM
* Mail : cprudhom(a)emn.fr
* Date : 8 janv. 2010
* Since : Choco 2.1.1
*
* Class for expression definition based on flatzinc-like objects.
*/
public abstract class Expression {

    public enum EType {

        ANN,
        ARR,
        BOO,
        IDA,
        IDE,
        INT,
        SET_B,
        SET_L,
        STR
    }

    @SuppressWarnings({ "InstantiatingObjectToGetClassObject" })
    protected static final Class int_arr = new int[0].getClass();

    @SuppressWarnings({ "InstantiatingObjectToGetClassObject" })
    protected static final Class bool_arr = new boolean[0].getClass();

    final EType typeOf;

    protected Expression(EType typeOf) {
        this.typeOf = typeOf;
    }

    public final EType getTypeOf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] toIntArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[][] toIntMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean boolValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean[] toBoolArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoolVar boolVarValue(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoolVar[] toBoolVarArray(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntVar intVarValue(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntVar[] toIntVarArray(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetVar setVarValue(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetVar[] toSetVarArray(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
