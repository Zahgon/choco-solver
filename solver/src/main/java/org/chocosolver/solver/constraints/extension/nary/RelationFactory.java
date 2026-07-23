/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.extension.nary;

import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.variables.IntVar;

/**
 * <p>
 * Project: choco.
 * @author Charles Prud'homme
 * @since 21/12/2015.
 */
class RelationFactory {

    public static LargeRelation makeLargeRelation(Tuples tuples, IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IterTuplesTable makeIterableRelation(Tuples tuples, IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TuplesList makeListBasedRelation(Tuples tuples, IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
