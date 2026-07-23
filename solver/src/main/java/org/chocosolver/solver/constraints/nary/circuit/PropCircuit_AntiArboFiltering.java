/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.circuit;

import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;

/**
 * Propagator for circuit constraint based on dominators
 * Redundant propagator
 *
 * @author Jean-Guillaume Fages
 */
public class PropCircuit_AntiArboFiltering extends PropCircuit_ArboFiltering {

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public PropCircuit_AntiArboFiltering(IntVar[] succs, int offSet, CircuitConf conf) {
        super(succs, offSet, conf);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    protected void filterFromDom(int duplicatedNode) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
