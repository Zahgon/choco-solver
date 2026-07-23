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

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.exception.ContradictionException;

/**
 * An interface that defines services required for the LNS
 * to select variables to freeze-unfreeze (for any type of variables). <br/>
 *
 * @author Charles Prud'homme
 * @since 18/06/13
 */
public interface INeighbor extends ICause {

    default void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Record values of decision variables to freeze some ones during the next LNS run
     */
    void recordSolution();

    /**
     * Freezes some variables in order to have a fast computation. The fixed variables are declared
     * as decisions in the decision path.
     */
    void fixSomeVariables() throws ContradictionException;

    default void restrictLess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isSearchComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Load a solution and record it
     *
     * @param solution a solution to record
     */
    void loadFromSolution(Solution solution);
}
