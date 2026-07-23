/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.memory.trailing;

import org.chocosolver.memory.*;
import org.chocosolver.memory.structure.IOperation;
import org.chocosolver.memory.trailing.trail.*;
import org.chocosolver.memory.trailing.trail.flatten.*;

/**
 * The root class for managing memory and sessions.
 * <p/>
 * A environment is associated to each problem.
 * It is responsible for managing backtrackable data.
 */
public class EnvironmentTrailing extends AbstractEnvironment {

    /**
     * The maximum numbers of worlds that a
     * {@link org.chocosolver.memory.IStorage} can handle.
     */
    public static final int NBWORLDS = 128;

    /**
     * The maximum numbers of updates that a
     * {@link org.chocosolver.memory.IStorage} can handle.
     */
    public static final int NBUPATES = 256;

    /**
     * The load factor to update {@link org.chocosolver.memory.IStorage}.
     */
    public static final double LOADFACTOR = 2;

    //Contains all the {@link IStorage} trails for
    // storing different kinds of data.
    private IStoredIntTrail intTrail;

    private IStoredBoolTrail boolTrail;

    private IStoredLongTrail longTrail;

    private IStoredDoubleTrail doubleTrail;

    private IOperationTrail operationTrail;

    private StoredIntVectorTrail intVectorTrail;

    private StoredDoubleVectorTrail doubleVectorTrail;

    /**
     * Contains all the {@link org.chocosolver.memory.IStorage} trails for
     * storing different kinds of data.
     */
    private IStorage[] trails = new IStorage[0];

    private int trailSize = 0;

    @Override
    public void worldPush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void worldPop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void worldCommit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateInt makeInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateInt makeInt(final int initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateBool makeBool(final boolean initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateIntVector makeIntVector(final int size, final int initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateDoubleVector makeDoubleVector(final int size, final double initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateDouble makeFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateDouble makeFloat(final double initialValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateLong makeLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateLong makeLong(final long init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void increaseTrail() {
        // TODO check resizing
        IStorage[] tmp = trails;
        trails = new IStorage[tmp.length + 1];
        System.arraycopy(tmp, 0, trails, 0, tmp.length);
    }

    public void setIntTrail(IStoredIntTrail itrail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IStoredIntTrail getIntTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLongTrail(IStoredLongTrail ltrail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IStoredLongTrail getLongTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBoolTrail(IStoredBoolTrail btrail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IStoredBoolTrail getBoolTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDoubleTrail(IStoredDoubleTrail dtrail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IStoredDoubleTrail getDoubleTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOperationTrail(IOperationTrail otrail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IOperationTrail getOperationTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // SPECIFIC DATA STRUCTURES                                                                                       //
    // NOTE: this data structures should not be used...
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public StoredIntVectorTrail getIntVectorTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StoredDoubleVectorTrail getDoubleVectorTrail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void save(IOperation oldValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
