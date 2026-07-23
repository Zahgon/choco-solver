/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search;

import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.nary.lex.PropLexInt;
import org.chocosolver.solver.objective.ParetoOptimizer;
import org.chocosolver.solver.search.limits.ACounter;
import org.chocosolver.solver.search.measure.IMeasures;
import org.chocosolver.solver.search.strategy.Search;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.ESat;
import org.chocosolver.util.criteria.Criterion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Spliterator;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Interface to define most commonly used resolution procedures.
 * <p>
 * Project: choco-solver.
 *
 * @author Jean-Guillaum Fages
 * @author Charles Prud'homme
 * @author Guillaume Lelouet
 * @author Dimitri Justeau-Allaire (dimitri.justeau@gmail.com)
 * @since 25/04/2016.
 */
public interface IResolutionHelper extends ISelf<Solver> {

    default Solution findSolution(Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<Solution> findAllSolutions(Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stream<Solution> streamSolutions(Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Solution findOptimalSolution(IntVar objective, boolean maximize, Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<Solution> findAllOptimalSolutions(IntVar objective, boolean maximize, Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Stream<Solution> streamOptimalSolutions(IntVar objective, boolean maximize, Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default List<Solution> findParetoFront(IntVar[] objectives, boolean maximize, Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Solution findLexOptimalSolution(IntVar[] objectives, boolean maximize, Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void eachSolutionWithMeasure(BiConsumer<Solution, IMeasures> cons, Criterion... stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
