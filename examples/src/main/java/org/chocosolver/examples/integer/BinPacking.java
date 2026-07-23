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

import org.chocosolver.examples.AbstractProblem;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.variables.IntVar;
import java.util.ArrayList;
import java.util.List;
import static java.lang.System.out;

/**
 * Bin packing example
 * put items into bins so that bin load is balanced
 *
 * Illustrates the enumeration of optimal solutions
 *
 * @author Jean-Guillaume Fages
 */
public class BinPacking extends AbstractProblem {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    int nbItems;

    IntVar[] bins;

    int[] weights;

    int nbBins;

    IntVar[] loads;

    IntVar minLoad;

    List<Solution> solutions = new ArrayList<>();

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public void buildModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ConstantConditions")
    @Override
    public void solve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // DATA
    //***********************************************************************************
    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final static int[] d1_w = new int[] { 2, 5, 3, 4, 12, 9, 1, 0, 5, 6, 2, 4 };

    private final static int d1_nb = 3;
}
