/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.expression.discrete.arithmetic;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.expression.discrete.relational.ReExpression;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import java.util.HashSet;
import java.util.Map;

/**
 * <p> Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 05/06/2018.
 */
public class IfArExpression implements ArExpression {

    /**
     * The model in which the expression is declared
     */
    Model model;

    /**
     * Lazy creation of the underlying variable
     */
    IntVar me = null;

    /**
     * The expressions this expression relies on
     */
    private ArExpression e1, e2;

    private ReExpression b0;

    public IfArExpression(ReExpression b, ArExpression y1, ArExpression y2) {
        this.model = y1.getModel();
        this.b0 = b;
        this.e1 = y1;
        this.e2 = y2;
    }

    @Override
    public Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar intVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void extractVar(HashSet<IntVar> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int ieval(int[] values, Map<IntVar, Integer> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNoChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ArExpression[] getExpressionChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
