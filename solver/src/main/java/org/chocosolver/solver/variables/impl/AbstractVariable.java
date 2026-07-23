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

import org.chocosolver.solver.Cause;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IVariableMonitor;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.view.IView;
import org.chocosolver.util.iterators.EvtScheduler;

/**
 * Class used to factorise code The subclass must implement Variable interface <br/>
 *
 * @author Jean-Guillaume Fages
 * @author Charles Prud'homme
 * @since 30 june 2011
 */
public abstract class AbstractVariable implements Variable {

    /**
     * Message associated with last value removals exception.
     */
    static final String MSG_REMOVE = "remove last value";

    /**
     * Message associated with domain wipe out exception.
     */
    protected static final String MSG_EMPTY = "empty domain";

    /**
     * Message associated with double instantiation exception.
     */
    protected static final String MSG_INST = "already instantiated";

    /**
     * Default exception message.
     */
    static final String MSG_UNKNOWN = "unknown value";

    /**
     * Message associated with wrong upper bound exception.
     */
    static final String MSG_UPP = "new lower bound is greater than upper bound";

    /**
     * Message associated with wrong lower bound exception.
     */
    static final String MSG_LOW = "new upper bound is lesser than lower bound";

    /**
     * Message associated with wrong bounds exception.
     */
    static final String MSG_BOUND = "new bounds are incorrect";

    /**
     * Unique ID of this variable.
     */
    private final int ID;

    /**
     * Reference to the model containing this variable (unique).
     */
    protected final Model model;

    /**
     * Name of the variable.
     */
    protected final String name;

    /**
     * List of propagators of this variable.
     */
    protected Propagator[] propagators;

    /**
     * Store the index of this variable in each of its propagators.
     */
    int[] pindices;

    /**
     * Dependency indices, for efficient scheduling purpose.
     */
    private int[] dindices;

    /**
     * Nb dependencies
     */
    private int dsize;

    /**
     * List of views based on this variable.
     */
    private IView[] views;

    /**
     * Index of the last not null view in <code>views</code>.
     */
    private int vIdx;

    /**
     * List of monitors observing this variable.
     */
    protected IVariableMonitor[] monitors;

    /**
     * Index of the last not null monitor in <code>monitors</code>.
     */
    protected int mIdx;

    /**
     * The event scheduler of this variable, for efficient scheduling purpose. It stores propagators
     * wrt the propagation conditions.
     */
    private EvtScheduler scheduler;

    ////////////////////////////////////////////////////////////////////////////////////////////////
    // FOR PROPAGATION PURPOSE
    ////////////////////////////////////////////////////////////////////////////////////////////////
    /**
     * possibly aggregated event's mask
     */
    private int mask;

    /**
     * possibly aggregated event's cause
     */
    private ICause cause;

    //////////////////////////////////////////////////////////////////////////////////////
    /**
     * Create the shared data of any type of variable.
     *
     * @param name  name of the variable
     * @param model model which declares this variable
     */
    protected AbstractVariable(String name, Model model) {
        this.name = name;
        this.model = model;
        this.views = new IView[2];
        this.monitors = new IVariableMonitor[2];
        this.propagators = new Propagator[8];
        this.pindices = new int[8];
        this.ID = this.model.nextId();
        this.model.associates(this);
        this.scheduler = createScheduler();
        this.dsize = this.scheduler.select(0) + 1;
        this.dindices = new int[dsize + 1];
    }

    protected abstract EvtScheduler createScheduler();

    @Override
    public final int getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int link(Propagator propagator, int idxInProp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Move a propagator from position 'from' to position 'to' in {@link #propagators}. The element
     * at position 'from' will then be 'null'.
     *
     * @param from a position in {@link #propagators}
     * @param to   a position in {@link #propagators}
     */
    private void move(int from, int to) {
        if (propagators[from] != null) {
            propagators[to] = propagators[from];
            pindices[to] = pindices[from];
            propagators[to].setVIndices(pindices[from], to);
            propagators[from] = null;
        }
    }

    int subscribe(Propagator p, int ip, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int swapOnPassivate(Propagator propagator, int idxInProp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int swapOnActivate(Propagator propagator, int idxInProp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void unlink(Propagator propagator, int idxInProp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void cancel(int pp, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Propagator[] getPropagators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Propagator getPropagator(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getNbProps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int[] getPIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void setPIndice(int pos, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getDindex(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getIndexInPropagator(int pidx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////
    ///// 	methodes 		de 	  l'interface 	  Variable	   /////
    ////////////////////////////////////////////////////////////////
    @Override
    public void notifyPropagators(IEventType event, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void notifyMonitors(IEventType event) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyViews(IEventType event, ICause cause) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addMonitor(IVariableMonitor monitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeMonitor(IVariableMonitor monitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void subscribeView(IView view) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void contradiction(ICause cause, String message) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNbViews() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IView getView(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Variable o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isBool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isAConstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public final EvtScheduler getEvtScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntVar asIntVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BoolVar asBoolVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RealVar asRealVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SetVar asSetVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void storeEvents(int m, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMask() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ICause getCause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
