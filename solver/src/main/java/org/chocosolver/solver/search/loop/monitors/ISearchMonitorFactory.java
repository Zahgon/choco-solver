/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.monitors;

import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.search.limits.*;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.criteria.Criterion;
import org.chocosolver.util.tools.TimeUtils;

/**
 * Interface to define some search monitors to be used
 * @author Charles Prud'homme
 * @author Jean-Guillaume Fages
 */
public interface ISearchMonitorFactory extends ISelf<Solver> {

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    default void setNoGoodRecordingFromSolutions(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setNoGoodRecordingFromRestarts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    default void limitSearch(Criterion aStopCriterion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void limitNode(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Defines a limit over the number of fails allowed during the resolution.
     * WHen the limit is reached, the resolution is stopped.
     * @param limit maximal number of fails
     */
    default void limitFail(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void limitBacktrack(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void limitSolution(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void limitRestart(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void limitTime(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void limitTime(String duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void attach(Solution solution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
