/*
 * This file is part of examples, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.examples.integer;

/**
 * Stable marriage problem in Choco3
 *
 * Translation of the OPL version from
 * Pascal Van Hentenryck "The OPL Optimization Programming Language"
 * E.g.
 * http://www.comp.rgu.ac.uk/staff/ha/ZCSP/additional_problems/stable_marriage/stable_marriage.pdf
 *
 * Choco3 model by Hakan Kjellerstrand (hakank@gmail.com)
 * http://www.hakank.org/choco3/
 */
import org.chocosolver.examples.AbstractProblem;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.nary.cnf.LogOp;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;
import org.kohsuke.args4j.Option;
import static java.lang.System.out;
import static org.chocosolver.solver.constraints.nary.cnf.LogOp.implies;
import static org.chocosolver.solver.search.strategy.Search.minDomLBSearch;
import static org.chocosolver.util.tools.ArrayUtils.append;

public class StableMarriage extends AbstractProblem {

    @Option(name = "-problem", usage = "Problem instance (default 1.", required = false)
    int problem = 1;

    //
    // From Pascal Van Hentenryck's OPL book
    //
    int[][][] van_hentenryck = { // rankWomen
    { { 1, 2, 4, 3, 5 }, { 3, 5, 1, 2, 4 }, { 5, 4, 2, 1, 3 }, { 1, 3, 5, 4, 2 }, { 4, 2, 3, 5, 1 } }, // rankMen
    { { 5, 1, 2, 4, 3 }, { 4, 1, 3, 2, 5 }, { 5, 3, 2, 4, 1 }, { 1, 5, 4, 3, 2 }, { 4, 3, 2, 1, 5 } } };

    //
    // Data from MathWorld
    // http://mathworld.wolfram.com/StableMarriageProblem.html
    //
    int[][][] mathworld = { // rankWomen
    { { 3, 1, 5, 2, 8, 7, 6, 9, 4 }, { 9, 4, 8, 1, 7, 6, 3, 2, 5 }, { 3, 1, 8, 9, 5, 4, 2, 6, 7 }, { 8, 7, 5, 3, 2, 6, 4, 9, 1 }, { 6, 9, 2, 5, 1, 4, 7, 3, 8 }, { 2, 4, 5, 1, 6, 8, 3, 9, 7 }, { 9, 3, 8, 2, 7, 5, 4, 6, 1 }, { 6, 3, 2, 1, 8, 4, 5, 9, 7 }, { 8, 2, 6, 4, 9, 1, 3, 7, 5 } }, // rankMen
    { { 7, 3, 8, 9, 6, 4, 2, 1, 5 }, { 5, 4, 8, 3, 1, 2, 6, 7, 9 }, { 4, 8, 3, 9, 7, 5, 6, 1, 2 }, { 9, 7, 4, 2, 5, 8, 3, 1, 6 }, { 2, 6, 4, 9, 8, 7, 5, 1, 3 }, { 2, 7, 8, 6, 5, 3, 4, 1, 9 }, { 1, 6, 2, 3, 8, 5, 4, 9, 7 }, { 5, 6, 9, 1, 2, 8, 4, 3, 7 }, { 6, 1, 4, 7, 5, 8, 3, 9, 2 } } };

    //
    // Data from
    // http://www.csee.wvu.edu/~ksmani/courses/fa01/random/lecnotes/lecture5.pdf
    //
    int[][][] problem3 = { // rankWomen
    { { 1, 2, 3, 4 }, { 4, 3, 2, 1 }, { 1, 2, 3, 4 }, { 3, 4, 1, 2 } }, // rankMen"
    { { 1, 2, 3, 4 }, { 2, 1, 3, 4 }, { 1, 4, 3, 2 }, { 4, 3, 1, 2 } } };

    //
    // Data from
    // http://www.comp.rgu.ac.uk/staff/ha/ZCSP/additional_problems/stable_marriage/stable_marriage.pdf
    // page 4
    //
    int[][][] problem4 = { // rankWomen
    { { 1, 5, 4, 6, 2, 3 }, { 4, 1, 5, 2, 6, 3 }, { 6, 4, 2, 1, 5, 3 }, { 1, 5, 2, 4, 3, 6 }, { 4, 2, 1, 5, 6, 3 }, { 2, 6, 3, 5, 1, 4 } }, // rankMen
    { { 1, 4, 2, 5, 6, 3 }, { 3, 4, 6, 1, 5, 2 }, { 1, 6, 4, 2, 3, 5 }, { 6, 5, 3, 4, 2, 1 }, { 3, 1, 2, 4, 5, 6 }, { 2, 3, 1, 6, 5, 4 } } };

    int[][][] ranks;

    int n;

    IntVar[] wife;

    IntVar[] husband;

    @Override
    public void buildModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configureSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void solve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
wife   :  [1, 0, 4, 2, 3]
husband:  [1, 0, 3, 4, 2]

wife   :  [1, 2, 4, 0, 3]
husband:  [3, 0, 1, 4, 2]

wife   :  [3, 0, 1, 2, 4]
husband:  [1, 2, 3, 0, 4]

   */
    //
    // main
    //
    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
