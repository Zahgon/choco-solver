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

import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.search.limits.ICounter;
import org.chocosolver.solver.search.loop.lns.neighbors.INeighbor;
import org.chocosolver.solver.search.strategy.decision.RootDecision;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils;
import java.util.Collections;
import java.util.List;

/**
 * This {@link Move}'s implementation defines a Large Neighborhood Search.
 * Created by cprudhom on 03/09/15.
 * Project: choco.
 * @author Charles Prud'homme
 * @since 03/09/2015
 */
public class MoveLNS implements Move {

    /**
     * the strategy required to complete the generated fragment
     */
    protected Move move;

    /**
     * IntNeighbor to used
     */
    protected INeighbor neighbor;

    /**
     * Number of solutions found so far
     */
    protected long solutions;

    /**
     * Indicates if a solution has been loaded
     */
    protected boolean solutionLoaded;

    /**
     * Indicate a restart has been triggered
     */
    private boolean freshRestart;

    /**
     * Restart counter
     */
    protected ICounter counter;

    /**
     * For restart strategy
     */
    private long frequency;

    protected PropLNS prop;

    private boolean canApplyNeighborhood;

    /**
     * Create a move which defines a Large Neighborhood Search.
     * @param move how the subtree is explored
     * @param neighbor how the fragment are computed
     * @param restartCounter when a restart should occur
     */
    public MoveLNS(Move move, INeighbor neighbor, ICounter restartCounter) {
        this.move = move;
        this.neighbor = neighbor;
        this.counter = restartCounter;
        this.frequency = counter.getLimitValue();
        this.solutions = 0;
        this.freshRestart = false;
        this.solutionLoaded = false;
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

    public void loadFromSolution(Solution solution, Solver solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTopDecisionPosition(int position) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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

    /**
     * Extend the neighbor when conditions are met and do the restart
     *
     * @param solver SearchLoop
     */
    private void doRestart(Solver solver) {
        if (!freshRestart) {
            neighbor.restrictLess();
        }
        freshRestart = true;
        counter.overrideLimit(counter.currentValue() + frequency);
        solver.restart();
    }

    @Override
    public List<Move> getChildMoves() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setChildMoves(List<Move> someMoves) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class PropLNS extends Propagator<IntVar> {

        PropLNS(IntVar var) {
            super(var);
            this.vars = new IntVar[0];
        }

        @Override
        public int getPropagationConditions(int vIdx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void propagate(int evtmask) throws ContradictionException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ESat isEntailed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
