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

import com.github.cpprofiler.Connector;
import org.chocosolver.solver.Solver;
import java.io.Closeable;
import java.io.IOException;

/**
 * A search monitor to send data to <a href="https://github.com/cp-profiler/cp-profiler">cp-profiler</a>.
 * It enables to profile and to visualize Constraint Programming. An installation is needed and is
 * described <a href="https://github.com/cp-profiler/cp-profiler">here</a>. This monitor relies on
 * its <a href="https://github.com/cp-profiler/java-integration">java integration</a>. <p> Note that
 * CPProfiler is {@link Closeable} and can be used as follow: <p>
 * <pre> {@code
 * Model model = ProblemMaker.makeCostasArrays(7);
 *  try (CPProfiler profiler = new CPProfiler(model)) {
 *      while (model.getSolver().solve()) ;
 *      out.println(model.getSolver().getSolutionCount());
 * }
 * }</pre>
 * <p> <p> Created by cprudhom on 22/10/2015. Project: choco.
 *
 * @author Charles Prud'homme
 * @since 3.3.2
 */
public class CPProfiler extends SearchViz {

    /**
     * Used to communicate every node
     */
    private Connector connector;

    /**
     * Active connection to <a href="https://github.com/cp-profiler/cp-profiler">cp-profiler</a>.
     * This requires cp-profiler to be installed and launched before.
     *
     * @param aSolver     solver to observe resolution
     * @param sendDomain set to <i>true</i> to send domain into 'info' field (beware, it can
     *                   increase the memory consumption and slow down the overall execution), set
     *                   to <i>false</i> otherwise.
     */
    public CPProfiler(Solver aSolver, boolean sendDomain) {
        super(aSolver, sendDomain);
    }

    @Override
    protected boolean connect(String label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void disconnect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void sendNode(int nc, int pid, int alt, int kid, int rid, String label, String info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void sendSolution(int nc, int pid, int alt, int kid, int rid, String label, String info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void sendFailure(int nc, int pid, int alt, int kid, int rid, String label, String info) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void sendRestart(int rid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void send(int nc, int pid, int alt, int kid, int rid, Connector.NodeStatus status, String label, String info) {
        try {
            connector.createNode(nc, pid, alt, kid, status).setRestartId(rid).setLabel(label).setInfo(info).send();
        } catch (IOException e) {
            System.err.println("Lost connection with CPProfiler. No more information will be sent.");
            connected = false;
        }
    }
}
