/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.impl;

import gnu.trove.set.hash.TIntHashSet;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.ConstraintsName;
import org.chocosolver.solver.constraints.set.PropCardinality;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.delta.SetDelta;
import org.chocosolver.solver.variables.delta.monitor.SetDeltaMonitor;
import org.chocosolver.solver.variables.events.SetEventType;
import org.chocosolver.solver.variables.impl.scheduler.SetEvtScheduler;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.objects.setDataStructures.ISet;
import org.chocosolver.util.objects.setDataStructures.SetFactory;
import org.chocosolver.util.objects.setDataStructures.SetType;
import org.chocosolver.util.objects.setDataStructures.Set_ReadOnly;

/**
 * Set variable to represent a set of integers, i.e. a value is a set
 *
 * @author Jean-Guillaume Fages
 * @since Oct 2012
 */
public class SetVarImpl extends AbstractVariable implements SetVar {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private final ISet lb, ub, lbReadOnly, ubReadOnly;

    private SetDelta delta;

    private boolean reactOnModification;

    private IntVar cardinality = null;

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    /**
     * Creates a Set variable
     *
     * @param name		name of the variable
     * @param ker		initial kernel domain
     * @param kerType	data structure of the kernel
     * @param env		initial envelope domain
     * @param envType	data structure of the envelope
     * @param model	solver of the variable.
     */
    public SetVarImpl(String name, int[] ker, SetType kerType, int[] env, SetType envType, Model model) {
        super(name, model);
        ker = new TIntHashSet(ker).toArray();
        env = new TIntHashSet(env).toArray();
        int offSet = env.length > 0 ? env[0] : 0;
        for (int i : env) {
            offSet = Math.min(offSet, i);
        }
        lb = SetFactory.makeStoredSet(kerType, offSet, model);
        ub = SetFactory.makeStoredSet(envType, offSet, model);
        lbReadOnly = new Set_ReadOnly(lb);
        ubReadOnly = new Set_ReadOnly(ub);
        for (int i : env) {
            ub.add(i);
        }
        for (int i : ker) {
            lb.add(i);
            if (!ub.contains(i)) {
                throw new UnsupportedOperationException("Invalid SetVar domain definition : " + i + " is in the LB but not in the UB.");
            }
        }
    }

    /**
     * Creates a set variable, of domain <code>[lb, ub]</code>
     * Beware : Use this constructor with caution (domain is directly accessible)
     * lb and ub should be created properly (e.g. lb subset of ub) and should not be modified externally
     *
     * Both lb and ub should be backtrackable sets (stored sets): use SetFactory.makeStoredSet to build them
     *
     * @param name		name of the variable
     * @param lb		lower bound of the set variable (mandatory elements)
     * @param ub		upper bound of the set variable (potential elements)
     * @param model	solver of the variable.
     */
    public SetVarImpl(String name, ISet lb, ISet ub, Model model) {
        super(name, model);
        this.lb = lb;
        this.ub = ub;
        lbReadOnly = new Set_ReadOnly(lb);
        ubReadOnly = new Set_ReadOnly(ub);
        for (int i : lb) {
            if (!ub.contains(i)) {
                throw new UnsupportedOperationException("Invalid SetVar domain definition : " + i + " is in the LB but not in the UB.");
            }
        }
    }

    /**
     * Creates a fixed Set variable, equal to <code>value</code>
     * Beware : Use this constructor with caution (domain is directly accessible)
     * value should be created properly and should not be modified afterward
     *
     * @param name		name of the variable
     * @param value		value of the set variable
     * @param model	solver of the variable.
     */
    public SetVarImpl(String name, ISet value, Model model) {
        super(name, model);
        lb = value;
        ub = lb;
        lbReadOnly = new Set_ReadOnly(lb);
        ubReadOnly = new Set_ReadOnly(ub);
    }

    /**
     * Creates a fixed Set variable, equal to <code>value</code>
     *
     * @param name		name of the variable
     * @param value		value of the set variable
     * @param model	solver of the variable.
     */
    public SetVarImpl(String name, int[] value, Model model) {
        super(name, model);
        lb = SetFactory.makeConstantSet(new TIntHashSet(value).toArray());
        ub = lb;
        lbReadOnly = new Set_ReadOnly(lb);
        ubReadOnly = new Set_ReadOnly(ub);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @Override
    public boolean isInstantiated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getLB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ISet getUB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar getCard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasCard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCard(IntVar card) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean force(int element, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(int element, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean instantiateTo(int[] value, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetDelta getDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTypeAndKind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected EvtScheduler createScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createDelta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetDeltaMonitor monitorDelta(ICause propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
