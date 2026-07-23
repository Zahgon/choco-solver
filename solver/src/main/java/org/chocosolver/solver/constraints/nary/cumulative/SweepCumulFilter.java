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

import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.ISetIterator;
import org.chocosolver.util.objects.setDataStructures.SetFactory;
import org.chocosolver.util.sort.ArraySort;
import java.util.Comparator;

/**
 * Basic implementation of Sweep-based Time-Table for cumulative
 * @author Thierry Petit, Jean-Guillaume Fages
 * @since 16/10/13
 */
public class SweepCumulFilter extends CumulFilter {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    // variable bound copies (for both performance and convenience)
    protected final int[] slb, sub;

    protected final int[] elb, eub;

    protected final int[] dlb;

    protected final int[] hlb;

    // sweep events: Prune / StartCompulsoryPart / EndCompulsoryPart
    protected final static int PRU = 1, SCP = 2, ECP = 3;

    protected final Event[] events;

    protected int nbEvents;

    // map to deal with subsets of variables
    protected final int[] map;

    // > 0 duration subset
    protected final ISet tasksToUSe;

    protected boolean FIXPOINT = true;

    protected TIntArrayList temp = new TIntArrayList();

    protected TIntArrayList tprune = new TIntArrayList();

    protected ArraySort<Event> sort;

    protected Comparator<Event> eventComparator;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public SweepCumulFilter(int n) {
        super(n);
        map = new int[n];
        slb = new int[n];
        sub = new int[n];
        elb = new int[n];
        eub = new int[n];
        dlb = new int[n];
        hlb = new int[n];
        events = new Event[3 * n];
        for (int i = 0; i < 3 * n; i++) {
            events[i] = new Event();
        }
        tasksToUSe = SetFactory.makeBipartiteSet(0);
        sort = new ArraySort<>(events.length, true, false);
        eventComparator = (e1, e2) -> {
            if (e1.date == e2.date) {
                return e2.type - e1.type;
            }
            return e1.date - e2.date;
        };
    }

    //***********************************************************************************
    // GENERAL METHODS
    //***********************************************************************************
    @Override
    public void filter(IntVar[] s, IntVar[] d, IntVar[] e, IntVar[] h, IntVar capa, ISet tasks, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void removeNullDurations(IntVar[] d, ISet tasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void pruneMin(IntVar[] s, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void pruneMax(IntVar[] e, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // SWEEP ALGORITHM
    //***********************************************************************************
    protected boolean sweep(IntVar capamax, IntVar[] h, int nbT, Propagator<IntVar> aCause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void generateMinEvents(int nbT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // DATA STRUCTURES
    //***********************************************************************************
    public static class Event {

        protected int type;

        protected int index;

        protected int date;

        protected void set(int t, int i, int d) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
