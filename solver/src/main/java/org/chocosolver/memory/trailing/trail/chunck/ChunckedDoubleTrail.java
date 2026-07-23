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

import org.chocosolver.memory.trailing.StoredDouble;
import org.chocosolver.memory.trailing.trail.IStoredDoubleTrail;

/**
 * A trail for integers.
 *
 * @author Fabien Hermenier
 * @author Charles Prud'homme
 * @since 29/05/2016
 */
public class ChunckedDoubleTrail extends ChunckedTrail<DoubleWorld> implements IStoredDoubleTrail {

    private final int ws;

    /**
     * Load factor
     */
    private final double loadfactor;

    /**
     * Constructs a trail with predefined size and loadfactor
     * @param ws the initial world size
     * @param nbWorlds the initial number of worlds
     * @param loadfactor how to resize world
     */
    public ChunckedDoubleTrail(int ws, int nbWorlds, double loadfactor) {
        worlds = new DoubleWorld[nbWorlds];
        this.ws = ws;
        this.loadfactor = loadfactor;
        worlds[0] = current = new DoubleWorld(ws, loadfactor);
    }

    @Override
    public void worldPush(int worldIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void resizeWorlds() {
        int newCapacity = (int) (worlds.length * loadfactor);
        DoubleWorld[] tmp = new DoubleWorld[newCapacity];
        System.arraycopy(worlds, 0, tmp, 0, worlds.length);
        worlds = tmp;
    }

    @Override
    public void savePreviousState(StoredDouble v, double oldValue, int oldStamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildFakeHistory(StoredDouble v, double initValue, int olderStamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
