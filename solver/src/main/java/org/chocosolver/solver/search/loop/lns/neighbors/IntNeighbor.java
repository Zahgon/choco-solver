/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.lns.neighbors;

import org.chocosolver.solver.Solution;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import java.util.function.Consumer;

/**
 * An abstract class that defines services required for the LNS to select some IntVar to freeze-unfreeze. <br/>
 *
 * @author Charles Prud'homme
 * @since 18/06/13
 */
public abstract class IntNeighbor implements INeighbor {

    protected final IntVar[] variables;

    protected final int[] values;

    protected IntNeighbor(IntVar[] variables) {
        this.variables = variables;
        this.values = new int[variables.length];
    }

    @Override
    public void recordSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void freeze(int i) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadFromSolution(Solution solution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachIntVar(Consumer<IntVar> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
