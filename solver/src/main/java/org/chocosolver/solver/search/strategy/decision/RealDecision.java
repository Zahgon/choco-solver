/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.decision;

import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.util.PoolManager;

/**
 * A decision based on a {@link RealVar} that splits the domain in two ranges.
 * The lower range is evaluated first, then the upper range.
 *
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 2 juil. 2010
 */
public class RealDecision extends Decision<RealVar> {

    private static final long serialVersionUID = -4723411613242027280L;

    /**
     * The decision value
     */
    private double value;

    /**
     * The step value
     */
    private double epsilon;

    /**
     * Select left range first
     */
    private boolean leftFirst;

    /**
     * Decision pool manager, to recycle decisions
     */
    transient private final PoolManager<RealDecision> poolManager;

    /**
     * Create an decision based on an {@link RealVar}
     * @param poolManager decision pool manager, to recycle decisions
     */
    public RealDecision(PoolManager<RealDecision> poolManager) {
        super(2);
        this.poolManager = poolManager;
    }

    @Override
    public Double getDecisionValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void apply() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(RealVar v, double value, double epsilon, boolean leftFirst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void free() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
