/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver;

import gnu.trove.map.hash.TIntIntHashMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.propagation.PropagationEngine;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;

/**
 * Class which stores the value of each variable in a solution <br/>
 *
 * @author Jean-Guillaume Fages
 * @author Charles Prud'homme
 * @since 05/06/2013
 */
public class Solution implements ICause {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    /**
     * No entry value for maps
     */
    private static final int NO_ENTRY = Integer.MAX_VALUE;

    // SOLUTION
    /**
     * Set to <tt>true</tt> when this object is empty
     */
    private boolean empty;

    /**
     * Maps of value for integer variable (id - value)
     */
    private TIntIntHashMap intmap;

    /**
     * Maps of value for real variable (id - value)
     */
    private TIntObjectHashMap<double[]> realmap;

    /**
     * Maps of value for set variable (id - values)
     */
    private TIntObjectHashMap<int[]> setmap;

    // INPUT
    /**
     * Model to store
     */
    private Model model;

    /**
     * Variables to store;
     */
    private Variable[] varsToStore;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Create an empty solution object able to store the value of each variable in
     * <code>varsToStore</code> when calling <code>record()</code>
     *
     * Stores all variables by default, when <code>varsToStore</code> is empty
     *
     * @param model model of the solution
     * @param varsToStore variables to store in this object
     */
    public Solution(Model model, Variable... varsToStore) {
        this.varsToStore = varsToStore;
        empty = true;
        this.model = model;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public Solution record() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Solution copySolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIntVal(IntVar v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIntVal(IntVar var, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getSetVal(SetVar s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSetVal(SetVar var, int[] val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] getRealBounds(RealVar r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRealBounds(RealVar var, double[] val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void restore() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean exists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IntVar> retrieveIntVars(boolean includeBoolVar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BoolVar> retrieveBoolVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SetVar> retrieveSetVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RealVar> retrieveRealVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
