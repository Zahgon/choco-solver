/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.iterators;

import org.chocosolver.solver.variables.IntVar;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 05/10/11
 */
public class DisposableValueBoundIterator extends DisposableValueIterator {

    private int value;

    private int bound;

    private IntVar var;

    public DisposableValueBoundIterator(IntVar var) {
        this.var = var;
    }

    @Override
    public void bottomUpInit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void topDownInit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasPrevious() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int previous() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
