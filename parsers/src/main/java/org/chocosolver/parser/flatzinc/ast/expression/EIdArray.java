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
import org.chocosolver.parser.flatzinc.ast.Datas;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;

/*
* User : CPRUDHOM
* Mail : cprudhom(a)emn.fr
* Date : 11 janv. 2010
* Since : Choco 2.1.1
*
* Class for array index expressions definition based on flatzinc-like objects.
*/
public final class EIdArray extends Expression {

    public final String name;

    public final int index;

    final Object object;

    public EIdArray(Datas datas, String id, int i) {
        super(EType.IDA);
        this.name = id;
        this.index = i;
        Object array = datas.get(name);
        if (int_arr.isInstance(array)) {
            object = ((int[]) array)[index - 1];
        } else if (bool_arr.isInstance(array)) {
            object = ((boolean[]) array)[index - 1] ? 1 : 0;
        } else {
            object = ((Object[]) array)[index - 1];
        }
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
    public IntVar[] toIntVarArray(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetVar setVarValue(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetVar[] toSetVarArray(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int[] bools_to_ints(boolean[] bar) {
        final int[] values = new int[bar.length];
        for (int i = 0; i < bar.length; i++) {
            values[i] = bar[i] ? 1 : 0;
        }
        return values;
    }
}
