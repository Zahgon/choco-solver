/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.lns.neighbors;

import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.SetVar;
import java.util.Random;

/**
 * A random LNS neighbor for a set variable
 * This class serves mostly as an example on how to use LNS with set variables.
 * <br/>
 *
 * @author Jean-Guillaume Fages
 * @since 18/01/19
 */
public class SetRandomNeighbor implements INeighbor {

    protected final SetVar var;

    protected final TIntArrayList value;

    protected final Random rd = new Random(0);

    public SetRandomNeighbor(SetVar variable) {
        this.var = variable;
        this.value = new TIntArrayList();
    }

    @Override
    public void recordSolution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void fixSomeVariables() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void loadFromSolution(Solution solution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
