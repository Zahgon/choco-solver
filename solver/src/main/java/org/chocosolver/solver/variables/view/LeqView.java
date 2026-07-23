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
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;

/**
 * declare an BoolVar based on X and C, such as (X <= C) is reified by this. <br/> Based on "Views
 * and Iterators for Generic Constraint Implementations" <br/> C. Shulte and G. Tack.<br/> Eleventh
 * International Conference on Principles and Practice of Constraint Programming
 *
 * @author Charles Prud'homme
 * @since 04/02/11
 */
public final class LeqView extends IntBoolView {

    /**
     * A boolean view based on <i>var<i/> such that <i>var<i/> &le; <i>cste<i/>
     *
     * @param var  an integer variable
     * @param cste an int
     */
    public LeqView(final IntVar var, final int cste) {
        super(var, "≤", cste);
    }

    @Override
    public ESat getBooleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean instantiateTo(int value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDomainSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInstantiated() {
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
    public void justifyEvent(IntEventType mask, int one, int two, int three) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
