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

import org.chocosolver.memory.structure.BasicIndexedBipartiteSet;
import org.chocosolver.memory.structure.OneWordS32BitSet;
import org.chocosolver.memory.structure.OneWordS64BitSet;
import org.chocosolver.memory.structure.S64BitSet;

/**
 * Super class of all environments !
 */
public abstract class AbstractEnvironment implements IEnvironment {

    protected int currentWorld = 0;

    private static final int SIZE = 128;

    private ICondition condition = ICondition.FALSE;

    protected int timestamp;

    /**
     * Shared BitSet
     */
    private BasicIndexedBipartiteSet booleanSet;

    protected AbstractEnvironment() {
        this.timestamp = 0;
    }

    @Override
    public final int getWorldIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getTimeStamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IStateBitSet makeBitSet(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void worldPopUntil(int w) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void createSharedBipartiteSet(int size) {
        booleanSet = new BasicIndexedBipartiteSet(this, size);
    }

    @Override
    public final BasicIndexedBipartiteSet getSharedBipartiteSetForBooleanVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean fakeHistoryNeeded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildFakeHistoryOn(ICondition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
