/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.cumulative;

import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import java.util.Arrays;
import java.util.OptionalInt;
import java.util.stream.IntStream;

/**
 * Time-based filtering (compute the profile over every point in time)
 *
 * @author Jean-Guillaume Fages, Charles Prud'homme
 */
public class NaiveTimeCumulFilter extends CumulFilter {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private int[] time = new int[31];

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public NaiveTimeCumulFilter(int nbMaxTasks) {
        super(nbMaxTasks);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public void filter(IntVar[] s, IntVar[] d, IntVar[] e, IntVar[] h, IntVar capa, ISet tasks, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void filterInf(IntVar start, int dlb, int hlb, int min, int max, int[] time, int capaMax, Propagator<IntVar> aCause) throws ContradictionException {
        int nbOk = 0;
        int sub = start.getUB();
        for (int t = start.getLB(); t < sub; t++) {
            if (t < min || t >= max || hlb + time[t - min] <= capaMax) {
                nbOk++;
                if (nbOk == dlb) {
                    return;
                }
            } else {
                nbOk = 0;
                start.updateLowerBound(t + 1, aCause);
            }
        }
    }

    private void filterSup(IntVar start, int dlb, int hlb, int min, int max, int[] time, int capaMax, Propagator<IntVar> aCause) throws ContradictionException {
        int nbOk = 0;
        int elb = start.getLB() + dlb;
        for (int t = start.getUB() + dlb; t > elb; t--) {
            if (t - 1 < min || t - 1 >= max || hlb + time[t - min - 1] <= capaMax) {
                nbOk++;
                if (nbOk == dlb) {
                    return;
                }
            } else {
                nbOk = 0;
                start.updateUpperBound(t - 1 - dlb, aCause);
            }
        }
    }
}
