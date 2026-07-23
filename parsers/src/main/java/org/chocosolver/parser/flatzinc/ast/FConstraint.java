/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.flatzinc.ast;

import gnu.trove.list.array.TIntArrayList;
import gnu.trove.set.hash.TIntHashSet;
import org.chocosolver.parser.flatzinc.FznSettings;
import org.chocosolver.parser.flatzinc.ast.expression.EAnnotation;
import org.chocosolver.parser.flatzinc.ast.expression.ESetBounds;
import org.chocosolver.parser.flatzinc.ast.expression.Expression;
import org.chocosolver.parser.flatzinc.ast.propagators.PropBoolSumEq0Reif;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.constraints.nary.automata.FA.FiniteAutomaton;
import org.chocosolver.solver.constraints.nary.cnf.LogOp;
import org.chocosolver.solver.variables.*;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.tools.VariableUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * User : CPRUDHOM
 * Mail : cprudhom(a)emn.fr
 * Date : 12 janv. 2010
 * Since : Choco 2.1.1
 *
 * Constraint builder from flatzinc-like object.
 */
@SuppressWarnings("Duplicates")
public enum FConstraint {

    array_bool_and {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    array_bool_element {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    array_bool_or {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    array_bool_xor {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    array_int_element {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    array_var_bool_element {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    array_var_int_element {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool2int {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_and {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_clause {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_eq {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_eq_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_le {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_le_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_lin_eq {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_lin_le {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_lt {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_lt_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_not {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_or {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bool_xor {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_abs {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_div {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_eq {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_eq_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_le {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_le_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lin_eq {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lin_eq_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lin_le {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lin_le_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lin_ne {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lin_ne_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lt {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_lt_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_max {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_min {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_mod {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_ne {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_ne_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_plus {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_pow {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    int_times {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    alldifferentChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    alldifferentBut0Choco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    fzn_all_equal_int {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    fzn_all_equal_int_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    amongChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    atleastChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    atmostChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bin_packingChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bin_packing_capaChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    bin_packing_loadChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    circuitChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    count_eqchoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    cumulativeChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    diffnChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    distributeChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    exactlyChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    globalCardinalityChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    globalCardinalityLowUpChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    inverseChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    knapsackChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    lex2Choco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    lex_lessChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    maximumChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    memberChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    memberVarChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    memberReifChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    memberVarReifChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    minimumChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    nvalueChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    regularChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    sortChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    subcircuitChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    tableChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    value_precede_chain_intChoco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    count_eq_reif_choco {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_card {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_diff {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_eq {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_eq_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_in {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_in_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_intersect {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_le {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_lt {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_ne {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_ne_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_subset {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_subset_reif {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_symdiff {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ,
    set_union {

        @Override
        public void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    public abstract void build(Model model, Datas datas, String id, List<Expression> exps, List<EAnnotation> annotations);
}
