/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.xcsp;

import gnu.trove.map.hash.TObjectIntHashMap;
import org.chocosolver.parser.ParserException;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.constraints.nary.automata.FA.FiniteAutomaton;
import org.chocosolver.solver.expression.discrete.arithmetic.ArExpression;
import org.chocosolver.solver.expression.discrete.arithmetic.NaArExpression;
import org.chocosolver.solver.expression.discrete.logical.BiLoExpression;
import org.chocosolver.solver.expression.discrete.logical.LoExpression;
import org.chocosolver.solver.expression.discrete.logical.NaLoExpression;
import org.chocosolver.solver.expression.discrete.relational.NaReExpression;
import org.chocosolver.solver.expression.discrete.relational.ReExpression;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Task;
import org.chocosolver.util.objects.graphs.MultivaluedDecisionDiagram;
import org.chocosolver.util.objects.queues.CircularQueue;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils;
import org.chocosolver.util.tools.ArrayUtils;
import org.chocosolver.util.tools.VariableUtils;
import org.xcsp.common.Condition;
import org.xcsp.common.Types;
import org.xcsp.common.predicates.XNode;
import org.xcsp.common.predicates.XNodeParent;
import org.xcsp.parser.callbacks.XCallbacks2;
import org.xcsp.parser.entries.XConstraints;
import org.xcsp.parser.entries.XVariables;
import java.io.File;
import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import static org.xcsp.common.Constants.STAR_INT;

/**
 * <p>
 * Project: choco-parsers.
 *
 * @author Charles Prud'homme
 * @since 01/06/2016.
 */
public class XCSPParser implements XCallbacks2 {

    private static final String S_INST_IN = "v <instantiation>\n";

    private static final String S_INST_OUT = "v </instantiation>\n";

    private static final String S_LIST_IN = "v \t<list>";

    private static final String S_LIST_OUT = "</list>\n";

    private static final String S_VALU_IN = "v \t<values>";

    private static final String S_VALU_OUT = "</values>\n";

    /**
     * Mapping between XCSP vars and Choco vars
     */
    protected HashMap<XVariables.XVarInteger, IntVar> mvars;

    private ArrayList<IntVar> ovars;

    /**
     * The model to feed
     */
    Model model;

    Implem implem;

