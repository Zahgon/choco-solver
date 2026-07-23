/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
/**
 * Created by IntelliJ IDEA.
 * User: Jean-Guillaume Fages
 * Date: 14/01/13
 * Time: 16:36
 */
package org.chocosolver.solver.constraints.set;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.events.SetEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;

/**
 * Sums elements given by a set variable
 *
 * @author Jean-Guillaume Fages
 */
public class PropSumOfElements extends Propagator<Variable> {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private IntVar sum;

    private SetVar set;

    private int offSet;

    private int[] weights;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Sums elements given by a set variable:
     *
     * if(weights !=null){
     *     SUM(weights[i-offset] | i in setVar) = sum
     *     (also ensures indexes is a subset of [offset, offset+weights.length-1])
     * }else{
     *     SUM(i | i in setVar) = sum
     * }
     *
     * @param setVar a set variable
     * @param weights array of int (can be null to sum the indexes)
     * @param offset offset to access array cells (0 in Java, 1 in MiniZinc)
     * @param sum integer variable representing the sum over the set
     */
    public PropSumOfElements(SetVar setVar, int[] weights, int offset, IntVar sum) {
        super(new Variable[] { setVar, sum }, PropagatorPriority.BINARY, false);
        this.sum = (IntVar) vars[1];
        this.set = (SetVar) vars[0];
        this.weights = weights;
        this.offSet = offset;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public int getPropagationConditions(int vIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean outOfScope(int j) {
        return weights != null && (j < offSet || j >= offSet + weights.length);
    }

    private int get(int j) {
        return (weights == null) ? j : weights[j - offSet];
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
