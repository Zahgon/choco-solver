/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.alldifferent.algo;

import java.util.BitSet;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.graphs.DirectedGraph;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetType;

/**
 * Algorithm of Alldifferent with AC
 *
 * Uses Zhang algorithm in the paper of IJCAI-18
 * "A Fast Algorithm for Generalized Arc Consistency of the Alldifferent Constraint"
 *
 * @author Jean-Guillaume Fages, Jia'nan Chen
 */
public class AlgoAllDiffACFast extends AlgoAllDiffAC {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    /**
     * The 'distinction' set is used to hold variables belonging to Γ(A)
     * and values belonging to A in the paper.
     */
    private BitSet distinction;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public AlgoAllDiffACFast(IntVar[] variables, ICause cause) {
        super(variables, cause);
        n = vars.length;
        distinction = new BitSet(n2);
    }

    protected void makeDigraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // PRUNING
    //***********************************************************************************
    void distinguish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void buildSCC() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean filterVar(int i) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
