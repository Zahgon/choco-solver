/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.learn;

import org.chocosolver.memory.IStateInt;
import org.chocosolver.solver.Cause;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils;
import java.util.Comparator;
import java.util.HashMap;

/**
 * This implication graph is lazily built.
 * It maintains the list of events invoked during propagation on each variable,
 * and maintains a copy of each domain.
 * <p>
 * Data is stored in a stack, where each entry is a tuple:
 * <pre>< v, D, c, m, p, n></pre>
 * where :
 *     <ul>
 *         <li>v is the variable modified,</li>
 *         <li>D is its current domain,</li>
 *         <li>c is the cause (most of the time, a propagator),</li>
 *         <li>m is the mask of event that triggers the modification,</li>
 *         <li>p is a pointer to the previous entry on v in the stack</li>
 *         <li>n is a pointer to the next entry on v in the stack (if any)</li>
 *     </ul>
 * <p>
 *     Note that, under some conditions, two entries can be merged into a single one.
 *
 * Project: choco-solver.
 * @author Charles Prud'homme
 * @since 25/01/2017.
 */
public class LazyImplications extends Implications {

    /**
     * An entry < v, D, c, m, p, n> where :
     *     <ul>
     *         <li>v is the variable modified,</li>
     *         <li>D is its current domain,</li>
     *         <li>c is the cause (most of the time, a propagator),</li>
     *         <li>m is the mask event that triggers the modification,</li>
     *         <li>i is the index of this entry in the stack</li>
     *         <li>p is a pointer to the previous entry on v in the stack</li>
     *     </ul>
     *
     *     Invar:  (p < n) xor ("root entry")
     */
    static class Entry implements Comparator<Entry> {

        // modified variable
        IntVar v;

        // domain after modification
        IntIterableRangeSet d;

        // who causes the modification
        ICause c;

        // mask of the event
        int m;

        int e;

        // index of this in the stack
        int i;

        // index of direct predecessor (same variable)
        int p;

        // decision level
        int dl;

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Entry() {
            d = new IntIterableRangeSet();
        }

