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
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;

/**
 */
class IterTuplesTable extends TuplesList {

    /**
     * number of variables
     */
    private final int nbVar;

    /**
     * lower bound of each variable
     */
    private final int[] lowerbounds;

    /**
     * upper bound of each variable
     */
    private final int[] ranges;

    /**
     * table[i][j] gives the table of supports as an int[] for value j of variable i
     */
    private int[][][] table;

    public IterTuplesTable(Tuples tuples, IntVar[] vars) {
        super(tuples, vars);
        nbVar = vars.length;
        lowerbounds = new int[nbVar];
        ranges = new int[nbVar];
        for (int i = 0; i < nbVar; i++) {
            lowerbounds[i] = vars[i].getLB();
            ranges[i] = vars[i].getUB() - lowerbounds[i] + 1;
        }
        table = new int[nbVar][][];
        for (int i = 0; i < nbVar; i++) {
            table[i] = new int[ranges[i]][];
            int[] nbsups = getNbSupportFor(i);
            for (int j = 0; j < nbsups.length; j++) {
                table[i][j] = new int[nbsups[j]];
            }
        }
        buildInitialListOfSupports();
    }

    // required for duplicate method, should not be called by default
    private IterTuplesTable(int[][] tuplesIndexes, int n, int[] lowerbounds, int[] ranges, int[][][] table) {
        super(tuplesIndexes);
        this.nbVar = n;
        this.lowerbounds = lowerbounds;
        this.ranges = ranges;
        this.table = table;
    }

    public int[] getNbSupportFor(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void buildInitialListOfSupports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[][][] getTableLists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int seekNextTuple(int oldidx, int var, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbSupport(int var, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRelationOffset(int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean checkTuple(int[] tuple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
