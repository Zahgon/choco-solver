/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.strategy;

import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import gnu.trove.map.hash.TIntIntHashMap;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.search.loop.monitors.IMonitorContradiction;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.decision.RootDecision;
import org.chocosolver.solver.variables.Variable;
import java.util.*;

/**
 * Conflict Ordering Search
 * Composite heuristic which hacks a mainStrategy by forcing the
 * use of variables involved in recent conflicts
 * See "Conflict Ordering Search for Scheduling Problems", Steven Gay et al., CP2015.
 *
 * @author Charles Prud'homme
 * @since 15/06/2016
 */
public class ConflictOrderingSearch<V extends Variable> extends AbstractStrategy<V> implements IMonitorContradiction {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    /**
     * The target solver
     */
    protected Model model;

    /**
     * The main strategy declared in the solver
     */
    private AbstractStrategy<V> mainStrategy;

    /**
     * Store the variables in conflict
     */
    List<V> vars;

    /**
     * Get the position of a variable (thanks to its ID) in {@code #vars}
     */
    private TIntIntHashMap var2pos;

    /**
     * Get the position of the variable just before the variable 'i' wrt the stamp
     */
    TIntList prev;

    /**
     * Get the position of the variable just after the variable 'i' wrt the stamp
     */
    TIntList next;

    /**
     * position, in {@code #vars}, of the last variable in conflict
     */
    int pcft;

    protected Set<V> scope;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates a conflict-ordering search
     *
     * @param model        the solver to attach this to
     * @param mainStrategy the main strategy declared
     */
    public ConflictOrderingSearch(Model model, AbstractStrategy<V> mainStrategy) {
        super(mainStrategy.vars);
        this.model = model;
        this.mainStrategy = mainStrategy;
        // internal datastructures
        vars = new ArrayList<>();
        var2pos = new TIntIntHashMap(16, .5f, -1, -1);
        prev = new TIntArrayList();
        next = new TIntArrayList();
        pcft = -1;
        this.scope = new HashSet<>(Arrays.asList(mainStrategy.vars));
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Decision<V> getDecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // Monitor
    //***********************************************************************************
    @Override
    public void onContradiction(ContradictionException cex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void stampIt(V cftVar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    //***********************************************************************************
    V firstNotInst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean check() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
