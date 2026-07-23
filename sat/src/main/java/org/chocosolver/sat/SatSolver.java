/*
 * This file is part of choco-sat, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.sat;

import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import gnu.trove.map.hash.TIntObjectHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/**
 * A MiniSat solver.
 * <p>
 * (or-tools, booleans.cc, ty L. Perron).
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 12/07/13
 */
public class SatSolver implements SatFactory {

    /**
     * static const Literal kUndefinedLiteral = Literal(-2);
     */
    private static final int kUndefinedLiteral = -2;

    // If false, the constraints are already unsatisfiable. No part of
    // the solver state may be used!
    public boolean ok_;

    // List of problem addClauses.
    public ArrayList<Clause> clauses;

    // List of learnt addClauses.
    public ArrayList<Clause> learnts;

    // 'watches_[lit]' is a list of constraints watching 'lit'(will go
    // there if literal becomes true).
    private TIntObjectHashMap<ArrayList<Watcher>> watches_;

    // implies_[lit] is a list of literals to set to true if 'lit' becomes true.
    public TIntObjectHashMap<TIntArrayList> implies_;

    // The current assignments.
    TIntObjectHashMap<Boolean> assignment_;

    // Assignment stack; stores all assigments made in the order they
    // were made.
    TIntArrayList trail_;

    // Separator indices for different decision levels in 'trail_'.
    TIntArrayList trail_markers_;

    // Head of queue(as index into the trail_.
    int qhead_;

    // Number of variables
    int num_vars_;

    private TIntArrayList temporary_add_vector_;

    public TIntArrayList touched_variables_;

    public SatSolver() {
        this.ok_ = true;
        this.qhead_ = 0;
        num_vars_ = 0;
        this.clauses = new ArrayList<>();
        this.learnts = new ArrayList<>();
        this.watches_ = new TIntObjectHashMap<>();
        this.implies_ = new TIntObjectHashMap<>();
        this.assignment_ = new TIntObjectHashMap<>();
        this.trail_ = new TIntArrayList();
        this.trail_markers_ = new TIntArrayList();
        this.temporary_add_vector_ = new TIntArrayList();
        this.touched_variables_ = new TIntArrayList();
    }

