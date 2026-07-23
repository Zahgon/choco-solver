/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.tree;

/**
 *  This class is adapted from : a
 *  <a href="https://github.com/masonmlai/interval-tree">balanced binary-search tree keyed by
 * Interval objects</a>.
 * @author <a href="https://github.com/masonmlai" >Mason M Lai</a>
 * @author Charles Prud'homme
 */
public interface Interval extends Comparable<Interval> {

    /**
     * Returns the starting point of this.
     */
    int start();

    /**
     * Returns the ending point of this. <p> The interval does not include this point.
     */
    int end();

    default int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAdjacent(Interval other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean overlaps(Interval o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean overlaps(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int compareTo(Interval o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default int compareTo(int s, int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
