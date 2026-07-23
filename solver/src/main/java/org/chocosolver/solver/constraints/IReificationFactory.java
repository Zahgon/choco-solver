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

import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.reification.*;
import org.chocosolver.solver.search.SearchState;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;

/**
 * Interface to reify constraints
 *
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 * @since 4.0.0
 */
public interface IReificationFactory extends ISelf<Model> {

    //***********************************************************************************
    // Non-reifiable reification constraints
    //***********************************************************************************
    default void ifThenElse(Constraint ifCstr, Constraint thenCstr, Constraint elseCstr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void ifThenElse(BoolVar ifVar, Constraint thenCstr, Constraint elseCstr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void ifThen(Constraint ifCstr, Constraint thenCstr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void ifThen(BoolVar ifVar, Constraint thenCstr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void ifOnlyIf(Constraint cstr1, Constraint cstr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reification(BoolVar var, Constraint cstr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXeqC(IntVar X, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXneC(IntVar X, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXeqY(IntVar X, IntVar Y, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXneY(IntVar X, IntVar Y, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXeqYC(IntVar X, IntVar Y, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXneYC(IntVar X, IntVar Y, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXltC(IntVar X, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXgtC(IntVar X, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXltY(IntVar X, IntVar Y, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXgtY(IntVar X, IntVar Y, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXleY(IntVar X, IntVar Y, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXgeY(IntVar X, IntVar Y, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXltYC(IntVar X, IntVar Y, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXgtYC(IntVar X, IntVar Y, int C, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXinS(IntVar X, IntIterableRangeSet S, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void reifyXnotinS(IntVar X, IntIterableRangeSet S, BoolVar B) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
