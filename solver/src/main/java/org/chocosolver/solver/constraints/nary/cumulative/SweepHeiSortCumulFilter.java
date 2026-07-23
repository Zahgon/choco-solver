/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.cumulative;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.sort.ArraySort;
import org.chocosolver.util.sort.IntComparator;

/**
 * Alternative implementation of Sweep-based Time-Table for cumulative
 * The set of variables to be pruned is sorted by decreasing heights, not time
 * @author Jean-Guillaume Fages, Thierry Petit
 * @since 16/10/13
 */
public class SweepHeiSortCumulFilter extends SweepCumulFilter {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private final int[] sortedTasks;

    private final ArraySort taskSorter;

    private final IntComparator comparator;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public SweepHeiSortCumulFilter(int n) {
        super(n);
        sortedTasks = new int[n];
        taskSorter = new ArraySort(n, false, true);
        comparator = (i1, i2) -> hlb[map[i2]] - hlb[map[i1]];
    }

    //***********************************************************************************
    // GENERAL METHODS
    //***********************************************************************************
    @Override
    public void filter(IntVar[] s, IntVar[] d, IntVar[] e, IntVar[] h, IntVar capa, ISet tasks, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // SWEEP ALGORITHM
    //***********************************************************************************
    @Override
    protected boolean sweep(IntVar capamax, IntVar[] h, int nbT, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void generateMinEvents(int nbT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // DEBUG ONLY
    //***********************************************************************************`
    protected boolean checkSort(IntVar[] h, int nbT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
