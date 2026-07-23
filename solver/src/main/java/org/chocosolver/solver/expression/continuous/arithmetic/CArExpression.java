/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.expression.continuous.arithmetic;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.expression.continuous.relational.BiCReExpression;
import org.chocosolver.solver.expression.continuous.relational.CReExpression;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.util.objects.RealInterval;
import java.util.List;
import java.util.TreeSet;

/**
 * arithmetic expression over reals
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 28/04/2016.
 */
public interface CArExpression extends RealInterval {

    /**
     * Return the associated model
     *
     * @return a Model object
     */
    Model getModel();

    /**
     * Computes the narrowest bounds with respect to sub terms.
     */
    void tighten();

    /**
     * Projects computed bounds to the sub expressions.
     * @param cause reference to the instance of
     * {@link org.chocosolver.solver.expression.continuous.relational.PropEquation} involving this
     */
    void project(ICause cause) throws ContradictionException;

    /**
     * Collects real variables involved in this expression and add them into 'set'.
     * @param set an ordered set of involved real variables
     */
    void collectVariables(TreeSet<RealVar> set);

    /**
     * Collects sub-expressions composing this expression and add them to 'list'.
     * @param list list of sub-expressions of this.
     */
    void subExps(List<CArExpression> list);

    /**
     * Considering 'var' and this expression,
     * fills 'wx' with sub-expressions involving 'var' and
     * fills 'wox' with sub-expressions not involving 'var'.
     * @param var a real variable
     * @param wx list of sub-expressions involving 'var'
     * @param wox list of sub-expressions not involving 'var'
     * @return 'true' if this expression involves 'var'.
     */
    boolean isolate(RealVar var, List<CArExpression> wx, List<CArExpression> wox);

    /**
     * Initializes this expression when this serves as input of
     * {@link org.chocosolver.solver.expression.continuous.relational.PropEquation}.
     */
    void init();

    /**
     * List of available operator for arithmetic expression
     */
    enum Operator {

        /**
         * negation operator
         */
        NEG,
        /**
         * absolute operator
         */
        ABS,
        /**
         * addition operator
         */
        ADD,
        /**
         * subtraction operator
         */
        SUB,
        /**
         * multiplication operator
         */
        MUL,
        /**
         * division operator
         */
        DIV,
        /**
         * square operator
         */
        SQR,
        /**
         * cubic operator
         */
        CUB,
        /**
         * power operator
         */
        POW,
        /**
         * min operator
         */
        MIN,
        /**
         * max operator
         */
        MAX,
        /**
         * atan2 operator
         */
        ATAN2,
        /**
         * exponential operator
         */
        EXP,
        /**
         * neperian operator
         */
        LN,
        /**
         * square root operator
         */
        SQRT,
        /**
         * cubic root operator
         */
        CBRT,
        /**
         * cosine operator
         */
        COS,
        /**
         * sine operator
         */
        SIN,
        /**
         * tangent operator
         */
        TAN,
        /**
         * inverse cosine operator
         */
        ACOS,
        /**
         * inverse sine operator
         */
        ASIN,
        /**
         * inverse tangent operator
         */
        ATAN,
        /**
         * hyperbolic cosine operator
         */
        COSH,
        /**
         * hyperbolic sine operator
         */
        SINH,
        /**
         * hyperbolic tangent operator
         */
        TANH,
        /**
         * inverse hyperbolic cosine operator
         */
        ACOSH,
        /**
         * inverse hyperbolic sine operator
         */
        ASINH,
        /**
         * inverse hyperbolic tangent operator
         */
        ATANH
    }

    /**
     * @param precision precision of the variable to return
     * @return the arithmetic expression as an {@link RealVar}.
     * If necessary, it creates intermediary variable and posts intermediary constraints
     */
    RealVar realVar(double precision);

    default CArExpression neg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression abs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression add(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression add(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression sub(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression sub(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression mul(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression mul(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression div(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression div(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression pow(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression pow(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression min(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression min(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression max(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression max(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression atan2(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression atan2(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression exp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression ln() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression sqr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression sqrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression cub() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression cbrt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression cos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression sin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression tan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression acos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression asin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression atan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression cosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression sinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression tanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression acosh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression asinh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CArExpression atanh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression lt(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression lt(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression le(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression le(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression gt(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression gt(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression ge(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression ge(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression eq(double y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default CReExpression eq(CArExpression y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
