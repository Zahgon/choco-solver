/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints;

import gnu.trove.list.array.TIntArrayList;
import gnu.trove.set.TIntSet;
import gnu.trove.set.hash.TIntHashSet;
import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.binary.*;
import org.chocosolver.solver.constraints.binary.element.ElementFactory;
import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.constraints.extension.TuplesFactory;
import org.chocosolver.solver.constraints.extension.binary.*;
import org.chocosolver.solver.constraints.extension.nary.*;
import org.chocosolver.solver.constraints.nary.PropDiffN;
import org.chocosolver.solver.constraints.nary.PropIntValuePrecedeChain;
import org.chocosolver.solver.constraints.nary.PropKLoops;
import org.chocosolver.solver.constraints.nary.PropKnapsack;
import org.chocosolver.solver.constraints.nary.alldifferent.AllDifferent;
import org.chocosolver.solver.constraints.nary.alldifferent.conditions.Condition;
import org.chocosolver.solver.constraints.nary.alldifferent.conditions.PropCondAllDiffInst;
import org.chocosolver.solver.constraints.nary.alldifferent.conditions.PropCondAllDiff_AC;
import org.chocosolver.solver.constraints.nary.among.PropAmongGAC;
import org.chocosolver.solver.constraints.nary.automata.CostRegular;
import org.chocosolver.solver.constraints.nary.automata.FA.IAutomaton;
import org.chocosolver.solver.constraints.nary.automata.FA.ICostAutomaton;
import org.chocosolver.solver.constraints.nary.automata.PropMultiCostRegular;
import org.chocosolver.solver.constraints.nary.automata.PropRegular;
import org.chocosolver.solver.constraints.nary.binPacking.PropBinPacking;
import org.chocosolver.solver.constraints.nary.channeling.PropClauseChanneling;
import org.chocosolver.solver.constraints.nary.channeling.PropEnumDomainChanneling;
import org.chocosolver.solver.constraints.nary.channeling.PropInverseChannelAC;
import org.chocosolver.solver.constraints.nary.channeling.PropInverseChannelBC;
import org.chocosolver.solver.constraints.nary.circuit.*;
import org.chocosolver.solver.constraints.nary.count.PropCountVar;
import org.chocosolver.solver.constraints.nary.count.PropCount_AC;
import org.chocosolver.solver.constraints.nary.cumulative.CumulFilter;
import org.chocosolver.solver.constraints.nary.cumulative.Cumulative;
import org.chocosolver.solver.constraints.nary.element.PropElementV_fast;
import org.chocosolver.solver.constraints.nary.globalcardinality.GlobalCardinality;
import org.chocosolver.solver.constraints.nary.lex.PropLex;
import org.chocosolver.solver.constraints.nary.lex.PropLexChain;
import org.chocosolver.solver.constraints.nary.min_max.PropBoolMax;
import org.chocosolver.solver.constraints.nary.min_max.PropBoolMin;
import org.chocosolver.solver.constraints.nary.min_max.PropMax;
import org.chocosolver.solver.constraints.nary.min_max.PropMin;
import org.chocosolver.solver.constraints.nary.nvalue.*;
import org.chocosolver.solver.constraints.nary.nvalue.amnv.graph.Gci;
import org.chocosolver.solver.constraints.nary.nvalue.amnv.mis.MDRk;
import org.chocosolver.solver.constraints.nary.nvalue.amnv.rules.R;
import org.chocosolver.solver.constraints.nary.nvalue.amnv.rules.R1;
import org.chocosolver.solver.constraints.nary.nvalue.amnv.rules.R3;
import org.chocosolver.solver.constraints.nary.sort.PropKeysorting;
import org.chocosolver.solver.constraints.nary.sum.IntLinCombFactory;
import org.chocosolver.solver.constraints.nary.tree.PropAntiArborescences;
import org.chocosolver.solver.constraints.ternary.*;
import org.chocosolver.solver.constraints.unary.Member;
import org.chocosolver.solver.constraints.unary.NotMember;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Task;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.iterators.DisposableRangeIterator;
import org.chocosolver.util.objects.graphs.MultivaluedDecisionDiagram;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.tools.ArrayUtils;
import org.chocosolver.util.tools.VariableUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Interface to make constraints over BoolVar and IntVar
 *
 * A kind of factory relying on interface default implementation to allow (multiple) inheritance
 *
 * @author Jean-Guillaume FAGES
 * @author Charles Prud'homme
 * @since 4.0.0
 */
public interface IIntConstraintFactory extends ISelf<Model> {

