/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.ternary;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.ESat;

/**
 * A constraint to state |X - Y| operator Z
 * where operator can be =, <=, <, >=, > and X, Y, and Z are variables
 * Warning: only achieves BoundConsistency for the moment !
 *
 * @author Hadrien Cambazard, Charles Prud'homme, Arnaud Malapert
 * @since 06/04/12
 */
public abstract class AbstractPropDistanceXYZ extends Propagator<IntVar> {

    public final static int X = 0;

    public final static int Y = 1;

    public final static int Z = 2;

    /**
     * Enforces |X - Y| op Z
     *
     * @param vars variable
     */
    public AbstractPropDistanceXYZ(final IntVar[] vars) {
        super(vars, PropagatorPriority.TERNARY, true);
    }

    @Override
    public int getPropagationConditions(int vIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void propagate() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int idxVarInProp, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract boolean filterFromYZToX() throws ContradictionException;

    protected abstract boolean filterFromXZToY() throws ContradictionException;

    protected abstract boolean filterFromXYtoZ() throws ContradictionException;

    public boolean filterFromXYtoLBZ(final int delta) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean filterFromXYtoUBZ(final int delta) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean filterLowerFromIZToJ(final int i, final int j, final int delta) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean filterGreaterFromIZToJ(final int i, final int j, final int delta) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract boolean isEntailed(final int distance, final int value);

    protected abstract String getOperator();

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