    @Override
    public SatSolver _me() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add a new variable.
    public int newVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add a clause to the solver.
    public boolean addClause(TIntList ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean learnClause(int... ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add the empty clause, making the solver contradictory.
    boolean addEmptyClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add a unit clause to the solver.
    public boolean addClause(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add a binary clause to the solver.
    boolean addClause(int p, int q) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add a ternary clause to the solver.
    boolean addClause(int p, int q, int r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Incremental propagation.
    boolean initPropagator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Backtrack until a certain level.
    public void cancelUntil(int level) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Gives the current decisionlevel.
    public int trailMarker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The current value of a variable.
    Boolean valueVar(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The current value of a literal.
    Boolean valueLit(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The current number of original clauses.
    int nClauses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // The current number of original clauses.
    public int nLearnt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Propagates one literal, returns true if successful, false in case
    // of failure.
    public boolean propagateOneLiteral(int lit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int incrementVariableCounter() {
        return num_vars_++;
    }

    // Begins a new decision level.
    private void pushTrailMarker() {
        trail_markers_.add(trail_.size());
    }

    // Enqueue a literal. Assumes value of literal is undefined.
    void uncheckedEnqueue(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void dynUncheckedEnqueue(int l) {
        touched_variables_.add(l);
    }

    // Test if fact 'p' contradicts current state, Enqueue otherwise.
    private boolean enqueue(int l) {
        if (valueLit(l) != Boolean.kUndefined) {
            return valueLit(l) != Boolean.kFalse;
        } else {
            uncheckedEnqueue(l);
            return true;
        }
    }

    // Attach a clause to watcher lists.
    private void attachClause(Clause cr) {
        assert cr.size() > 1;
        ArrayList<Watcher> l0 = watches_.get(negated(cr._g(0)));
        if (l0 == null) {
            l0 = new ArrayList<>();
            watches_.put(negated(cr._g(0)), l0);
        }
        ArrayList<Watcher> l1 = watches_.get(negated(cr._g(1)));
        if (l1 == null) {
            l1 = new ArrayList<>();
            watches_.put(negated(cr._g(1)), l1);
        }
        l0.add(new Watcher(cr, cr._g(1)));
        l1.add(new Watcher(cr, cr._g(0)));
    }

    public void detachLearnt(int ci) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Perform unit propagation. returns true upon success.
    boolean propagate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean propagateClauses(int p) {
        boolean result = true;
        // 'p' is enqueued fact to propagate.
        ArrayList<Watcher> ws = watches_.get(p);
        int i = 0;
        int j = 0;
        while (ws != null && i < ws.size()) {
            // Try to avoid inspecting the clause:
            int blocker = ws.get(i).blocker;
            if (valueLit(blocker) == Boolean.kTrue) {
                ws.set(j++, ws.get(i++));
                continue;
            }
            // Make sure the false literal is data[1]:
            Clause cr = ws.get(i).clause;
            final int false_lit = negated(p);
            if (cr._g(0) == false_lit) {
                cr._s(0, cr._g(1));
                cr._s(1, false_lit);
            }
            assert (cr._g(1) == false_lit);
            i++;
            // If 0th watch is true, then clause is already satisfied.
            final int first = cr._g(0);
            Watcher w = new Watcher(cr, first);
            if (first != blocker && valueLit(first) == Boolean.kTrue) {
                ws.set(j++, w);
                continue;
            }
            // Look for new watch:
            boolean cont = false;
            for (int k = 2; k < cr.size(); k++) {
                if (valueLit(cr._g(k)) != Boolean.kFalse) {
                    cr._s(1, cr._g(k));
                    cr._s(k, false_lit);
                    ArrayList<Watcher> lw = watches_.get(negated(cr._g(1)));
                    if (lw == null) {
                        lw = new ArrayList<>();
                        watches_.put(negated(cr._g(1)), lw);
                    }
                    lw.add(w);
                    cont = true;
                    break;
                }
            }
            // Did not find watch -- clause is unit under assignment:
            if (!cont) {
                ws.set(j++, w);
                if (valueLit(first) == Boolean.kFalse) {
                    result = false;
                    qhead_ = trail_.size();
                    // Copy the remaining watches_:
                    while (i < ws.size()) {
                        ws.set(j++, ws.get(i++));
                    }
                    touched_variables_.add(first);
                } else {
                    uncheckedEnqueue(first);
                }
            }
        }
        if (ws != null) {
            if (ws.size() > j) {
                ws.subList(j, ws.size()).clear();
            }
        }
        return result;
    }

    private boolean propagateImplies(int p) {
        TIntList to_add = implies_.get(p);
        if (to_add != null) {
            for (int i = 0; i < to_add.size(); ++i) {
                if (!enqueue(to_add.get(i))) {
                    touched_variables_.add(to_add.get(i));
                    return false;
                }
            }
        }
        return true;
    }

    public static int makeLiteral(int var, boolean sign) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int negated(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean sign(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int var(int l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * inline Boolean MakeBoolean(bool x) { return Boolean(!x); }
     */
    private static Boolean makeBoolean(boolean b) {
        return (b ? Boolean.kTrue : Boolean.kFalse);
    }

    /**
     * inline Boolean Xor(Boolean a, bool b) {
     * return Boolean((uint8)(a.value() ^ (uint8) b));
     * }
     */
    private static Boolean xor(Boolean a, boolean b) {
        return Boolean.make((byte) (a.value() ^ (b ? 1 : 0)));
    }

    /**
     * Clause -- a simple class for representing a clause
     * <br/>
     *
     * @author Charles Prud'homme, Laurent Perron
     * @since 12/07/13
     */
    public static class Clause {

        private int[] literals_;

        Clause(int[] ps) {
            literals_ = ps.clone();
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int _g(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int _s(int pos, int l) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        int pos(int l) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * // A watcher represent a clause attached to a literal.
     * <br/>
     * (or-tools, booleans.cc, ty L. Perron).
     *
     * @author Charles Prud'homme
     * @since 12/07/13
     */
    static class Watcher {

        Clause clause;

        int blocker;

        Watcher(final Clause cr, int l) {
            this.clause = cr;
            this.blocker = l;
        }
    }

    /**
     * <br/>
     * (or-tools, booleans.cc, ty L. Perron).
     *
     * @author Charles Prud'homme, Laurent Perron
     * @since 12/07/13
     */
    enum Boolean {

        kTrue((byte) 0), kFalse((byte) 1), kUndefined((byte) 2);

        byte value;

        Boolean(byte value) {
            this.value = value;
        }

        public byte value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Boolean make(byte b) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void copyFrom(SatSolver o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long nbclauses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long numvars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
