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
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Objects;
import java.util.function.LongSupplier;

/**
 * Object which stores resolution information to get statistics
 *
 * @author Charles Prud'Homme, Arnaud Malapert
 * @since 3.0.0
 */
public final class MeasuresRecorder extends Measures {

    private static final long serialVersionUID = -2027525308178413040L;

    /**
     * When the clock watch starts
     */
    private long startingTime;

    transient private LongSupplier currentNanoTime;

    /**
     * Create a measures recorder
     */
    public MeasuresRecorder(String modelName) {
        super(modelName);
        currentNanoTime = () -> timeCount;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        getTimeCountInNanoSeconds();
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        // our "pseudo-constructor"
        in.defaultReadObject();
        // now we are a "live" object again, so let's run rebuild and start
        currentNanoTime = () -> timeCount;
    }

    @Override
    public long getTimeCountInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTimeToBestSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startStopwatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void stopStopwatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //****************************************************************************************************************//
    //**************************************** SETTERS ***************************************************************//
    //****************************************************************************************************************//
    public final void setModelName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setObjectiveOptimal(boolean objectiveOptimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //****************************************************************************************************************//
    //**************************************** INCREMENTERS **********************************************************//
    //****************************************************************************************************************//
    public final void incNodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incBackTrackCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incBackjumpCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incFailCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incFixpointCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incRestartCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incSolutionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setSearchState(SearchState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setBoundsManager(IBoundsManager boundsManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void setReadingTimeCount(long readingTimeCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
