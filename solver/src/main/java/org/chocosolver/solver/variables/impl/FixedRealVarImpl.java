/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.impl;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.expression.continuous.arithmetic.CArExpression;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.delta.IDelta;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.impl.scheduler.RealEvtScheduler;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.objects.RealInterval;
import java.util.List;
import java.util.TreeSet;

/**
 * <p>
 * Project: choco-solver.
 * @author Charles Prud'homme
 * @since 13/05/2016.
 */
public class FixedRealVarImpl extends AbstractVariable implements RealVar {

    /**
     * The lower bound of this interval
     */
    double lb;

    /**
     * The upper bound of this interval
     */
    double ub;

    /**
     * Create a fixed interval variable.
     *
     * @param name  name of the variable
     * @param value a double value
     * @param model model which declares this variable
     */
    public FixedRealVarImpl(String name, double value, Model model) {
        this(name, value, value, model);
    }

    /**
     * Create a fixed interval variable.
     *
     * @param name  name of the variable
     * @param lb a double value
     * @param ub a double value
     * @param model model which declares this variable
     */
    public FixedRealVarImpl(String name, double lb, double ub, Model model) {
        super(name, model);
        this.lb = lb;
        this.ub = ub;
    }

    @Override
    public double getLB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getUB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void intersect(double l, double u, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateLowerBound(double value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateUpperBound(double value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateBounds(double lowerbound, double upperbound, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void silentlyAssign(RealInterval bounds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void silentlyAssign(double lb, double ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IDelta getDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyMonitors(IEventType event) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tighten() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void project(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void collectVariables(TreeSet<RealVar> set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void subExps(List<CArExpression> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isolate(RealVar var, List<CArExpression> wx, List<CArExpression> wox) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
