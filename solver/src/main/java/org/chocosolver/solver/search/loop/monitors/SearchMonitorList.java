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

import org.chocosolver.solver.exception.ContradictionException;
import java.util.ArrayList;
import java.util.List;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 09/05/11
 */
public final class SearchMonitorList implements IMonitorClose, IMonitorContradiction, IMonitorDownBranch, IMonitorInitialize, IMonitorOpenNode, IMonitorRestart, IMonitorSolution, IMonitorUpBranch {

    /**
     * Close monitors
     */
    private List<IMonitorClose> mclos = new ArrayList<>();

    /**
     * Contradiction monitors
     */
    private List<IMonitorContradiction> mcont = new ArrayList<>();

    /**
     * Down branch monitors
     */
    private List<IMonitorDownBranch> mdbra = new ArrayList<>();

    /**
     * Initialize monitors
     */
    private List<IMonitorInitialize> minit = new ArrayList<>();

    /**
     * Open node monitors
     */
    private List<IMonitorOpenNode> mopno = new ArrayList<>();

    /**
     * Restart monitors
     */
    private List<IMonitorRestart> mrest = new ArrayList<>();

    /**
     * Solution monitors
     */
    private List<IMonitorSolution> msolu = new ArrayList<>();

    /**
     * Up branch monitors
     */
    private List<IMonitorUpBranch> mubra = new ArrayList<>();

    @Override
    public void beforeInitialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterInitialize(boolean correct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeOpenNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterOpenNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeDownBranch(boolean left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterDownBranch(boolean left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeUpBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterUpBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onContradiction(ContradictionException cex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeRestart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterRestart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(ISearchMonitor sm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean contains(ISearchMonitor sm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(ISearchMonitor sm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
