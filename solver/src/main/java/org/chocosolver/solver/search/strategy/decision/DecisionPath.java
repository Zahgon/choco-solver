/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.decision;

import org.chocosolver.memory.IEnvironment;
import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * To handle set of decisions.
 * <p>
 * Decisions are added to this set of decisions with a call to {@link #pushDecision(Decision)},
 * Decisions are then applied in a call to {@link #buildNext()} and {@link #apply()},
 * and removed in a call to {@link #synchronize()}.
 * </br>
 * Only one decision can be added at the same level.
 * The last declared will erased the previous ones.
 * Only one decision is applied/removed at a time.
 * </br>
 * First decision is <b>always</b> {@link RootDecision#ROOT}, so, {@link #size()} returns at least 1.
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 11/03/2016.
 */
public class DecisionPath extends DecisionMaker implements Serializable {

    /**
     * Current decision path.
     */
    private List<Decision> decisions;

    IStateInt last;

    /**
     * Create a decision path
     * @param environment    backtracking environment
     */
    public DecisionPath(IEnvironment environment) {
        this.decisions = new ArrayList<>();
        this.decisions.add(RootDecision.ROOT);
        this.last = environment.makeInt(1);
    }

    public void buildNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pushDecision(Decision decision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void synchronize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void synchronize(boolean free) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Decision getLastDecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Decision getDecision(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void transferInto(Collection<Decision> aList, boolean includeRootDecision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String lastDecisionToString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
