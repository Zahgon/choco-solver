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

/**
 * A neighbor which is based on mutliple neighbors.
 * They are called sequentially.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 18/06/13
 */
public class SequenceNeighborhood implements INeighbor {

    /**
     * neighbor currently selected
     */
    int who;

    /**
     * number of neighbors declared
     */
    protected int count;

    /**
     * neighbors declared
     */
    protected INeighbor[] neighbors;

    /**
     * Number of time each neighbor succeed in finding a solution
     */
    int[] counters;

    public SequenceNeighborhood(INeighbor... neighbors) {
        this.neighbors = neighbors;
        who = 0;
        count = neighbors.length;
        counters = new int[count];
        counters[0] = -1;
    }

    @Override
    public void recordSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadFromSolution(Solution solution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fixSomeVariables() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void restrictLess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isSearchComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void nextNeighbor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
