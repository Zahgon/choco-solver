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
import org.chocosolver.solver.objective.ObjectiveFactory;
import org.chocosolver.solver.search.SearchState;

/**
 * Object which stores resolution information to get statistics
 *
 * @author Charles Prud'Homme, Arnaud Malapert
 */
public class Measures implements IMeasures, Cloneable {

    private static final long serialVersionUID = -474763044797821410L;

    //***********************************************************************************
    // VARIABLE
    //***********************************************************************************
    /**
     * Name of the model observed -- no reference to the model should be done in this class
     */
    protected String modelName;

    /**
     * Search state
     */
    protected SearchState state;

    /**
     * Reference to the bound manager
     */
    protected IBoundsManager boundsManager;

    /**
     * Indicates if the optimal value has been proven for the objective (set to <tt>true</tt>).
     */
    protected boolean objectiveOptimal;

    /**
     * Counts the number of solutions found so far.
     */
    protected long solutionCount;

    /**
     * Counts the time spent so far, starting from solver construction call.
     */
    protected long timeCount;

    /**
     * Gives the time to get the best (or first in case of satisfaction problems) solution.
     */
    protected long timeToBestSolution;

    /**
     * Counts the time spent into reading the model
     */
    protected long readingTimeCount;

    /**
     * Counts the number of nodes opened so far.
     */
    protected long nodeCount;

    /**
     * Counts the number of backtracks done so far.
     */
    protected long backtrackCount;

    /**
     * Counts the number of failures encountered so far.
     */
    protected long failCount;

    /**
     * Counts the number of restarts done so far.
     */
    protected long restartCount;

    /**
     * Stores the overall maximum depth
     */
    protected long maxDepth;

    /**
     * Stores the current depth
     */
    protected long depth;

    /**
     * Stores the number of fixpoints
     */
    protected long fixpointCount;

    /**
     * Counts the number of non chronological backtracks done so far.
     */
    protected long backjumpCount;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Create empty measures.
     */
    public Measures(String modelName) {
        super();
        this.modelName = modelName;
        this.state = SearchState.NEW;
        this.boundsManager = ObjectiveFactory.SAT();
    }

    /**
     * Copy constructor
     * with shallow copy of the bounds manager.
     * @param measures to copy
     */
    public Measures(IMeasures measures) {
        super();
        modelName = measures.getModelName();
        state = measures.getSearchState();
        boundsManager = measures.getBoundsManager();
        objectiveOptimal = measures.isObjectiveOptimal();
        solutionCount = measures.getSolutionCount();
        timeCount = measures.getTimeCountInNanoSeconds();
        readingTimeCount = measures.getReadingTimeCountInNanoSeconds();
        nodeCount = measures.getNodeCount();
        backtrackCount = measures.getBackTrackCount();
        restartCount = measures.getRestartCount();
        failCount = measures.getFailCount();
        depth = measures.getCurrentDepth();
        maxDepth = measures.getMaxDepth();
    }

    //****************************************************************************************************************//
    //**************************************** GETTERS ***************************************************************//
    //****************************************************************************************************************//
    @Override
    public final long getBackTrackCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getFailCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getFixpointCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getBackjumpCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getNodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimeCountInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimeToBestSolutionInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getReadingTimeCountInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getRestartCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getMaxDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getCurrentDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isObjectiveOptimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean hasObjective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Number getBestSolutionValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final SearchState getSearchState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getModelName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final IBoundsManager getBoundsManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getSolutionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getDecisionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
