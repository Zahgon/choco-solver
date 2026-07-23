/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.propagation.PropagationEngine;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;
import java.util.Arrays;
import static org.chocosolver.solver.search.strategy.Search.inputOrderLBSearch;

/**
 * A list of service, just for fun
 * Created by cprudhom on 09/10/15.
 * Project: choco.
 */
class RecursiveSearchLoop {

    RecursiveSearchLoop() {
    }

    public static int dfs(Model model, AbstractStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int lds(Model model, AbstractStrategy strategy, int dis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int dds(Model model, AbstractStrategy strategy, int dis, int dep) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int ilds(Model model, AbstractStrategy strategy, int dis, int dep) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
