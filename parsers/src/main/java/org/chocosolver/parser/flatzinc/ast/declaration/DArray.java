/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.flatzinc.ast.declaration;

import java.util.List;

/*
* User : CPRUDHOM
* Mail : cprudhom(a)emn.fr
* Date : 8 janv. 2010
* Since : Choco 2.1.1
*
* Array-index declaration in flatzinc format, like 'array [index] of what'.
*/
public final class DArray extends Declaration {

    final List<Declaration> indices;

    final Declaration what;

    public DArray(List<Declaration> indices, Declaration what) {
        super(DType.ARRAY);
        this.indices = indices;
        this.what = what;
    }

    public int getDimension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Declaration getIndex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Declaration getWhat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
