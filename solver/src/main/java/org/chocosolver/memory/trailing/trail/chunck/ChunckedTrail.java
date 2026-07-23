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

import org.chocosolver.memory.IStorage;

/**
 * An abstract segmented trail.
 * @author Fabien Hermenier
 * @author Charles Prud'homme
 * @since 29/05/2016
 */
public abstract class ChunckedTrail<W extends World> implements IStorage {

    /**
     * The worlds.
     */
    protected W[] worlds;

    /**
     * The current world.
     */
    protected W current;

    @Override
    public void worldPop(int worldIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void worldCommit(int worldIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int allocated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
