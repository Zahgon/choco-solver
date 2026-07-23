/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.memory;

import org.chocosolver.memory.trailing.EnvironmentTrailing;
import org.chocosolver.memory.trailing.trail.*;
import org.chocosolver.memory.trailing.trail.chunck.*;
import org.chocosolver.memory.trailing.trail.flatten.*;

/**
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 10/05/2016.
 */
public class EnvironmentBuilder {

    /**
     * The maximum numbers of worlds that a
     * {@link org.chocosolver.memory.IStorage} can handle.
     */
    private int worldnumber = EnvironmentTrailing.NBWORLDS;

    /**
     * The maximum numbers of updates that a
     * {@link org.chocosolver.memory.IStorage} can handle.
     */
    private int worldsize = EnvironmentTrailing.NBUPATES;

    /**
     * The load factor to update {@link org.chocosolver.memory.IStorage}.
     */
    private double loadfactor = EnvironmentTrailing.LOADFACTOR;

    /**
     * Trail to consider to manage doubles
     */
    private IStoredDoubleTrail dt;

    /**
     * Trail to consider to manage booleans
     */
    private IStoredBoolTrail bt;

    /**
     * Trail to consider to manage integers
     */
    private IStoredIntTrail it;

    /**
     * Trail to consider to manage longs
     */
    private IStoredLongTrail lt;

    /**
     * Trail to consider to manage operations
     */
    private IOperationTrail ot;

    public EnvironmentBuilder setWorldSize(int ws) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setWorldNumber(int wn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setLoadfactor(double lf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setTrail(IStoredIntTrail t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setTrail(IStoredLongTrail t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setTrail(IStoredDoubleTrail t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setTrail(IStoredBoolTrail t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder setTrail(IOperationTrail t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentTrailing build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder fromChunk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EnvironmentBuilder fromFlat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
