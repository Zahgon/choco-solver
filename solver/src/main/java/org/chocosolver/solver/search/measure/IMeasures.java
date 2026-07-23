/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.measure;

import org.chocosolver.solver.objective.IBoundsManager;
import org.chocosolver.solver.search.SearchState;
import java.io.Serializable;
import java.text.DecimalFormat;

/**
 * Interface for providing resolution statistics
 *
 * @author Charles Prud'Homme, Jean-Guillaume Fages, Arnaud Malapert
 */
public interface IMeasures extends Serializable {

    /**
     * To transform time from nanoseconds to seconds
     */
    float IN_SEC = 1000 * 1000 * 1000f;

    /**
     * @return name of the model/solver observed
     */
    String getModelName();

    /**
     * @return the current world unique id
     */
    long getTimestamp();

    default float getTimeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the time count (in nano seconds), including initial propagation time count
     */
    long getTimeCountInNanoSeconds();

    default float getTimeToBestSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the time count (in nano seconds), including initial propagation time count
     */
    long getTimeToBestSolutionInNanoSeconds();

    default float getReadingTimeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the reading time count (in nano seconds).
     */
    long getReadingTimeCountInNanoSeconds();

    /**
     * @return the node count
     */
    long getNodeCount();

    /**
     * @return the backtrack count
     */
    long getBackTrackCount();

    /**
     * @return the fail count
     */
    long getFailCount();

    /**
     * @return the fixpoint count
     */
    long getFixpointCount();

    /**
     * @return the non chronological backtracks count
     */
    long getBackjumpCount();

    /**
     * @return the restart count
     */
    long getRestartCount();

    /**
     * @return the solution count of the measure
     */
    long getSolutionCount();

    /**
     * @return the decision count
     */
    long getDecisionCount();

    /**
     * @return the maximum depth of the search tree
     */
    long getMaxDepth();

    /**
     * @return the current depth in the search tree
     */
    long getCurrentDepth();

    /**
     * @return true iff the problem has an objective variable (i.e. optimization problem)
     */
    boolean hasObjective();

    /**
     * @return true iff the optimum has been found and proved
     */
    boolean isObjectiveOptimal();

    /**
     * @return the objective value of the best solution found (can be Integer or Double)
     */
    Number getBestSolutionValue();

    /**
     * @return the search state
     */
    SearchState getSearchState();

    /**
     * @return current bound manager
     */
    IBoundsManager getBoundsManager();

    default String toOneLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toDimacsString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toMultiLineString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Number[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toCSV() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