    //##################################################################################################################
    // UNARIES #########################################################################################################
    //##################################################################################################################
    default Constraint arithm(IntVar var, String op, int cste) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint member(IntVar var, int[] table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint member(IntVar var, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint mod(IntVar X, int mod, int res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint not(Constraint cstr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notMember(IntVar var, int[] table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint member(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notMember(IntVar var, int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notMember(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //##################################################################################################################
    //BINARIES #########################################################################################################
    //##################################################################################################################
    default Constraint absolute(IntVar var1, IntVar var2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint arithm(IntVar var1, String op, IntVar var2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("Duplicates")
    default Constraint arithm(IntVar var1, String op1, IntVar var2, String op2, int cste) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint distance(IntVar var1, IntVar var2, String op, int cste) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint element(IntVar value, int[] table, IntVar index, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint element(IntVar value, int[] table, IntVar index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint mod(IntVar X, int mod, IntVar Y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint square(IntVar var1, IntVar var2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint table(IntVar var1, IntVar var2, Tuples tuples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint table(IntVar var1, IntVar var2, Tuples tuples, String algo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint times(IntVar X, int Y, IntVar Z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint times(IntVar X, IntVar Y, int Z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //##################################################################################################################
    //TERNARIES ########################################################################################################
    //##################################################################################################################
    @SuppressWarnings("Duplicates")
    default Constraint arithm(IntVar var1, String op1, IntVar var2, String op2, IntVar var3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint distance(IntVar var1, IntVar var2, String op, IntVar var3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint div(IntVar dividend, IntVar divisor, IntVar result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint max(IntVar max, IntVar var1, IntVar var2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint min(IntVar min, IntVar var1, IntVar var2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint mod(IntVar X, IntVar Y, IntVar Z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("SuspiciousNameCombination")
    default Constraint times(IntVar X, IntVar Y, IntVar Z) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //##################################################################################################################
    //GLOBALS ##########################################################################################################
    //##################################################################################################################
    default Constraint allDifferent(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allDifferent(IntVar[] vars, String CONSISTENCY) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allDifferentUnderCondition(IntVar[] vars, Condition condition, boolean singleCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allDifferentExcept0(IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint allEqual(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint notAllEqual(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint among(IntVar nbVar, IntVar[] vars, int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint and(BoolVar... bools) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint and(Constraint... cstrs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint atLeastNValues(IntVar[] vars, IntVar nValues, boolean AC) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint atMostNValues(IntVar[] vars, IntVar nValues, boolean STRONG) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint binPacking(IntVar[] itemBin, int[] itemSize, IntVar[] binLoad, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint boolsIntChanneling(BoolVar[] bVars, IntVar var, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint bitsIntChanneling(BoolVar[] bits, IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint clausesIntChanneling(IntVar var, BoolVar[] eVars, BoolVar[] lVars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint circuit(IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint circuit(IntVar[] vars, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint circuit(IntVar[] vars, int offset, CircuitConf conf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint costRegular(IntVar[] vars, IntVar cost, ICostAutomaton costAutomaton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint count(int value, IntVar[] vars, IntVar limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint count(IntVar value, IntVar[] vars, IntVar limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint cumulative(Task[] tasks, IntVar[] heights, IntVar capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint cumulative(Task[] tasks, IntVar[] heights, IntVar capacity, boolean incremental) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint cumulative(Task[] tasks, IntVar[] heights, IntVar capacity, boolean incremental, Cumulative.Filter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint cumulative(Task[] tasks, IntVar[] heights, IntVar capacity, boolean incremental, CumulFilter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void cumulative(IntVar[] starts, int[] durations, int[] heights, int capacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint diffN(IntVar[] X, IntVar[] Y, IntVar[] width, IntVar[] height, boolean addCumulativeReasoning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint element(IntVar value, IntVar[] table, IntVar index, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint globalCardinality(IntVar[] vars, int[] values, IntVar[] occurrences, boolean closed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint inverseChanneling(IntVar[] vars1, IntVar[] vars2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint inverseChanneling(IntVar[] vars1, IntVar[] vars2, int offset1, int offset2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint intValuePrecedeChain(IntVar[] X, int S, int T) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint intValuePrecedeChain(IntVar[] X, int[] V) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint knapsack(IntVar[] occurrences, IntVar weightSum, IntVar energySum, int[] weight, int[] energy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint keySort(IntVar[][] vars, IntVar[] PERMvars, IntVar[][] SORTEDvars, int K) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint lexChainLess(IntVar[]... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint lexChainLessEq(IntVar[]... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint lexLess(IntVar[] vars1, IntVar[] vars2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint lexLessEq(IntVar[] vars1, IntVar[] vars2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint max(IntVar max, IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint max(BoolVar max, BoolVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint mddc(IntVar[] vars, MultivaluedDecisionDiagram MDD) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint min(IntVar min, IntVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint min(BoolVar min, BoolVar[] vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint multiCostRegular(IntVar[] vars, IntVar[] costVars, ICostAutomaton costAutomaton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint multiCostRegular(IntVar[] vars, IntVar[] costVars, ICostAutomaton costAutomaton, double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint nValues(IntVar[] vars, IntVar nValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint or(BoolVar... bools) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint or(Constraint... cstrs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint path(IntVar[] vars, IntVar start, IntVar end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint path(IntVar[] vars, IntVar start, IntVar end, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint regular(IntVar[] vars, IAutomaton automaton) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint scalar(IntVar[] vars, int[] coeffs, String operator, int scalar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint scalar(IntVar[] vars, int[] coeffs, String operator, int scalar, int minCardForDecomp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint scalar(IntVar[] vars, int[] coeffs, String operator, IntVar scalar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint scalar(IntVar[] vars, int[] coeffs, String operator, IntVar scalar, int minCardForDecomp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sort(IntVar[] vars, IntVar[] sortedVars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint subCircuit(IntVar[] vars, int offset, IntVar subCircuitLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint subPath(IntVar[] vars, IntVar start, IntVar end, int offset, IntVar SIZE) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(IntVar[] vars, String operator, int sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(IntVar[] vars, String operator, int sum, int minCardForDecomp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(IntVar[] vars, String operator, IntVar sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(IntVar[] vars, String operator, IntVar sum, int minCardForDecomp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(BoolVar[] vars, String operator, int sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(BoolVar[] vars, String operator, IntVar sum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint sum(BoolVar[] vars, String operator, IntVar sum, int minCardForDecomp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint table(IntVar[] vars, Tuples tuples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint table(IntVar[] vars, Tuples tuples, String algo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint tree(IntVar[] succs, IntVar nbTrees) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Constraint tree(IntVar[] succs, IntVar nbTrees, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int[] getDomainUnion(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
