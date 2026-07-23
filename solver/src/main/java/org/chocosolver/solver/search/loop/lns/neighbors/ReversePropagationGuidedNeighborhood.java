/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.lns.neighbors;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.chocosolver.solver.Cause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.tools.MathUtils;

/**
 * A Propagation Guided LNS
 * <p/>
 * Based on "Propagation Guided Large Neighborhood Search", Perron et al. CP2004.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 08/04/13
 */
public class ReversePropagationGuidedNeighborhood extends IntNeighbor {

    /**
     * Number of variables
     */
    protected final int n;

    /**
     * Domain size of each variable in {@link #variables}
     */
    protected int[] domSiz;

    /**
     * Store the modified variables
     */
    protected int[] all;

    /**
     * For randomness
     */
    protected Random rd;

    /**
     * Intial size of the fragment
     */
    final double desiredSize;

    /**
     * Goal size of the fragment
     */
    double size;

    /**
     * Number of variables modified through propagation to consider while computing the neighbor
     */
    int listSize;

    /**
     * Logarithmic cardinality of domains
     */
    double logSum = 0.;

    /**
     * Restriction parameter
     */
    private double epsilon = 1.;

    /**
     * Store the variable elligible for propagation
     */
    List<Integer> candidates;

    /**
     * Indicate which variables are selected in a fragment
     */
    protected BitSet fragment;

    /**
     * Reference to the model
     */
    protected Model mModel;

    /**
     * Create a reverse adaptive neighbor for LNS based on PGLNS, which selects variables to not be part of a fragment
     * @param vars variables to consider
     * @param desiredSize desired size of the fragment
     * @param listSize number of modified variable to store while propagating
     * @param seed for randomness
     */
    public ReversePropagationGuidedNeighborhood(IntVar[] vars, int desiredSize, int listSize, long seed) {
        super(vars);
        this.mModel = vars[0].getModel();
        this.n = vars.length;
        this.rd = new Random(seed);
        this.desiredSize = desiredSize;
        this.listSize = listSize;
        this.all = new int[n];
        this.domSiz = new int[n];
        this.candidates = new ArrayList<>();
        this.fragment = new BitSet(n);
    }

    @Override
    public void fixSomeVariables() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void update() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int selectVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