    public void model(Model model, String instance) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////// VARIABLES //////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void buildVarInteger(XVariables.XVarInteger x, int minValue, int maxValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildVarInteger(XVariables.XVarInteger x, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrIntension(String id, XVariables.XVarInteger[] scope, XNodeParent<XVariables.XVarInteger> tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ArExpression[] extractAr(XNode<XVariables.XVarInteger>[] sons) {
        return Arrays.stream(sons).map(this::buildAr).toArray(ArExpression[]::new);
    }

    private ReExpression[] extractRe(XNode<XVariables.XVarInteger>[] sons) {
        return Arrays.stream(sons).map(this::buildRe).toArray(ReExpression[]::new);
    }

    private ReExpression buildRe(XNode<XVariables.XVarInteger> tree) {
        Types.TypeExpr type = tree.type;
        if (type == Types.TypeExpr.VAR) {
            return (BoolVar) var(tree.var(0));
        } else if (type == Types.TypeExpr.LONG) {
            return (BoolVar) model.intVar(tree.val(0));
        }
        XNode<XVariables.XVarInteger>[] sons = ((XNodeParent<XVariables.XVarInteger>) tree).sons;
        switch(type) {
            // relationnal
            case LT:
                return buildAr(sons[0]).lt(buildAr(sons[1]));
            case LE:
                return buildAr(sons[0]).le(buildAr(sons[1]));
            case GE:
                return buildAr(sons[0]).ge(buildAr(sons[1]));
            case GT:
                return buildAr(sons[0]).gt(buildAr(sons[1]));
            case NE:
                return buildAr(sons[0]).ne(buildAr(sons[1]));
            /*case IN:
                return buildAr(sons[0]).in(buildAr(sons[1]));*/
            case EQ:
                if (sons.length == 2) {
                    return buildAr(sons[0]).eq(buildAr(sons[1]));
                } else {
                    return new NaReExpression(ReExpression.Operator.EQ, extractAr(sons));
                }
            // logical
            case AND:
                return new NaLoExpression(LoExpression.Operator.AND, extractRe(sons));
            case OR:
                return new NaLoExpression(LoExpression.Operator.OR, extractRe(sons));
            case XOR:
                return new NaLoExpression(LoExpression.Operator.XOR, extractRe(sons));
            case IFF:
                return new NaLoExpression(LoExpression.Operator.IFF, extractRe(sons));
            case IMP:
                return buildRe(sons[0]).imp(buildRe(sons[1]));
            case NOT:
                return buildRe(sons[0]).not();
            default:
                throw new UnsupportedOperationException("Unknown type : " + type);
        }
    }

    private ArExpression buildAr(XNode<XVariables.XVarInteger> node) {
        Types.TypeExpr type = node.type;
        if (type == Types.TypeExpr.VAR) {
            return var(node.var(0));
        } else if (type == Types.TypeExpr.LONG) {
            return model.intVar(node.val(0));
        } else if (type == Types.TypeExpr.SET) {
            return model.intVar(node.arrayOfVals());
        }
        XNode<XVariables.XVarInteger>[] sons = ((XNodeParent<XVariables.XVarInteger>) node).sons;
        if (type.isLogicalOperator() && type.arityMax > 1 || type.equals(Types.TypeExpr.NOT)) {
            ReExpression[] res = extractRe(sons);
            switch(type) {
                // logical
                case AND:
                    return new NaLoExpression(LoExpression.Operator.AND, res);
                case OR:
                    return new NaLoExpression(LoExpression.Operator.OR, res);
                case XOR:
                    return new BiLoExpression(LoExpression.Operator.XOR, res[0], res[1]);
                case IFF:
                    return new NaLoExpression(LoExpression.Operator.IFF, res);
                case IMP:
                    return new NaLoExpression(LoExpression.Operator.OR, res);
                case NOT:
                    return res[0].not();
                default:
                    throw new UnsupportedOperationException("Unknown type : " + type);
            }
        } else {
            ArExpression[] aes = extractAr(sons);
            switch(type) {
                // arithmetic
                //            return this == ADD || this == SUB || this == MUL || this == DIV || this == MOD || this == POW || this == DIST;
                case ADD:
                    return new NaArExpression(ArExpression.Operator.ADD, aes);
                case SUB:
                    return aes[0].sub(aes[1]);
                case MUL:
                    return new NaArExpression(ArExpression.Operator.MUL, aes);
                case MIN:
                    return new NaArExpression(ArExpression.Operator.MIN, aes);
                case MAX:
                    return new NaArExpression(ArExpression.Operator.MAX, aes);
                case DIV:
                    return aes[0].div(aes[1]);
                case MOD:
                    return aes[0].mod(aes[1]);
                case POW:
                    return aes[0].pow(aes[1]);
                case DIST:
                    return aes[0].dist(aes[1]);
                case NEG:
                    return aes[0].neg();
                case ABS:
                    return aes[0].abs();
                case SQR:
                    return aes[0].sqr();
                // relationnal
                case LT:
                    return aes[0].lt(aes[1]);
                case LE:
                    return aes[0].le(aes[1]);
                case GE:
                    return aes[0].ge(aes[1]);
                case GT:
                    return aes[0].gt(aes[1]);
                case NE:
                    return aes[0].ne(aes[1]);
                case EQ:
                    if (aes.length == 2) {
                        return aes[0].eq(aes[1]);
                    } else {
                        return new NaReExpression(ReExpression.Operator.EQ, aes);
                    }
                // logical
                case IF:
                    return ((ReExpression) aes[0]).ift(aes[1], aes[2]);
                default:
                    throw new UnsupportedOperationException("Unknown type : " + type);
            }
        }
    }

    private IntVar var(XVariables.XVarInteger var) {
        return mvars.get(var);
    }

    private IntVar[] vars(XVariables.XVarInteger[] vars) {
        return Arrays.stream(vars).map(this::var).toArray(IntVar[]::new);
    }

    private IntVar[][] vars(XVariables.XVarInteger[][] vars) {
        return Arrays.stream(vars).map(this::vars).toArray(IntVar[][]::new);
    }

    private BoolVar bool(XVariables.XVarInteger var) {
        return (BoolVar) mvars.get(var);
    }

    private BoolVar[] bools(XVariables.XVarInteger[] vars) {
        return Arrays.stream(vars).map(this::bool).toArray(BoolVar[]::new);
    }

    private BoolVar[][] bools(XVariables.XVarInteger[][] vars) {
        return Arrays.stream(vars).map(this::bools).toArray(BoolVar[][]::new);
    }

    private IntVar[] vars(XNode<XVariables.XVarInteger>[] trees) {
        return Arrays.stream(trees).map(t -> buildAr(t).intVar()).toArray(IntVar[]::new);
    }

    public String printSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////// EXTENSION CONSTRAINTS ////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void buildCtrExtension(String id, XVariables.XVarInteger[] list, int[][] tuples, boolean positive, Set<Types.TypeFlag> flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrExtension(String id, XVariables.XVarInteger x, int[] values, boolean positive, Set<Types.TypeFlag> flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////// PRIMITIVE CONSTRAINTS ////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private static ReExpression rel(ArExpression a, Types.TypeConditionOperatorRel op, int k) {
        ReExpression e = null;
        switch(op) {
            case LT:
                e = a.lt(k);
                break;
            case LE:
                e = a.le(k);
                break;
            case GE:
                e = a.ge(k);
                break;
            case GT:
                e = a.gt(k);
                break;
            case NE:
                e = a.ne(k);
                break;
            case EQ:
                e = a.eq(k);
                break;
        }
        return e;
    }

    private static ReExpression rel(ArExpression a, Types.TypeConditionOperatorRel op, IntVar k) {
        ReExpression e = null;
        switch(op) {
            case LT:
                e = a.lt(k);
                break;
            case LE:
                e = a.le(k);
                break;
            case GE:
                e = a.ge(k);
                break;
            case GT:
                e = a.gt(k);
                break;
            case NE:
                e = a.ne(k);
                break;
            case EQ:
                e = a.eq(k);
                break;
        }
        return e;
    }

    private static ArExpression ari(ArExpression a, Types.TypeArithmeticOperator opa, ArExpression b) {
        ArExpression e = null;
        switch(opa) {
            case ADD:
                e = a.add(b);
                break;
            case SUB:
                e = a.sub(b);
                break;
            case MUL:
                e = a.mul(b);
                break;
            case DIV:
                e = a.div(b);
                break;
            case MOD:
                e = a.mod(b);
                break;
            case DIST:
                e = a.dist(b);
                break;
        }
        return e;
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeConditionOperatorRel op, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeArithmeticOperator opa, XVariables.XVarInteger y, Types.TypeConditionOperatorRel op, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeArithmeticOperator opa, XVariables.XVarInteger y, Types.TypeConditionOperatorRel op, XVariables.XVarInteger z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeArithmeticOperator aop, int p, Types.TypeConditionOperatorRel op, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeUnaryArithmeticOperator aop, XVariables.XVarInteger y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeArithmeticOperator aop, int p, Types.TypeConditionOperatorRel op, XVariables.XVarInteger y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeConditionOperatorSet op, int[] t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrPrimitive(String id, XVariables.XVarInteger x, Types.TypeConditionOperatorSet op, int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////// GLOBAL CONSTRAINTS //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void buildCtrAtLeast(String id, XVariables.XVarInteger[] list, int value, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrAtMost(String id, XVariables.XVarInteger[] list, int value, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrAllDifferent(String id, XVariables.XVarInteger[] list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrAllDifferentMatrix(String id, XVariables.XVarInteger[][] matrix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrAllDifferentExcept(String id, XVariables.XVarInteger[] list, int[] except) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrAllDifferentList(String id, XVariables.XVarInteger[][] lists) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void buildDistinctVectors(IntVar[] t1, IntVar[] t2) {
        int k = t1.length;
        BoolVar[] diffs = model.boolVarArray(k);
        for (int i = 0; i < k; i++) {
            model.reifyXneY(t1[i], t2[i], diffs[i]);
        }
        model.addClausesBoolOrArrayEqualTrue(diffs);
    }

    @Override
    public void buildCtrAllEqual(String id, XVariables.XVarInteger[] list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNotAllEqual(String id, XVariables.XVarInteger[] list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCardinality(String id, XVariables.XVarInteger[] list, boolean closed, int[] values, XVariables.XVarInteger[] occurs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCardinality(String id, XVariables.XVarInteger[] list, boolean closed, int[] values, int[] occurs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCardinality(String id, XVariables.XVarInteger[] list, boolean closed, int[] values, int[] occursMin, int[] occursMax) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrClause(String id, XVariables.XVarInteger[] pos, XVariables.XVarInteger[] neg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCircuit(String id, XVariables.XVarInteger[] list, int startIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCircuit(String id, XVariables.XVarInteger[] list, int startIndex, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCircuit(String id, XVariables.XVarInteger[] list, int startIndex, XVariables.XVarInteger size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private IntVar condV(Condition condition) {
        IntVar sum;
        if (condition instanceof Condition.ConditionVar)
            sum = var((XVariables.XVarInteger) ((Condition.ConditionVar) condition).x);
        else if (condition instanceof Condition.ConditionVal)
            sum = model.intVar((int) ((Condition.ConditionVal) condition).k);
        else
            throw new ParserException("unknow result for scalar constraint");
        return sum;
    }

    private void notin(IntVar var, Condition condition) {
        if (condition instanceof Condition.ConditionIntvl) {
            model.notMember(var, (int) ((Condition.ConditionIntvl) condition).min, (int) ((Condition.ConditionIntvl) condition).max);
        } else if (condition instanceof Condition.ConditionVal) {
            var.ne((int) ((Condition.ConditionVal) condition).k).post();
        } else {
            throw new ParserException("unknow result for scalar constraint");
        }
    }

    private void buildSum(IntVar[] res, int[] coeffs, Condition condition) {
        if (condition instanceof Condition.ConditionRel) {
            Condition.ConditionRel conditionRel = (Condition.ConditionRel) condition;
            switch(conditionRel.operator) {
                case LT:
                    model.scalar(res, coeffs, "<", condV(condition)).post();
                    break;
                case LE:
                    model.scalar(res, coeffs, "<=", condV(condition)).post();
                    break;
                case GE:
                    model.scalar(res, coeffs, ">=", condV(condition)).post();
                    break;
                case GT:
                    model.scalar(res, coeffs, ">", condV(condition)).post();
                    break;
                case NE:
                    model.scalar(res, coeffs, "!=", condV(condition)).post();
                    break;
                case EQ:
                    model.scalar(res, coeffs, "=", condV(condition)).post();
                    break;
            }
        } else if (condition instanceof Condition.ConditionSet) {
            Condition.ConditionSet conditionSet = (Condition.ConditionSet) condition;
            switch(conditionSet.operator) {
                case IN:
                    {
                        IntVar sum;
                        if (condition instanceof Condition.ConditionIntvl) {
                            sum = model.intVar((int) ((Condition.ConditionIntvl) condition).min, (int) ((Condition.ConditionIntvl) condition).max);
                        } else {
                            sum = condV(condition);
                        }
                        model.scalar(res, coeffs, "=", sum).post();
                    }
                    break;
                case NOTIN:
                    {
                        int[] bounds = VariableUtils.boundsForScalar(res, coeffs);
                        IntVar sum = model.intVar(bounds[0], bounds[1]);
                        notin(sum, condition);
                        model.scalar(res, coeffs, "=", sum).post();
                    }
                    break;
            }
        }
    }

    @Override
    public void buildCtrSum(String id, XVariables.XVarInteger[] list, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrSum(String id, XVariables.XVarInteger[] list, int[] coeffs, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrSum(String id, XVariables.XVarInteger[] list, XVariables.XVarInteger[] _coeffs, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCount(String id, XVariables.XVarInteger[] list, int[] values, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNValues(String id, XVariables.XVarInteger[] list, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNValuesExcept(String id, XVariables.XVarInteger[] list, int[] except, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrRegular(String id, XVariables.XVarInteger[] list, Object[][] transitions, String startState, String[] finalStates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrMDD(String id, XVariables.XVarInteger[] list, Object[][] transitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrExactly(String id, XVariables.XVarInteger[] list, int value, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrExactly(String id, XVariables.XVarInteger[] list, int value, XVariables.XVarInteger k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrMinimum(String id, XVariables.XVarInteger[] list, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, XVariables.XVarInteger[] list, XVariables.XVarInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, XVariables.XVarInteger[] list, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, XVariables.XVarInteger[] list, int startIndex, XVariables.XVarInteger index, Types.TypeRank rank, XVariables.XVarInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, XVariables.XVarInteger[] list, int startIndex, XVariables.XVarInteger index, Types.TypeRank rank, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, int[] list, int startIndex, XVariables.XVarInteger index, Types.TypeRank rank, XVariables.XVarInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, int[][] matrix, int startRowIndex, XVariables.XVarInteger rowIndex, int startColIndex, XVariables.XVarInteger colIndex, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, int[][] matrix, int startRowIndex, XVariables.XVarInteger rowIndex, int startColIndex, XVariables.XVarInteger colIndex, XVariables.XVarInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, XVariables.XVarInteger[][] matrix, int startRowIndex, XVariables.XVarInteger rowIndex, int startColIndex, XVariables.XVarInteger colIndex, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrElement(String id, XVariables.XVarInteger[][] matrix, int startRowIndex, XVariables.XVarInteger rowIndex, int startColIndex, XVariables.XVarInteger colIndex, XVariables.XVarInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrMaximum(String id, XVariables.XVarInteger[] list, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrLexMatrix(String id, XVariables.XVarInteger[][] matrix, Types.TypeOperatorRel operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrOrdered(String id, XVariables.XVarInteger[] list, Types.TypeOperatorRel operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrOrdered(String id, XVariables.XVarInteger[] list, int[] lengths, Types.TypeOperatorRel operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrLex(String id, XVariables.XVarInteger[][] lists, Types.TypeOperatorRel operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void lexCtr(IntVar[][] vectors, Types.TypeOperatorRel operator) {
        switch(operator) {
            case LT:
                model.lexChainLess(vectors).post();
                break;
            case LE:
                model.lexChainLessEq(vectors).post();
                break;
            case GE:
                {
                    ArrayUtils.reverse(vectors);
                    model.lexChainLessEq(vectors).post();
                }
                break;
            case GT:
                {
                    ArrayUtils.reverse(vectors);
                    model.lexChainLess(vectors).post();
                }
                break;
        }
    }

    @Override
    public void buildCtrChannel(String id, XVariables.XVarInteger[] list, int startIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrChannel(String id, XVariables.XVarInteger[] list1, int startIndex1, XVariables.XVarInteger[] list2, int startIndex2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrChannel(String id, XVariables.XVarInteger[] list, int startIndex, XVariables.XVarInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNoOverlap(String id, XVariables.XVarInteger[] origins, int[] lengths, boolean zeroIgnored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNoOverlap(String id, XVariables.XVarInteger[] origins, XVariables.XVarInteger[] lengths, boolean zeroIgnored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNoOverlap(String id, XVariables.XVarInteger[][] origins, int[][] lengths, boolean zeroIgnored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrNoOverlap(String id, XVariables.XVarInteger[][] origins, XVariables.XVarInteger[][] lengths, boolean zeroIgnored) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCumulative(String id, XVariables.XVarInteger[] origins, int[] lengths, int[] heights, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCumulative(String id, XVariables.XVarInteger[] origins, int[] lengths, XVariables.XVarInteger[] heights, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCumulative(String id, XVariables.XVarInteger[] origins, XVariables.XVarInteger[] lengths, int[] heights, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrCumulative(String id, XVariables.XVarInteger[] origins, XVariables.XVarInteger[] lengths, XVariables.XVarInteger[] heights, Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildCtrInstantiation(String id, XVariables.XVarInteger[] list, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////// GROUP ///////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public Implem implem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadGroup(XConstraints.XGroup g) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////// ANNOTATIONS /////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void buildAnnotationDecision(XVariables.XVarInteger[] list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////// OBJECTIVE ///////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private IntVar optSum(IntVar[] vars) {
        int[] bounds = VariableUtils.boundsForAddition(vars);
        IntVar res = model.intVar("SUM", bounds[0], bounds[1], true);
        model.sum(vars, "=", res).post();
        return res;
    }

    private IntVar optScalar(IntVar[] vars, int[] coeffs) {
        int[] bounds = VariableUtils.boundsForScalar(vars, coeffs);
        IntVar res = model.intVar("SCALAR", bounds[0], bounds[1], true);
        model.scalar(vars, coeffs, "=", res).post();
        return res;
    }

    private IntVar optMin(IntVar[] vars) {
        int[] bounds = VariableUtils.boundsForMinimum(vars);
        IntVar res = model.intVar("MIN", bounds[0], bounds[1]);
        model.min(res, vars).post();
        return res;
    }

    private IntVar optMax(IntVar[] vars) {
        int[] bounds = VariableUtils.boundsForMaximum(vars);
        IntVar res = model.intVar("MAX", bounds[0], bounds[1]);
        model.max(res, vars).post();
        return res;
    }

    private IntVar optNValues(IntVar[] vars) {
        IntVar res = model.intVar("NVALUES", 0, vars.length);
        model.nValues(vars, res).post();
        return res;
    }

    private void buildObjective(boolean maximize, Types.TypeObjective type, IntVar[] vars) {
        switch(type) {
            case SUM:
                model.setObjective(maximize, optSum(vars));
                break;
            case MINIMUM:
                model.setObjective(maximize, optMin(vars));
                break;
            case MAXIMUM:
                model.setObjective(maximize, optMax(vars));
                break;
            case NVALUES:
                model.setObjective(maximize, optNValues(vars));
                break;
            case EXPRESSION:
            case PRODUCT:
            case LEX:
                throw new UnsupportedOperationException("Unknown objective");
        }
    }

    private void buildObjective(boolean maximize, Types.TypeObjective type, IntVar[] vars, int[] coeffs) {
        // Only SUM supports coeffs
        switch(type) {
            case SUM:
                model.setObjective(maximize, optScalar(vars, coeffs));
                break;
            case MINIMUM:
            case MAXIMUM:
            case NVALUES:
            case EXPRESSION:
            case PRODUCT:
            case LEX:
                throw new UnsupportedOperationException("Unknown objective");
        }
    }

    @Override
    public void buildObjToMinimize(String id, XVariables.XVarInteger x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMaximize(String id, XVariables.XVarInteger x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMaximize(String id, XNodeParent<XVariables.XVarInteger> tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMinimize(String id, XNodeParent<XVariables.XVarInteger> tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMinimize(String id, Types.TypeObjective type, XVariables.XVarInteger[] list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMaximize(String id, Types.TypeObjective type, XVariables.XVarInteger[] list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMinimize(String id, Types.TypeObjective type, XNode<XVariables.XVarInteger>[] trees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMaximize(String id, Types.TypeObjective type, XNode<XVariables.XVarInteger>[] trees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMinimize(String id, Types.TypeObjective type, XVariables.XVarInteger[] list, int[] coeffs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMaximize(String id, Types.TypeObjective type, XVariables.XVarInteger[] list, int[] coeffs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMinimize(String id, Types.TypeObjective type, XNode<XVariables.XVarInteger>[] trees, int[] coeffs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildObjToMaximize(String id, Types.TypeObjective type, XNode<XVariables.XVarInteger>[] trees, int[] coeffs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
