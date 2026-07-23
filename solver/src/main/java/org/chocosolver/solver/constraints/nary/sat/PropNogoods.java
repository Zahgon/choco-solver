/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.sat;

import static org.chocosolver.sat.SatSolver.makeLiteral;
import static org.chocosolver.sat.SatSolver.negated;
import static org.chocosolver.sat.SatSolver.sign;
import static org.chocosolver.sat.SatSolver.var;
import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import gnu.trove.map.hash.TIntObjectHashMap;
import gnu.trove.map.hash.TLongIntHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Deque;
import org.chocosolver.memory.IStateInt;
import org.chocosolver.sat.SatSolver;
import org.chocosolver.sat.SatSolver.Clause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.PropagatorPriority;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.ESat;
import org.chocosolver.util.tools.VariableUtils;

/**
 * A propagator to store and propagate no-goods.
 * <p>
 * Created by cprudhom on 20/01/15.
 * Project: choco.
 *
 * @author Charles Prud'homme
 */
public class PropNogoods extends Propagator<Variable> {

    /**
     * No entry value for {@link #lit2val}, {@link #lit2pos} and {@link #var2pos}.
     */
    private static final int NO_ENTRY = Integer.MAX_VALUE;

    /**
     * Mask to signed value.
     * The 33^th bit is set to 0 for "= value" and to 1 for "<= value".
     */
    private static final long BITOP = 1L << 33L;

    /**
     * Frontier between "= value" (below) and "<= value" (above)
     */
    private static final long FRONTIER = BITOP - Integer.MAX_VALUE;

    /**
     * The underlying SAT solver
     */
    private SatSolver sat_;

    /**
     * Binds couple (variable-value) to a unique literal
     */
    private TLongIntHashMap[] vv2lit;

    /**
     * Binds variable ({@link Variable#getId()} to a unique position
     */
    private int[] var2pos;

    /**
     * Binds literal to variable
     */
    private int[] lit2pos;

    /**
     * Binds literal to value.
     * A value is typically a signed int.
     * The 32^th bit is set to 0 for "= value" and to 1 for "<= value".
     */
    private long[] lit2val;

    /**
     * For comparison with SAT solver trail, to deal properly with backtrack
     */
    private IStateInt sat_trail_;

    /**
     * List of early deduction literals
     */
    private TIntList early_deductions_;

    /**
     * Local-like parameter.
     * To reduce learnt no-goods.
     */
    private BitSet test_eq;

    /**
     * Since there is no domain-clause, a fix point may not be reached by SatSolver itself.
     * Stores all modified variable to make sure a fix point is reached.
     */
    private Deque<Variable> fp;

    /**
     * Local-like parameter, for #why() method only, lazily initialized.
     */
    private TIntObjectHashMap<ArrayList<Clause>> inClauses;

    /**
     * Store new added variables when {@link #initialized} is <i>false</i>
     */
    private ArrayList<Variable> add_var;

    /**
     * Indicates if this is initialized or not
     */
    private boolean initialized = false;

    /**
     * Create a (unique) propagator for no-goods recording and propagation.
     *
     * @param model the model that declares the propagator
     */
    public PropNogoods(Model model) {
        super(new Variable[] { model.getVar(0) }, PropagatorPriority.VERY_SLOW, true);
        // erase model.ONE from the variable scope
        this.vars = new Variable[0];
        int k = 16;
        //new TIntObjectHashMap<>(16, .5f, NO_ENTRY);
        this.vv2lit = new TLongIntHashMap[k];
        //new TIntIntHashMap(16, .5f, NO_ENTRY, NO_ENTRY);
        this.lit2val = new long[k];
        Arrays.fill(lit2val, NO_ENTRY);
        //new TIntIntHashMap(16, .5f, NO_ENTRY, NO_ENTRY);
        this.lit2pos = new int[k];
        Arrays.fill(lit2pos, NO_ENTRY);
        //new TIntIntHashMap(16, .5f, NO_ENTRY, NO_ENTRY);
        this.var2pos = new int[k];
        Arrays.fill(var2pos, NO_ENTRY);
        //TODO: one satsolver per model...
        sat_ = new SatSolver();
        early_deductions_ = new TIntArrayList();
        sat_trail_ = model.getEnvironment().makeInt();
        test_eq = new BitSet();
        fp = new ArrayDeque<>();
        add_var = new ArrayList<>(16);
    }

