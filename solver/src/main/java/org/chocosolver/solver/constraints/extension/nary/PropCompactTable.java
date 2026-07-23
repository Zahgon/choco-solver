/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.extension.nary;

import org.chocosolver.memory.IEnvironment;
import org.chocosolver.memory.IStateInt;
import org.chocosolver.memory.IStateLong;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.constraints.extension.Tuples;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.delta.IIntDeltaMonitor;
import org.chocosolver.solver.variables.events.PropagatorEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.procedure.UnaryIntProcedure;

/**
 * Propagator for table constraint based on "Compact-Table: Efficiently Filtering Table Constraints
 * with Reversible Sparse Bit-Sets" Only for feasible Tuples
 *
 * @author Jean-Guillaume FAGES
 * @author Charles Prud'homme
 * @since 28/04/2016
 */
public class PropCompactTable extends Propagator<IntVar> {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    RSparseBitSet currTable;

    // only for checker
    protected Tuples tuples;

    protected long[][][] supports;

    int[][] residues;

    protected int[] offset;

    protected IIntDeltaMonitor[] monitors;

    private UnaryIntProcedure<Integer> onValRem;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    /**
     * Create a propagator for table constraint Only for feasible Tuples
     *
     * @param vars   scope
     * @param tuples list of feasible tuples
     */
    public PropCompactTable(IntVar[] vars, Tuples tuples) {
        super(vars, PropagatorPriority.QUADRATIC, true);
        this.tuples = tuples;
        this.currTable = new RSparseBitSet(model.getEnvironment(), this.tuples.nbTuples());
        computeSupports(tuples);
        monitors = new IIntDeltaMonitor[vars.length];
        for (int i = 0; i < vars.length; i++) {
            monitors[i] = vars[i].monitorDelta(this);
        }
        onValRem = makeProcedure();
    }

    //***********************************************************************************
    // INITIALIZATION
    //***********************************************************************************
    protected UnaryIntProcedure<Integer> makeProcedure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void computeSupports(Tuples tuples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // FILTERING
    //***********************************************************************************
    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int vIdx, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void filterDomains() throws ContradictionException {
        if (currTable.isEmpty()) {
            // to keep as we skip instantiated vars
            fails();
        }
        for (int i = 0; i < vars.length; i++) {
            if (vars[i].hasEnumeratedDomain()) {
                enumFilter(i);
            } else {
                boundFilter(i);
            }
        }
    }

    private void boundFilter(int i) throws ContradictionException {
        int lb = vars[i].getLB();
        int ub = vars[i].getUB();
        for (int v = lb; v <= ub; v++) {
            int index = residues[i][v - offset[i]];
            if ((currTable.words[index].get() & supports[i][v - offset[i]][index]) == 0L) {
                index = currTable.intersectIndex(supports[i][v - offset[i]]);
                if (index == -1) {
                    lb++;
                } else {
                    residues[i][v - offset[i]] = index;
                    break;
                }
            } else {
                break;
            }
        }
        vars[i].updateLowerBound(lb, this);
        for (int v = ub; v >= lb; v--) {
            int index = residues[i][v - offset[i]];
            if ((currTable.words[index].get() & supports[i][v - offset[i]][index]) == 0L) {
                index = currTable.intersectIndex(supports[i][v - offset[i]]);
                if (index == -1) {
                    ub--;
                } else {
                    residues[i][v - offset[i]] = index;
                    break;
                }
            } else {
                break;
            }
        }
        vars[i].updateUpperBound(ub, this);
    }

    private void enumFilter(int i) throws ContradictionException {
        int ub = vars[i].getUB();
        for (int v = vars[i].getLB(); v <= ub; v = vars[i].nextValue(v)) {
            int index = residues[i][v - offset[i]];
            if ((currTable.words[index].get() & supports[i][v - offset[i]][index]) == 0L) {
                index = currTable.intersectIndex(supports[i][v - offset[i]]);
                if (index == -1) {
                    vars[i].removeValue(v, this);
                } else {
                    residues[i][v - offset[i]] = index;
                }
            }
        }
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // RSparseBitSet
    //***********************************************************************************
    protected class RSparseBitSet {

        protected IStateLong[] words;

        private int[] index;

        private IStateInt limit;

        private long[] mask;

        protected RSparseBitSet(IEnvironment environment, int nbBits) {
            int nw = nbBits / 64;
            if (nw * 64 < nbBits)
                nw++;
            index = new int[nw];
            mask = new long[nw];
            limit = environment.makeInt(nw - 1);
            words = new IStateLong[nw];
            for (int i = 0; i < nw; i++) {
                index[i] = i;
                words[i] = environment.makeLong(-1L);
            }
        }

        private boolean isEmpty() {
            return limit.get() == -1;
        }

        protected void clearMask() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void reverseMask() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void addToMask(long[] wordsToAdd) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void intersectWithMask() {
            for (int i = limit.get(); i >= 0; i--) {
                int offset = index[i];
                long w = words[offset].get() & mask[offset];
                if (words[offset].get() != w) {
                    words[offset].set(w);
                    if (w == 0L) {
                        index[i] = index[limit.get()];
                        index[limit.get()] = offset;
                        limit.add(-1);
                    }
                }
            }
        }

        private int intersectIndex(long[] m) {
            for (int i = limit.get(); i >= 0; i--) {
                int offset = index[i];
                if ((words[offset].get() & m[offset]) != 0L) {
                    return offset;
                }
            }
            return -1;
        }
    }
}
