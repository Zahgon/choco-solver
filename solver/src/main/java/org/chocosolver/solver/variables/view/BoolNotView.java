/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.view;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.delta.NoDelta;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.impl.scheduler.BoolEvtScheduler;
import org.chocosolver.util.ESat;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSet;

/**
 * A view for boolean variable, that enforce not(b). <br/>
 *
 * @author Charles Prud'homme
 * @since 31/07/12
 */
public final class BoolNotView extends IntView<BoolVar> implements BoolVar {

    /**
     * Create a not view based on <i>var<i/>
     * @param var a boolean variable
     */
    public BoolNotView(BoolVar var) {
        super("not(" + var.getName() + ")", var);
    }

    @Override
    public ESat getBooleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean setToTrue(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean setToFalse(ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeValue(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeValues(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAllValuesBut(IntIterableSet values, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeInterval(int from, int to, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean instantiateTo(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateLowerBound(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateUpperBound(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean updateBounds(int lb, int ub, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiatedTo(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getUB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValue(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nextValueOut(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValue(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previousValueOut(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IIntDeltaMonitor monitorDelta(ICause propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar not() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void _setNot(BoolVar not) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNot(boolean isNot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void justifyEvent(IntEventType mask, int one, int two, int three) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
