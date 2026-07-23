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
import org.chocosolver.solver.variables.SetVar;
import java.util.Collections;
import java.util.List;

/*
* User : CPRUDHOM
* Mail : cprudhom(a)emn.fr
* Date : 11 janv. 2010
* Since : Choco 2.1.1
*
* Class for array expressions based on flatzinc-like objects.
*/
public final class EArray extends Expression {

    public final List<Expression> what;

    public EArray(List<Expression> what) {
        super(EType.ARR);
        this.what = what;
    }

    public EArray() {
        super(EType.ARR);
        this.what = Collections.emptyList();
    }

    public Expression getWhat_i(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] toIntArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean[] toBoolArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar[] toBoolVarArray(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar[] toIntVarArray(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetVar[] toSetVarArray(Model solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
