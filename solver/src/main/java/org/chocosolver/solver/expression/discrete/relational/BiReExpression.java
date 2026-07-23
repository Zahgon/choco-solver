/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.expression.discrete.relational;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.expression.discrete.arithmetic.ArExpression;
import org.chocosolver.solver.expression.discrete.arithmetic.BiArExpression;
import org.chocosolver.solver.expression.discrete.arithmetic.NaArExpression;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Map;
import static org.chocosolver.solver.expression.discrete.arithmetic.ArExpression.Operator.*;

/**
 * Binary relational expression
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 28/04/2016.
 */
public class BiReExpression implements ReExpression {

    private static final EnumSet<ArExpression.Operator> ALLOWED = EnumSet.of(ADD, SUB, NOP);

    /**
     * The model in which the expression is declared
     */
    Model model;

    /**
     * Lazy creation of the underlying variable
     */
    BoolVar me = null;

    /**
     * Operator of the arithmetic expression
     */
    ReExpression.Operator op;

    /**
     * The first expression this expression relies on
     */
    private ArExpression e1;

    /**
     * The second expression this expression relies on
     */
    private ArExpression e2;

    /**
     * Builds a binary expression
     *
     * @param op an operator
     * @param e1 an expression
     * @param e2 an expression
     */
    public BiReExpression(ReExpression.Operator op, ArExpression e1, ArExpression e2) {
        this.model = e1.getModel();
        this.op = op;
        this.e1 = e1;
        this.e2 = e2;
    }

    @Override
    public Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar boolVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void extractVar(HashSet<IntVar> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ArExpression.Operator detectOperator(ArExpression e) {
        int nochild = e.getNoChild();
        if (nochild == 1) {
            return NOP;
        }
        ArExpression.Operator o = null;
        ArExpression[] child = e.getExpressionChild();
        boolean madeOfLeaves = true;
        for (int i = 0; madeOfLeaves && i < nochild; i++) {
            madeOfLeaves = child[i].isExpressionLeaf();
        }
        if (madeOfLeaves) {
            if (nochild == 2 && e instanceof BiArExpression) {
                o = ((BiArExpression) e).getOp();
            } else if (e instanceof NaArExpression) {
                o = ((NaArExpression) e).getOp();
            }
            // todo: deal with NaLoExpression
        }
        return o;
    }

    @Override
    public Constraint decompose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void fill(IntVar[] vars, int[] coefs, ArExpression e, ArExpression.Operator o1, int o, int m) {
        ArExpression[] child = e.getExpressionChild();
        if (e.isExpressionLeaf() || child.length == 1) {
            vars[o] = e.intVar();
        } else {
            vars[o] = child[0].intVar();
        }
        coefs[o] = m;
        for (int i = 1; i < child.length; i++) {
            vars[o + i] = child[i].intVar();
            assert ALLOWED.contains(o1);
            coefs[o + i] = (o1 == ADD ? 1 : -1) * m;
        }
    }

    @Override
    public boolean beval(int[] values, Map<IntVar, Integer> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
