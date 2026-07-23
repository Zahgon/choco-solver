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

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 05/10/11
 */
public abstract class Disposable {

    private boolean reusable = true;

    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dispose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isNotReusable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
