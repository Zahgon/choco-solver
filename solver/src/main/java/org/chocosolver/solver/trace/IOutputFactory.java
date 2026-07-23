/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.trace;

import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.search.loop.monitors.IMonitorClose;
import org.chocosolver.solver.search.loop.monitors.IMonitorContradiction;
import org.chocosolver.solver.search.loop.monitors.IMonitorDownBranch;
import org.chocosolver.solver.search.loop.monitors.IMonitorInitialize;
import org.chocosolver.solver.search.loop.monitors.IMonitorSolution;
import org.chocosolver.solver.trace.frames.StatisticsPanel;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.tools.StringUtils;

/**
 * This aims at simplifying resolution trace output by providing
 * a unique entry point for most (not to say all) resolution message.
 * <br/>
 *
 * @author Charles Prud'homme
 * @version choco
 * @since 12/11/14
 */
public interface IOutputFactory extends ISelf<Solver> {

    /**
     * Set the current output stream (default is System.out)
     *
     * @param printStream a print stream
     */
    void setOut(PrintStream printStream);

    /**
     * @return the current output stream (default is System.out)
     */
    PrintStream getOut();

    /**
     * Set the current error stream (default is System.err)
     *
     * @param printStream a print stream
     */
    void setErr(PrintStream printStream);

    /**
     * @return the current error stream (default is System.err)
     */
    PrintStream getErr();

    default void printVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printShortFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printShortStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printCSVStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showShortStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showShortStatisticsOnShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showSolutions(final IMessage message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showSolutions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showDecisions(final IMessage message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showDecisions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showContradiction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showStatisticsDuringResolution(long f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showDashboard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void showDashboard(long refresh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Closeable outputSearchTreeToGraphviz(String gvFilename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Closeable outputSearchTreeToGephi(String gexfFilename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Closeable outputSearchTreeToCPProfiler(boolean domain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void constraintNetworkToGephi(String gexfFilename) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printDistanceMatrix(List<Solution> solutions, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void printDifferenceMatrix(List<Solution> solutions) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////
    /**
     * The default solution message format
     */
    class DefaultSolutionMessage implements IMessage {

        /**
         * Solver to output
         */
        private Solver solver;

        /**
         * Create a solution message
         * @param solver solver to output
         */
        public DefaultSolutionMessage(Solver solver) {
            this.solver = solver;
        }

        @Override
        public String print() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private String print(Variable[] vars) {
            StringBuilder s = new StringBuilder(32);
            for (Variable v : vars) {
                s.append(v).append(' ');
            }
            return s.toString();
        }
    }

    /**
     * The default decision message format
     */
    class DefaultDecisionMessage implements IMessage {

        /**
         * Solver to output
         */
        private Solver solver;

        /**
         * Create a decision message
         * @param solver solver to output
         */
        public DefaultDecisionMessage(Solver solver) {
            this.solver = solver;
        }

        @Override
        public String print() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
