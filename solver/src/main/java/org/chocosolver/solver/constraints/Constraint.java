/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.reification.Opposite;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.util.ESat;
import java.util.*;

/**
 * A Constraint is basically a set of <code>Propagator</code>.
 * It can either be posted or reified
 *
 * @author Jean-Guillaume Fages
 * @author Xavier Lorca
 * @author Charles Prud'homme
 * @version major revision 13/01/2014
 * @see org.chocosolver.solver.variables.Variable
 * @see Propagator
 * @see org.chocosolver.solver.propagation.PropagationEngine
 * @since 0.01
 */
public class Constraint {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    /**
     * Status of this constraint wrt the model
     */
    public enum Status {

        /**
         * Indicate that this constraint is posted in the model
         */
        POSTED,
        /**
         * Indicate that this constraint is reified in the model
         */
        REIFIED,
        /**
         * Indicate that this constraint is not posted or reified yet
         */
        FREE
    }

    /**
     *  Propagators of the constraint (they will filter domains and eventually check solutions)
     */
    final protected Propagator[] propagators;

    /**
     * BoolVar that reifies this constraint, unique.
     */
    protected BoolVar boolReif;

    /**
     * Opposite constraint of this constraint, unique.
     */
    private Constraint opposite;

    /**
     * Status of this constraint in the model
     */
    private Status mStatus;

    /**
     * Index of this constraint in the model data structure
     */
    private int cidx;

    /**
     * Name of this constraint
     */
    private String name;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Make a new constraint defined as a set of given propagators
     *
     * @param name        name of the constraint
     * @param propagators set of propagators defining the constraint
     */
    public Constraint(String name, Propagator... propagators) {
        if (propagators == null || propagators.length == 0) {
            throw new UnsupportedOperationException("cannot create a constraint without propagators ");
        }
        this.name = name;
        this.propagators = propagators;
        this.mStatus = Status.FREE;
        this.cidx = -1;
        for (Propagator propagator : propagators) {
            propagator.defineIn(this);
        }
        Model model = propagators[0].getModel();
        if (model.getSettings().checkDeclaredConstraints()) {
            @SuppressWarnings("unchecked")
            Set<Constraint> instances = (Set<Constraint>) model.getHook("cinstances");
            if (instances == null) {
                instances = new HashSet<>();
                model.addHook("cinstances", instances);
            }
            instances.add(this);
        }
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public Propagator[] getPropagators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Propagator getPropagator(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ESat isSatisfied() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isReified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reifyWith(BoolVar bool) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final BoolVar reify() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void post() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void ignore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void declareAs(Status aStatus, int idx) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void checkNewStatus(Status aStatus) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Status getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCidxInModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Constraint getOpposite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setOpposite(Constraint opp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Constraint makeOpposite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String newName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropagatorPriority computeMaxPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Constraint merge(String name, Constraint... toMerge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
