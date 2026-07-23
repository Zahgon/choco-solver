/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects;

import gnu.trove.map.hash.TIntDoubleHashMap;

/**
 * <p>
 * Project: choco-solver.
 * @author Charles Prud'homme
 * @since 30/10/2018.
 */
public class MapVal implements IVal {

    private final TIntDoubleHashMap Av;

    private final TIntDoubleHashMap mAv;

    // offset
    private final int os;

    public MapVal(int os) {
        this.os = os;
        this.Av = new TIntDoubleHashMap(32, 0.5f, 0, 0);
        this.mAv = new TIntDoubleHashMap(32, 0.5f, 0, 0);
    }

    @Override
    public double activity(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setactivity(int value, double activity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void update(int nb_probes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void transfer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
