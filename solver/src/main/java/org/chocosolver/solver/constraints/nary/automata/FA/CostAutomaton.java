/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.automata.FA;

import org.chocosolver.solver.constraints.nary.automata.FA.utils.Counter;
import org.chocosolver.solver.constraints.nary.automata.FA.utils.CounterState;
import org.chocosolver.solver.constraints.nary.automata.FA.utils.ICounter;
import org.chocosolver.solver.variables.IntVar;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by IntelliJ IDEA.
 * User: julien
 * Date: Nov 23, 2010
 * Time: 11:07:36 AM
 */
public class CostAutomaton extends FiniteAutomaton implements ICostAutomaton {

    protected ArrayList<ICounter> counters;

    public CostAutomaton() {
        super();
        this.counters = new ArrayList<>();
    }

    public CostAutomaton(IAutomaton auto) {
        super((FiniteAutomaton) auto);
        this.counters = new ArrayList<>();
    }

    public CostAutomaton(IAutomaton auto, List<ICounter> counters) {
        this(auto);
        this.counters.addAll(counters);
    }

    public CostAutomaton(IAutomaton auto, ICounter counter) {
        this(auto);
        this.counters.add(counter);
    }

    public double getCost(int layer, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getCostByState(int layer, int value, int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getCostByResource(int layer, int value, int counter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getCostByResourceAndState(int layer, int value, int counter, int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ICounter> getCounters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ICostAutomaton makeSingleResource(IAutomaton pi, int[][][] costs, int inf, int sup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ICostAutomaton makeSingleResource(IAutomaton pi, int[][] costs, int inf, int sup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ICostAutomaton makeMultiResources(IAutomaton pi, int[][][] layer_value_resource, int[] infs, int[] sups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ICostAutomaton makeMultiResources(IAutomaton pi, int[][][][] layer_value_resource_state, int[] infs, int[] sups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ICostAutomaton makeMultiResources(IAutomaton auto, int[][][][] c, IntVar[] z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ICostAutomaton makeMultiResources(IAutomaton auto, int[][][] c, IntVar[] z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int[][] getBounds(IntVar[] cr) {
        int[][] bounds = new int[2][cr.length];
        for (int i = 0; i < cr.length; i++) {
            bounds[0][i] = cr[i].getLB();
            bounds[1][i] = cr[i].getUB();
        }
        return bounds;
    }

    public void addCounter(ICounter c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FiniteAutomaton clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
