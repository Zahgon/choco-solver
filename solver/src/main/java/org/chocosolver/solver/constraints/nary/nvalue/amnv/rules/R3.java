/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.nvalue.amnv.rules;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.nary.nvalue.amnv.mis.F;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.graphs.UndirectedGraph;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetFactory;
import org.chocosolver.util.objects.setDataStructures.SetType;
import java.util.BitSet;

/**
 * R3 filtering rule (back-propagation)
 *
 * @author Jean-Guillaume Fages
 * @since 01/01/2014
 */
public class R3 implements R {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private int n;

    private int[] valToRem;

    private ISet[] learntEqualities;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public R3(int nbDecVars, Model model) {
        n = nbDecVars;
        valToRem = new int[31];
        learntEqualities = new ISet[n];
        for (int i = 0; i < n; i++) {
            learntEqualities[i] = SetFactory.makeStoredSet(SetType.BITSET, 0, model);
        }
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public void filter(IntVar[] vars, UndirectedGraph graph, F heur, Propagator aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void enforceEq(int i, int j, IntVar[] vars, Propagator aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
