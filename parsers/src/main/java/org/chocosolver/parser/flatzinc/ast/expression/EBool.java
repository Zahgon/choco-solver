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

import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;

/*
* User : CPRUDHOM
* Mail : cprudhom(a)emn.fr
* Date : 11 janv. 2010
* Since : Choco 2.1.1
*
* Class for boolean expressions definition based on flatzinc-like objects.
*/
public final class EBool extends Expression {

    public final boolean value;

    public static final EBool instanceTrue = new EBool(true);

    public static final EBool instanceFalse = new EBool(false);

    public static EBool make(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EBool(boolean value) {
        super(EType.BOO);
        this.value = value;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] toIntArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean boolValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean[] toBoolArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar boolVarValue(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar[] toBoolVarArray(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar intVarValue(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar[] toIntVarArray(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[][] toIntMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
