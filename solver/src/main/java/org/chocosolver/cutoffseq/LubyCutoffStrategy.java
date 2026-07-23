/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.cutoffseq;

/**
 * A Luby cutoff strategy.
 *
 * Based on:
 * <br/>
 * "Optimal Speedup of Las Vegas Algorithms",
 * M. Luby, A. Sinclair, D. Zuckerman,
 * IPL: Information Processing Letters, 1993, 47, 173-180.
 * <br/>
 *
 * Example, with <i>s</i>=1:
 * 1, 1, 2, 1, 1, 2, 4, 1, 1, 2, 1, 1, 2, 4, 8, 1, 1, 2, ...
 *
 * @author Charles Prud'homme, Arnaud Malapert, Hadrien Cambazard
 * @since 13/05/11
 */
public final class LubyCutoffStrategy extends AbstractCutoffStrategy {

    /**
     * Current cutoff, starts at 1 and will be multiplied by {@link #scaleFactor}
     * anytime {@link #getNextCutoff()} is called.
     */
    private int un = 1;

    /**
     * Current limit, which set {@link #un} to 1 when reached.
     */
    private int vn = 1;

    /**
     * A Luby cutoff strategy.
     * @param s scale factor
     */
    @SuppressWarnings("WeakerAccess")
    public LubyCutoffStrategy(long s) {
        super(s);
    }

    @Override
    public long getNextCutoff() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
