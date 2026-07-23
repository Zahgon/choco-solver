/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.selectors.variables;

import org.chocosolver.solver.variables.Variable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 17/03/2014
 */
public class VariableSelectorWithTies<V extends Variable> implements VariableSelector<V> {

    private final VariableEvaluator<V>[] heuristics;

    private ArrayList<V> oldv = new ArrayList<>();

    private ArrayList<V> newv = new ArrayList<>();

    private Predicate<V> predicate = (v -> !v.isInstantiated());

    @SafeVarargs
    public VariableSelectorWithTies(VariableEvaluator<V>... heuristics) {
        this.heuristics = heuristics;
    }

    public void addPredicate(Predicate<V> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V getVariable(V[] variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
