/*
 * This file is part of examples, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.examples.integer;

import org.chocosolver.examples.AbstractProblem;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.search.loop.monitors.IMonitorSolution;
import org.chocosolver.solver.search.strategy.Search;
import org.chocosolver.solver.search.strategy.selectors.values.IntDomainMiddle;
import org.chocosolver.solver.search.strategy.selectors.variables.FirstFail;
import org.chocosolver.solver.search.strategy.selectors.variables.Smallest;
import org.chocosolver.solver.search.strategy.selectors.variables.VariableSelectorWithTies;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;
import org.chocosolver.util.tools.ArrayUtils;
import org.kohsuke.args4j.Option;
import java.util.Arrays;
import static org.chocosolver.util.tools.ArrayUtils.append;

/**
 * CSPLib prob034:<br/>
 * "In the Warehouse Location problem (WLP), a company considers opening warehouses
 * at some candidate locations in order to supply its existing stores. Each possible warehouse
 * has the same maintenance C, and a K designating the maximum number of stores
 * that it can supply. Each store must be supplied by exactly one open warehouse.
 * The supply C to a store depends on the warehouse. The objective is to determine which
 * warehouses to open, and which of these warehouses should supply the various stores, such
 * that the sum of the maintenance and supply costs is minimized."
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 04/08/11
 */
public class WarehouseLocation extends AbstractProblem {

    @Option(name = "-d", aliases = "--data", usage = "Warehouse location instance.", required = false)
    Data data = Data.small;

    int W, S, C;

    int[] K;

    int[][] P;

    IntVar[] supplier;

    BoolVar[] open;

    IntVar[] cost;

    IntVar tot_cost;

    public void setUp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configureSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void solve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void prettyOut() {
        System.out.println("Warehouse location problem");
        if (model.getSolver().isFeasible() == ESat.TRUE) {
            prettyPrint();
        }
    }

    private void prettyPrint() {
        StringBuilder st = new StringBuilder();
        st.append("Solution #").append(model.getSolver().getSolutionCount()).append("\n");
        for (int i = 0; i < W; i++) {
            if (open[i].getValue() > 0) {
                st.append(String.format("\tWarehouse %d supplies customers : ", (i + 1)));
                for (int j = 0; j < S; j++) {
                    if (supplier[j].getValue() == (i + 1)) {
                        st.append(String.format("%d ", (j + 1)));
                    }
                }
                st.append("\n");
            }
        }
        st.append("\tTotal C: ").append(tot_cost.getValue());
        System.out.println(st.toString());
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////// DATA ////////////////////////////////////////////////////////////////////
    enum Data {

        small(new int[] { //W = 5, S = 10, C = 30
        5, //W = 5, S = 10, C = 30
        10, //W = 5, S = 10, C = 30
        30, // K
        1, // K
        4, // K
        2, // K
        1, // K
        3, // P
        20, 24, 11, 25, 30, 28, 27, 82, 83, 74, 74, 97, 71, 96, 70, 2, 55, 73, 69, 61, 46, 96, 59, 83, 4, 42, 22, 29, 67, 59, 1, 5, 73, 59, 56, 10, 73, 13, 43, 96, 93, 35, 63, 85, 46, 47, 65, 55, 71, 95 }), med(new int[] { 7, 14, 30, 1, 4, 2, 1, 3, 3, 1, // P
        20, 24, 11, 25, 30, 15, 23, 28, 27, 82, 83, 74, 24, 11, 74, 97, 71, 96, 70, 82, 27, 2, 55, 73, 69, 61, 10, 96, 46, 96, 59, 83, 4, 36, 58, 42, 22, 29, 67, 59, 64, 23, 1, 5, 73, 59, 56, 48, 13, 10, 73, 13, 43, 96, 1, 82, 93, 35, 63, 85, 46, 99, 17, 47, 65, 55, 71, 95, 25, 35, 67, 59, 42, 22, 2, 46, 96, 56, 1, 5, 73, 5, 42, 22, 43, 96, 10, 73, 1, 1, 5, 85, 46, 93, 35, 6, 10, 73 }), large(new int[] { 10, 20, 30, // K
        1, // K
        4, // K
        2, // K
        1, // K
        3, // K
        1, // K
        4, // K
        2, // K
        1, // K
        3, // P
        20, 24, 11, 25, 30, 20, 24, 11, 25, 30, 28, 27, 82, 83, 74, 28, 27, 82, 83, 74, 74, 97, 71, 96, 70, 74, 97, 71, 96, 70, 2, 55, 73, 69, 61, 2, 55, 73, 69, 61, 46, 96, 59, 83, 4, 46, 96, 59, 83, 4, 42, 22, 29, 67, 59, 42, 22, 29, 67, 59, 1, 5, 73, 59, 56, 1, 5, 73, 59, 56, 10, 73, 13, 43, 96, 10, 73, 13, 43, 96, 93, 35, 63, 85, 46, 93, 35, 63, 85, 46, 47, 65, 55, 71, 95, 47, 65, 55, 71, 95, 20, 24, 11, 25, 30, 20, 24, 11, 25, 30, 28, 27, 82, 83, 74, 28, 27, 82, 83, 74, 74, 97, 71, 96, 70, 74, 97, 71, 96, 70, 2, 55, 73, 69, 61, 2, 55, 73, 69, 61, 46, 96, 59, 83, 4, 46, 96, 59, 83, 4, 42, 22, 29, 67, 59, 42, 22, 29, 67, 59, 1, 5, 73, 59, 56, 1, 5, 73, 59, 56, 10, 73, 13, 43, 96, 10, 73, 13, 43, 96, 93, 35, 63, 85, 46, 93, 35, 63, 85, 46, 47, 65, 55, 71, 95, 47, 65, 55, 71, 95 });

        final int[] data;

        Data(int[] data) {
            this.data = data;
        }

        public int get(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