        public void set(IntVar v, ICause c, int m, int e, int i, int p, int dl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IntIterableRangeSet getD() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setPrev(int p) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compare(Entry o1, Entry o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Ordered list of entries.
     */
    Entry[] entries;

    /**
     * Pointer, per variable, to the root entry {@link #entries}
     */
    final HashMap<IntVar, Entry> rootEntries;

    /**
     * Number of entries stored -- backtrackable
     */
    private final IStateInt size;

    /**
     * Number of active entries in {@link #entries}
     */
    private int nbEntries;

    /**
     * Inform when a decision level changes
     */
    private boolean tagDl;

    /**
     * Create lazily built implication graph
     * @param model the model that uses this
     */
    LazyImplications(Model model) {
        nbEntries = 0;
        size = model.getEnvironment().makeInt(0);
        // to force history manually -- required when created during the search
        size._set(0, 0);
        entries = new Entry[16];
        rootEntries = new HashMap<>(16, .5f);
        init(model);
    }

    @Override
    public void init(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return <i>true</i> if links between nodes in this graph are correct
     */
    private boolean checkIntegrity() {
        for (Entry r : rootEntries.values()) {
            int dec = nbEntries;
            Entry prev = entries[r.p];
            if (prev.i > dec)
                return false;
            while (dec > 0 && prev != r) {
                prev = entries[prev.p];
                dec--;
            }
            if (dec == 0)
                return false;
        }
        return true;
    }

    /**
     * Remove node below <i>upto</i> in the graph, and reconnect the new leaves with their root node.
     * @param upto last correct node
     */
    private void synchronize(int upto) {
        for (int p = upto; p < nbEntries; p++) {
            Entry e = entries[p];
            Entry root = rootEntries.get(e.v);
            if (root.p >= upto) {
                root.setPrev(e.p);
            }
        }
        nbEntries = upto;
        assert !XParameters.DEBUG_INTEGRITY || checkIntegrity();
    }

    @Override
    public void tagDecisionLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void undoLastEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Make sure that a new entry can be added into this graph
     */
    private void ensureCapacity() {
        if (nbEntries >= entries.length) {
            int oldCapacity = entries.length;
            int newCapacity = oldCapacity + (oldCapacity >> 1);
            Entry[] entBigger = new Entry[newCapacity];
            System.arraycopy(entries, 0, entBigger, 0, oldCapacity);
            entries = entBigger;
        }
    }

    /**
     * Return <i>true</i> if two entries, based on the same variable, can be merged.
     * It depends on {@link XParameters#MERGE_CONDITIONS} which can be set to:
     * <ul>
     *     <li>
     *         0: merge is disabled
     *     </li>
     *     <li>
     *         1: merge two consecutive entries with the same variable and cause
     *     </li>
     *     <li>
     *          2: merge two entries with the same variable and cause,
     *          as long as they are done in the same filtering call.
     *     </li>
     * </ul>
     *
     * @param prev previous entry to merge with
     * @param cause cause of the current event to merge into prev
     * @return <i>true</i> if two entries can be merged into a single one.
     */
    @SuppressWarnings("ConstantConditions")
    private boolean mergeConditions(Entry prev, ICause cause) {
        switch(XParameters.MERGE_CONDITIONS) {
            default:
            case 0:
                return false;
            case 1:
                return nbEntries - 1 == prev.i && cause == prev.c;
        }
    }

    /**
     * Merge two consecutive entries as long as they are based on the same variable and cause.
     * The domain and mask are merged.
     * @param evt event received
     * @param one value removed, new lower bound, new upper bound or singleton value, wrt to <i>evt</i>
     * @param nentry entry to merge with
     */
    private void mergeEntry(IntEventType evt, int one, Entry nentry) {
        nentry.m |= evt.getMask();
        mergeDomain(nentry.getD(), evt, one);
    }

    /**
     * Update a domain wrt a given event and its specialization
     * @param dom domain to update
     * @param mask event mask
     * @param one an int (value removed, new bound, or singleton)
     */
    private static void mergeDomain(IntIterableRangeSet dom, IntEventType mask, int one) {
        switch(mask) {
            case VOID:
            case BOUND:
                throw new Error("Unknown case " + mask);
            case INSTANTIATE:
                dom.retainBetween(one, one);
                break;
            case REMOVE:
                dom.remove(one);
                break;
            case INCLOW:
                dom.removeBetween(dom.min(), one - 1);
                break;
            case DECUPP:
                dom.removeBetween(one + 1, dom.max());
                break;
        }
    }

    /**
     * Create a domain wrt a given event and its specialization
     * @param to domain to create
     * @param from domain to read
     * @param mask event mask
     * @param one an int (value removed, new bound, or singleton)
     */
    private static void createDomain(IntIterableRangeSet to, IntIterableRangeSet from, IntEventType mask, int one) {
        switch(mask) {
            case VOID:
            case BOUND:
                throw new Error("Unknown case VOID");
            case REMOVE:
                IntIterableSetUtils.unionOf(to, from);
                to.remove(one);
                break;
            case INCLOW:
                IntIterableSetUtils.intersection(to, from, one, from.max());
                break;
            case DECUPP:
                IntIterableSetUtils.intersection(to, from, from.min(), one);
                break;
            case INSTANTIATE:
                IntIterableSetUtils.intersection(to, from, one, one);
                break;
        }
    }

    /**
     * Create a new entry in this graph
     * @param var a variable
     * @param cause the cause of <i>var</i> modification
     * @param evt the type of event received
     * @param one value removed, new lower bound, new upper bound or singleton value, wrt to <i>evt</i>
     * @param root its root node
     * @param prev its predecessor
     */
    private void addEntry(IntVar var, ICause cause, IntEventType evt, int one, Entry root, Entry prev) {
        ensureCapacity();
        // create entry
        Entry nentry = entries[nbEntries];
        if (nentry == null) {
            nentry = entries[nbEntries] = new Entry();
        } else {
            nentry.getD().clear();
        }
        int dl = entries[nbEntries - 1].dl;
        if (tagDl) {
            tagDl = false;
            dl++;
        }
        nentry.set(var, cause, evt.getMask(), one, nbEntries, prev.i, dl);
        // make a (weak) copy of prev domain and update it wrt to current event
        createDomain(nentry.getD(), prev.d, evt, one);
        // connect everything
        root.setPrev(nbEntries);
        size.add(1);
        nbEntries++;
    }

    @Override
    public void pushEvent(IntVar var, ICause cause, IntEventType evt, int one, int two, int three) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int rightmostNode(int limit, IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void collectNodesFromConflict(ContradictionException cft, ValueSortedMap<IntVar> front) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void predecessorsOf(int p, ValueSortedMap<IntVar> front) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void findPredecessor(ValueSortedMap<IntVar> front, IntVar vi, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ICause getCauseAt(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getEventMaskAt(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar getIntVarAt(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getValueAt(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDecisionLevelAt(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntIterableRangeSet getDomainAt(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPredecessorOf(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntIterableRangeSet getRootDomain(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void copyComplementSet(IntVar var, IntIterableRangeSet set, IntIterableRangeSet dest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Entry getEntry(int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
