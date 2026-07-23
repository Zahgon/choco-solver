/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.move;

import org.chocosolver.cutoffseq.GeometricalCutoffStrategy;
import org.chocosolver.cutoffseq.ICutoffStrategy;
import org.chocosolver.cutoffseq.LubyCutoffStrategy;
import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.search.limits.ICounter;
import org.chocosolver.solver.search.limits.SolutionCounter;
import org.chocosolver.solver.search.loop.lns.neighbors.INeighbor;
import org.chocosolver.solver.search.restart.MonotonicRestartStrategy;
import org.chocosolver.util.criteria.LongCriterion;

/**
 * Interface to define how to explore the search space from a macro perspective
 * (DFS, LDS, LNS, etc.)
 * @author Charles Prud'Homme
 * @author Jean-Guillaume Fages
 */
public interface IMoveFactory extends ISelf<Solver> {

    default void setDFS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLDS(int discrepancy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setDDS(int discrepancy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setHBFS(double a, double b, long N) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setRestarts(LongCriterion restartCriterion, ICutoffStrategy restartStrategy, int restartsLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLubyRestart(long scaleFactor, ICounter restartStrategyLimit, int restartLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setGeometricalRestart(long base, double geometricalFactor, ICounter restartStrategyLimit, int restartLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setRestartOnSolutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLNS(INeighbor neighbor, ICounter restartCounter, Solution bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLNS(INeighbor neighbor, Solution bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLNS(INeighbor neighbor, ICounter restartCounter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLNS(INeighbor neighbor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
