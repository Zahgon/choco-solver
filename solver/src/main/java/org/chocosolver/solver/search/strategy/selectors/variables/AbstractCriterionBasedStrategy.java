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

import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperatorFactory;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.selectors.values.IntValueSelector;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.IntMap;

/**
 * <p>
 * Project: choco.
 *
 * @author Charles Prud'homme
 * @since 26/02/2020.
 */
public abstract class AbstractCriterionBasedStrategy extends AbstractStrategy<IntVar> {

    /**
     * Randomness to break ties
     */
    private java.util.Random random;

    /**
     * Pointer to the last uninstantiated variable
     */
    private IStateInt last;

    /**
     * The way value is selected for a given variable
     */
    private IntValueSelector valueSelector;

    /**
     * Temporary. Stores index of variables with the same (best) score
     */
    private TIntArrayList bests = new TIntArrayList();

    /**
     * Kind of duplicate of pid2ari to limit calls of backtrackable objects
     */
    IntMap pid2arity;

    public AbstractCriterionBasedStrategy(IntVar[] vars, long seed, IntValueSelector valueSelector) {
        super(vars);
        this.random = new java.util.Random(seed);
        this.valueSelector = valueSelector;
        this.last = vars[0].getModel().getEnvironment().makeInt(vars.length - 1);
        pid2arity = new IntMap(vars[0].getModel().getCstrs().length * 3 / 2 + 1, -1);
    }

    @Override
    public Decision<IntVar> getDecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Decision<IntVar> computeDecision(IntVar variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract double weight(IntVar v);

    protected final int futVars(Propagator prop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int computeFutvars(Propagator prop, int pid) {
        int futVars = 0;
        for (int i = 0; i < prop.getNbVars(); i++) {
            if (!prop.getVar(i).isInstantiated()) {
                if (++futVars > 1) {
                    break;
                }
            }
        }
        pid2arity.put(pid, futVars);
        return futVars;
    }
}
