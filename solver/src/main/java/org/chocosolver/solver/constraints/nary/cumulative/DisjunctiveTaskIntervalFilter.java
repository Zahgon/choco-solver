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

import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.sort.ArraySort;

/**
 * @author Jean-Guillaume FAGES
 */
public class DisjunctiveTaskIntervalFilter extends CumulFilter {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private TIntArrayList list = new TIntArrayList();

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    public DisjunctiveTaskIntervalFilter(int nbMaxTasks) {
        super(nbMaxTasks);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public void filter(IntVar[] s, IntVar[] d, IntVar[] e, IntVar[] h, IntVar capa, ISet tasks, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
