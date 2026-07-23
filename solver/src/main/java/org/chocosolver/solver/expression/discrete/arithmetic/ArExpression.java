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
import org.chocosolver.solver.expression.discrete.relational.BiReExpression;
import org.chocosolver.solver.expression.discrete.relational.NaReExpression;
import org.chocosolver.solver.expression.discrete.relational.ReExpression;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.tools.MathUtils;
import java.util.HashSet;
import java.util.Map;

/**
 * arithmetic expression
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 28/04/2016.
 */
public interface ArExpression {

    /**
     * List of available operator for arithmetic expression
     */
    enum Operator {

        /**
         * negation operator
         */
        NEG {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * absolute operator
         */
        ABS {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * addition operator
         */
        ADD {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * subtraction operator
         */
        SUB {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * multiplication operator
         */
        MUL {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * division operator
         */
        DIV {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * modulo operator
         */
        MOD {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * square operator
         */
        SQR {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * power operator
         */
        POW {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * min operator
         */
        MIN {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * max operator
         */
        MAX {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        NOP {

            @Override
            int eval(int i1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int eval(int i1, int i2) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            int identity() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        abstract int eval(int i1);

        abstract int eval(int i1, int i2);

        abstract int identity();
    }

    /**
     * A default empty array
     */
    ArExpression[] NO_CHILD = new ArExpression[0];

    /**
     * Return the associated model
     *
     * @return a Model object
     */
    Model getModel();

    /**
     * @return the arithmetic expression as an {@link IntVar}.
     * If necessary, it creates intermediary variable and posts intermediary constraints
     */
    IntVar intVar();

    default boolean isExpressionLeaf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void extractVar(HashSet<IntVar> variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("SuspiciousMethodCalls")
    default int ieval(int[] values, Map<IntVar, Integer> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int getNoChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression[] getExpressionChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression neg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression add(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression add(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression add(ArExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression sub(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression sub(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression mul(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression mul(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression mul(ArExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression div(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression div(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression mod(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression mod(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression sqr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression pow(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression pow(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression min(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression min(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression min(ArExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression max(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression max(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression max(ArExpression... y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression dist(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ArExpression dist(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression lt(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression lt(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression le(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression le(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression gt(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression gt(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression ge(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression ge(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression ne(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression ne(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression eq(int y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression eq(ArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ReExpression eq(ArExpression... ys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
