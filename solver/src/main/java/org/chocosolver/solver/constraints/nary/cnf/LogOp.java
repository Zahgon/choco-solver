/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.cnf;

import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.util.tools.ArrayUtils;

/**
 * Logical Operator, to ease clause definition.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 23 nov. 2010
 */
public final class LogOp implements ILogical {

    public enum Operator {

        OR, AND;

        public static Operator flip(Operator operator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum Type {

        POSITIVE, NEGATIVE;

        public static Type flip(Type type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected Type type;

    protected Operator operator;

    protected ILogical[] children;

    protected BoolVar[] varsAsArray;

    protected LogOp(Operator operator, Type type, ILogical... children) {
        this.type = type;
        this.operator = operator;
        if (children == null) {
            this.children = new ILogical[0];
        } else {
            this.children = children;
        }
    }

    public static LogOp and(ILogical... op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp ifOnlyIf(ILogical a, ILogical b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp ifThenElse(ILogical a, ILogical b, ILogical c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp implies(ILogical a, ILogical b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp reified(BoolVar b, ILogical tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp or(ILogical... op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp nand(ILogical... op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp nor(ILogical... op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp xor(ILogical a, ILogical b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create the logical complement of <code>l</code>.
     *
     * @param l operand
     * @return a new ILogical
     * @throws CloneNotSupportedException
     */
    private static ILogical negate(ILogical l) throws CloneNotSupportedException {
        if (l.isLit()) {
            return ((BoolVar) l).not();
        } else {
            LogOp n = (LogOp) l;
            LogOp na = n.clone();
            na.type = Type.flip(and().type);
            return na;
        }
    }

    public boolean is(Operator op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setNot(boolean isNot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getNbChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean hasOrChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean hasAndChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addChild(ILogical child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeChild(ILogical child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ILogical[] getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ILogical getAndChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ILogical getChildBut(ILogical child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogOp clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoolVar[] flattenBoolVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cleanFlattenBoolVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void buildVarsArray() {
        final BoolVar[][] childrenVars = new BoolVar[children.length][];
        for (int i = 0; i < children.length; i++) {
            if (children[i].isLit()) {
                childrenVars[i] = new BoolVar[] { (BoolVar) children[i] };
            } else {
                childrenVars[i] = ((LogOp) children[i]).flattenBoolVar();
            }
        }
        varsAsArray = ArrayUtils.flatten(childrenVars);
    }
}
