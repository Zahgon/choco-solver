/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.memory.trailing.trail.chunck;

import org.chocosolver.memory.structure.IOperation;

/**
 * @author Fabien Hermenier
 * @author Charles Prud'homme
 * @since 31/05/2016
 */
public class OperationWorld implements World {

    /**
     * Stack of backtrackable search variables.
     */
    private IOperation[] variableStack;

    private int now;

    private double loadfactor;

    public OperationWorld(int defaultSize, double loadfactor) {
        now = 0;
        this.loadfactor = loadfactor;
        variableStack = new IOperation[defaultSize];
    }

    public void savePreviousState(IOperation v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void revert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void resizeUpdateCapacity() {
        final int newCapacity = (int) (variableStack.length * loadfactor);
        final IOperation[] tmp1 = new IOperation[newCapacity];
        System.arraycopy(variableStack, 0, tmp1, 0, variableStack.length);
        variableStack = tmp1;
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int allocated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int used() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
