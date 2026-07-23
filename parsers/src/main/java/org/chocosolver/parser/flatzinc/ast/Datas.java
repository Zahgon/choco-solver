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

import gnu.trove.map.hash.THashMap;
import org.chocosolver.parser.Exit;
import org.chocosolver.parser.flatzinc.ast.declaration.DArray;
import org.chocosolver.parser.flatzinc.ast.declaration.Declaration;
import org.chocosolver.parser.flatzinc.ast.expression.EArray;
import org.chocosolver.parser.flatzinc.ast.expression.ESetBounds;
import org.chocosolver.parser.flatzinc.ast.expression.ESetList;
import org.chocosolver.parser.flatzinc.ast.expression.Expression;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import static org.chocosolver.parser.RegParser.PRINT_LOG;

/**
 * An object to maintain a link between the model and the solver, during the parsing phase.
 *
 * @author Charles Prud'homme
 * @since 17/05/13
 */
public class Datas {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private final THashMap<String, Object> map;

    private final List<String> output_names;

    private final List<Declaration.DType> output_types;

    private final List<Variable> output_vars;

    private final List<String> output_arrays_names;

    private final List<Declaration.DType> output_arrays_types;

    private final List<Variable[]> output_arrays_vars;

    private boolean printAll;

    private boolean printStat;

    private int nbSolution;

    private StringBuilder stringBuilder = new StringBuilder();

    private Model model;

    private Solution solution;

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    public Datas() {
        this.map = new THashMap<>();
        output_vars = new ArrayList<>();
        output_names = new ArrayList<>();
        output_types = new ArrayList<>();
        output_arrays_names = new ArrayList<>();
        output_arrays_vars = new ArrayList<>();
        output_arrays_types = new ArrayList<>();
    }

    public Datas(Model model, boolean printAll, boolean printStat) {
        this();
        this.printAll = printAll;
        this.printStat = printStat;
        this.model = model;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    public void register(String name, Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object get(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void declareOutput(String name, Variable variable, Declaration type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void declareOutput(String name, Variable[] variables, List<Expression> indices, Declaration type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String value(Variable var, Declaration.DType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int[] build(StringBuilder st, Expression exp) {
        switch(exp.getTypeOf()) {
            case INT:
                int idx = exp.intValue();
                st.append(idx);
                return new int[] { idx };
            case SET_B:
                ESetBounds esb = (ESetBounds) exp;
                st.append(esb.toString());
                return esb.enumVal();
            case SET_L:
                ESetList esl = (ESetList) exp;
                st.append(esl.toString());
                return esl.enumVal();
            default:
                return new int[0];
        }
    }

    private void printSolution() {
        for (int i = 0; i < output_names.size(); i++) {
            if (PRINT_LOG)
                System.out.printf("%s = %s;\n", output_names.get(i), value(output_vars.get(i), output_types.get(i)));
        }
        for (int i = 0; i < output_arrays_names.size(); i++) {
            String name = output_arrays_names.get(i);
            Variable[] ivars = output_arrays_vars.get(i);
            if (ivars.length > 0) {
                Declaration.DType type = output_arrays_types.get(i);
                stringBuilder.append(value(ivars[0], type));
                for (int j = 1; j < ivars.length; j++) {
                    stringBuilder.append(", ").append(value(ivars[j], type));
                }
                if (PRINT_LOG)
                    System.out.printf(name, stringBuilder.toString());
                stringBuilder.setLength(0);
            } else {
                if (PRINT_LOG)
                    System.out.print(name);
            }
        }
        if (printStat) {
            // TODO used to use the toOneShortLineString that has been removed
            if (PRINT_LOG)
                System.out.printf("%% %s \n", model.getSolver().getMeasures().toOneLineString());
        }
        if (PRINT_LOG)
            System.out.print("----------\n");
    }

    public void onSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Variable[] allOutPutVars() {
        ArrayList<Variable> vars = new ArrayList<>(output_vars);
        for (Variable[] vs : output_arrays_vars) {
            Collections.addAll(vars, vs);
        }
        return vars.toArray(new Variable[0]);
    }

    public void doFinalOutPut(boolean complete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
