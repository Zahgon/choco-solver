/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.lns;

import org.chocosolver.solver.search.loop.lns.neighbors.*;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;

/**
 * Factory to creates INeighbor objects that configures LNS
 * @author Charles Prud'homme, Jean-Guillaume Fages
 */
public class INeighborFactory {

    public static INeighbor blackBox(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntNeighbor random(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntNeighbor random(long seed, IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntNeighbor propagationGuided(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntNeighbor propagationGuided(long seed, IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntNeighbor reversedPropagationGuided(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntNeighbor reversedPropagationGuided(long seed, IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static INeighbor sequencer(INeighbor... neighbors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static INeighbor setVarRandom(SetVar setVar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
