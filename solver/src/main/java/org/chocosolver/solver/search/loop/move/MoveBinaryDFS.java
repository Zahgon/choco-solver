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

import org.chocosolver.solver.Solver;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.Variable;
import java.util.Collections;
import java.util.List;

/**
 * A move dedicated to run a Depth First Search with binary decisions.
 * <p>
 * Created by cprudhom on 02/09/15.
 * Project: choco.
 * @author Charles Prud'homme
 * @since 3.3.1
 */
public class MoveBinaryDFS implements Move {

    /**
     * Search strategy to extend the search tree
     */
    protected AbstractStrategy strategy;

    /**
     * Index, in the decision path, of the decision taken just before selecting this move.
     */
    protected int topDecisionPosition;

    /**
     * Create this move without any search strategy
     */
    public MoveBinaryDFS() {
        this(null);
    }

    /**
     * Create this move with a search strategy
     * @param strategy a search strategy
     */
    public MoveBinaryDFS(AbstractStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean extend(Solver solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean repair(Solver solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTopDecisionPosition(int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <V extends Variable> AbstractStrategy<V> getStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <V extends Variable> void setStrategy(AbstractStrategy<V> aStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean rewind(Solver solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prevDecision(Solver solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Move> getChildMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setChildMoves(List<Move> someMoves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
