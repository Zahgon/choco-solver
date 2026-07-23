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

import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.set.*;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.util.tools.ArrayUtils;

/**
 * Interface to make constraints over SetVar
 *
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 * @since 4.0.0
 */
public interface ISetConstraintFactory {

    //***********************************************************************************
    // BASICS : union/inter/subset/card
    //***********************************************************************************
    default Constraint union(IntVar[] ints, SetVar union) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint union(SetVar[] sets, SetVar unionSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint intersection(SetVar[] sets, SetVar intersectionSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint intersection(SetVar[] sets, SetVar intersectionSet, boolean boundConsistent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint subsetEq(SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint nbEmpty(SetVar[] sets, int nbEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint nbEmpty(SetVar[] sets, IntVar nbEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint offSet(SetVar set1, SetVar set2, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notEmpty(SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // SUM
    //***********************************************************************************
    default Constraint sum(SetVar set, IntVar sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sumElements(SetVar indices, int[] weights, IntVar sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sumElements(SetVar indices, int[] weights, int offset, IntVar sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // MAX - MIN
    //***********************************************************************************
    default Constraint max(SetVar set, IntVar maxElementValue, boolean notEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint max(SetVar indices, int[] weights, int offset, IntVar maxElementValue, boolean notEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint min(SetVar set, IntVar minElementValue, boolean notEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint min(SetVar indices, int[] weights, int offset, IntVar minElementValue, boolean notEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // CHANNELING CONSTRAINTS : bool/int/graph
    //***********************************************************************************
    default Constraint setBoolsChanneling(BoolVar[] bools, SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint setBoolsChanneling(BoolVar[] bools, SetVar set, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint setsIntsChanneling(SetVar[] sets, IntVar[] ints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint setsIntsChanneling(SetVar[] sets, IntVar[] ints, int offset1, int offset2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // MINIZINC API
    //***********************************************************************************
    default Constraint disjoint(SetVar set1, SetVar set2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allDisjoint(SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allDifferent(SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allEqual(SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint partition(SetVar[] sets, SetVar universe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint inverseSet(SetVar[] sets, SetVar[] invSets, int offset1, int offset2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint symmetric(SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint symmetric(SetVar[] sets, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint element(IntVar index, SetVar[] sets, SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint element(IntVar index, SetVar[] sets, int offset, SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint member(SetVar[] sets, SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint member(final IntVar intVar, final SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint member(final int cst, final SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notMember(final IntVar intVar, final SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notMember(final int cst, final SetVar set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
