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
import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.constraints.extension.TuplesFactory;
import org.chocosolver.solver.expression.discrete.arithmetic.ArExpression;
import org.chocosolver.solver.expression.discrete.arithmetic.IfArExpression;
import org.chocosolver.solver.expression.discrete.logical.BiLoExpression;
import org.chocosolver.solver.expression.discrete.logical.LoExpression;
import org.chocosolver.solver.expression.discrete.logical.NaLoExpression;
import org.chocosolver.solver.expression.discrete.logical.UnLoExpression;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * relational expression
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 28/04/2016.
 */
public interface ReExpression extends ArExpression {

    /**
     * List of available operator for relational expression
     */
    enum Operator {

        /**
         * less than
         */
        LT {

            @Override
            boolean eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * less than or equal to
         */
        LE {

            @Override
            boolean eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * greater than
         */
        GE {

            @Override
            boolean eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * greater than or equal to
         */
        GT {

            @Override
            boolean eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * not equal to
         */
        NE {

            @Override
            boolean eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * equal to
         */
        EQ {

            @Override
            boolean eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        abstract boolean eval(int i1, int i2);
    }

    /**
     * Return the associated model
     *
     * @return a Model object
     */
    Model getModel();

    /**
     * @return the relational expression as an {@link BoolVar}.
     * If necessary, it creates intermediary variable and posts intermediary constraints
     */
    BoolVar boolVar();

    @Override
    default IntVar intVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract the variables from this expression
     * @param variables set of variables
     */
    void extractVar(HashSet<IntVar> variables);

    default void post() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint decompose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint extension() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("SuspiciousMethodCalls")
    default boolean beval(int[] values, Map<IntVar, Integer> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default int ieval(int[] values, Map<IntVar, Integer> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression and(ReExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression or(ReExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression xor(ReExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression imp(ReExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression iff(ReExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression not() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression ift(ArExpression y1, ArExpression y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression ift(ArExpression y1, int y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression ift(int y1, ArExpression y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression ift(int y1, int y2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
