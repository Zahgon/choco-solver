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

import gnu.trove.iterator.TIntIterator;
import gnu.trove.set.hash.TIntHashSet;
import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.constraints.nary.automata.FA.IAutomaton;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import static java.lang.Integer.MAX_VALUE;
import static java.lang.Integer.MIN_VALUE;
import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.lang.String.format;

/**
 * An interface dedicated to list decomposition of some constraints.
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 12/06/2018.
 */
public interface IDecompositionFactory extends ISelf<Model> {

    default void cumulativeTimeDec(IntVar[] starts, int[] durations, int[] heights, int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] element(IntVar value, int[][] matrix, IntVar rowIndex, int rowOffset, IntVar colIndex, int colOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] element(IntVar value, IntVar[][] matrix, IntVar rowIndex, int rowOffset, IntVar colIndex, int colOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default IntVar[] regularDec(IntVar[] vars, IAutomaton automaton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void binPackingDec(IntVar[] bin, int[] w, IntVar[] load, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