    @Override
    public void propagate(int evtmask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void propagate(int idxVarInProp, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doVariableBound(Variable var) throws ContradictionException {
        if (VariableUtils.isInt(var)) {
            doVariableBound((IntVar) var);
        } else if (VariableUtils.isSet(var)) {
            doVariableBound((SetVar) var);
        } else {
            throw new UnsupportedOperationException("Unknown case");
        }
    }

    private void doVariableBound(IntVar var) throws ContradictionException {
        TLongIntHashMap map;
        for (long k : (map = vv2lit[var.getId()]).keys()) {
            int value = ivalue(k);
            if (iseq(k)) {
                if (var.contains(value)) {
                    if (var.isInstantiated()) {
                        VariableBound(map.get(k), true);
                    }
                } else {
                    VariableBound(map.get(k), false);
                }
            } else {
                if (var.getUB() <= value) {
                    VariableBound(map.get(k), true);
                } else if (var.getLB() > value) {
                    VariableBound(map.get(k), false);
                }
            }
        }
    }

    private void doVariableBound(SetVar var) throws ContradictionException {
        TLongIntHashMap map;
        for (long k : (map = vv2lit[var.getId()]).keys()) {
            int value = ivalue(k);
            if (iseq(k)) {
                if (var.getLB().contains(value)) {
                    VariableBound(map.get(k), true);
                } else if (!var.getUB().contains(value)) {
                    VariableBound(map.get(k), false);
                }
            } else {
                throw new UnsupportedOperationException("SetVar does not support that case");
            }
        }
    }

    @Override
    public ESat isEntailed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean impliesEntailed(TIntList lits) {
        int var;
        long value;
        boolean sign;
        Variable avar;
        for (int l : lits.toArray()) {
            sign = sign(l);
            var = var(l);
            avar = vars[lit2pos[var]];
            value = lit2val[var];
            if (VariableUtils.isInt(avar)) {
                IntVar ivar = (IntVar) avar;
                if (iseq(value)) {
                    if (sign != ivar.contains(ivalue(value))) {
                        return false;
                    }
                } else {
                    if (sign && ivar.getLB() > ivalue(value)) {
                        return false;
                    } else if (!sign && ivar.getUB() <= ivalue(value)) {
                        return false;
                    }
                }
            } else if (VariableUtils.isSet(avar)) {
                SetVar svar = (SetVar) avar;
                if (iseq(value)) {
                    if (sign != svar.getLB().contains(ivalue(value))) {
                        return false;
                    }
                } else {
                    throw new UnsupportedOperationException("SetVar does not support that case");
                }
            } else {
                throw new UnsupportedOperationException("Unknown case");
            }
        }
        return true;
    }

    private boolean clauseEntailed(ArrayList<Clause> clauses) {
        int lit, var;
        long value;
        boolean sign;
        Variable avar;
        for (Clause c : clauses) {
            int cnt = 0;
            for (int i = 0; i < c.size(); i++) {
                lit = c._g(i);
                sign = sign(lit);
                var = var(lit);
                avar = vars[lit2pos[var]];
                value = lit2val[var];
                if (VariableUtils.isInt(avar)) {
                    IntVar ivar = (IntVar) avar;
                    if (iseq(value)) {
                        if (sign != ivar.contains(ivalue(value))) {
                            cnt++;
                        } else
                            break;
                    } else {
                        if (sign && ivar.getLB() > ivalue(value)) {
                            cnt++;
                        } else if (!sign && ivar.getUB() <= ivalue(value)) {
                            cnt++;
                        } else
                            break;
                    }
                } else if (VariableUtils.isSet(avar)) {
                    SetVar svar = (SetVar) avar;
                    if (iseq(value)) {
                        if (sign != svar.getLB().contains(ivalue(value))) {
                            cnt++;
                        } else
                            break;
                    } else {
                        throw new UnsupportedOperationException("SetVar does not support that case");
                    }
                } else {
                    throw new UnsupportedOperationException("Unknown case");
                }
            }
            if (cnt == c.size())
                return false;
        }
        return true;
    }

    static boolean iseq(long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long leq(int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int ivalue(long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int Literal(IntVar ivar, int value, boolean eq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int Literal(SetVar svar, int value, boolean in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void VariableBound(int index, boolean sign) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void doReduce(int lit) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reduce the variable.
     *
     * @param sign literal to assign
     * @throws ContradictionException if reduction leads to failure
     */
    private void doReduce(IntVar ivar, boolean sign, long value) throws ContradictionException {
        if (iseq(value)) {
            if (sign) {
                ivar.instantiateTo(ivalue(value), this);
            } else {
                if (ivar.removeValue(ivalue(value), this)) {
                    fp.push(ivar);
                }
            }
        } else {
            if (sign) {
                if (ivar.updateUpperBound(ivalue(value), this)) {
                    fp.push(ivar);
                }
            } else if (ivar.updateLowerBound(ivalue(value) + 1, this)) {
                fp.push(ivar);
            }
        }
    }

    /**
     * Reduce the variable.
     *
     * @param sign literal to assign
     * @throws ContradictionException if reduction leads to failure
     */
    private void doReduce(SetVar svar, boolean sign, long value) throws ContradictionException {
        if (iseq(value)) {
            if (sign) {
                svar.force(ivalue(value), this);
            } else {
                if (svar.remove(ivalue(value), this)) {
                    fp.push(svar);
                }
            }
        } else {
            throw new UnsupportedOperationException("SetVar does not support that case");
        }
    }

    boolean declareDomainNogood(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public boolean addNogood(int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public boolean addNogood(TIntList lits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addLearnt(int... lits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void storeEarlyDeductions() {
        for (int i = 0; i < sat_.touched_variables_.size(); ++i) {
            int lit = sat_.touched_variables_.get(i);
            early_deductions_.add(lit);
        }
        sat_.touched_variables_.resetQuick();
    }

    /**
     * Apply early deduction
     *
     * @throws ContradictionException if it fails
     */
    private void applyEarlyDeductions() throws ContradictionException {
        for (int i = 0; i < early_deductions_.size(); ++i) {
            int lit = early_deductions_.get(i);
            doReduce(lit);
        }
    }
}
