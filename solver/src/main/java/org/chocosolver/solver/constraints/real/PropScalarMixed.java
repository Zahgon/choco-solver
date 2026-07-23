/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.real;

import org.chocosolver.solver.constraints.Operator;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.events.RealEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.tools.VariableUtils;
import java.util.Arrays;
import java.util.OptionalDouble;

/**
 * A propagator for SUM(x_i*c_i) = b <br/> Based on "Bounds Consistency Techniques for Long Linear
 * Constraint" </br> W. Harvey and J. Schimpf <p>
 *
 * @author Charles Prud'homme
 * @since 18/03/11
 */
public class PropScalarMixed extends Propagator<Variable> {

    /**
     * Number of variables
     */
    protected final int l;

    /**
     * Bound to respect
     */
    protected final double b;

    /**
     * Variability of each variable (ie domain amplitude)
     */
    protected final double[] I;

    /**
     * Stores the maximal variability
     */
    protected double maxI;

    /**
     * SUm of lower bounds
     */
    protected double sumLB;

    /**
     * Sum of upper bounds
     */
    protected double sumUB;

    /**
     * The operator among EQ, LE, GE and NE
     */
    protected final Operator o;

    /**
     * The coefficients
     */
    private final double[] c;

    /**
     * Smallest precision
     */
    private final double sprc;

    /**
     * Create a scalar product: SCALAR(x_i*c_i) o b
     *
     * @param variables list of variables
     * @param coeffs    list of coefficients
     * @param o         operator
     * @param b         bound to respect.
     */
    public PropScalarMixed(Variable[] variables, double[] coeffs, Operator o, double b) {
        super(variables, PropagatorPriority.LINEAR, false);
        this.c = coeffs;
        l = variables.length;
        OptionalDouble d = Arrays.stream(vars).filter(VariableUtils::isReal).mapToDouble(r -> r.asRealVar().getPrecision()).min();
        if (d.isPresent()) {
            sprc = d.getAsDouble();
        } else {
            sprc = variables[0].getModel().getPrecision();
        }
        this.o = o;
        this.b = b;
        I = new double[l];
        maxI = 0;
    }

    @Override
    public int getPropagationConditions(int vIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filter() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void prepare() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnEq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnLeq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void filterOnGeq() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    protected ESat check(double sumLB, double sumUB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int divFloor(double a, double b) {
        // <!> we assume b > 0
        if (a >= 0) {
            return (int) (a / b);
        } else {
            return (int) ((a - b + 1) / b);
        }
    }

    private int divCeil(double a, double b) {
        // <!> we assume b > 0
        if (a >= 0) {
            return (int) ((a + b - 1) / b);
        } else {
            return (int) (a / b);
        }
    }
}
