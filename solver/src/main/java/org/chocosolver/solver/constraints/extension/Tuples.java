/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.extension;

import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * A unique interface to declare tuples for table constraints.
 * Handles both feasible tuples and forbidden tuples.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 22/04/2014
 */
public class Tuples {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private final boolean feasible;

    protected final List<int[]> tuples;

    private int arity;

    private int[] ranges;

    private boolean allowStar;

    private int star;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Create a list of tuples which represents all allowed tuples if feasible=true
     * or a set of forbidden tuples if feasible=false.
     * Lately, one can allow the presence of universal values, calling {@link #setUniversalValue(int)},
     * meaning that some variables can take any values from their domain.
     *
     * @param values list of tuples
     * @param feasible indicates whether the tuples are allowed or forbidden
     */
    public Tuples(int[][] values, boolean feasible) {
        this.feasible = feasible;
        tuples = new ArrayList<>();
        for (int[] t : values) {
            add(t);
        }
    }

    /**
     * Create a list of tuples which represents all allowed tuples if feasible=true
     * or a set of forbidden tuples if feasible=false
     *
     * @param feasible indicates whether the tuples are allowed or forbidden
     */
    public Tuples(boolean feasible) {
        this.feasible = feasible;
        tuples = new ArrayList<>();
    }

    /**
     * Create a list of tuples which represents all allowed tuples, i.e. other tuples are forbidden
     */
    public Tuples() {
        this(true);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public void setUniversalValue(int star) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean allowUniversalValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getStarValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ESat check(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(int... tuple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(int[]... tuples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFeasible() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int min(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int max(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nbTuples() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] get(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[][] toMatrix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void sort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class TupleComparator implements Comparator<int[]> {

        @Override
        public int compare(int[] o1, int[] o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
