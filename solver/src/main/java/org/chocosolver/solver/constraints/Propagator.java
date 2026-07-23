/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints;

import org.chocosolver.memory.structure.IOperation;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Identity;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.learn.ExplanationForSignedClause;
import org.chocosolver.solver.learn.Implications;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.solver.variables.events.PropagatorEventType;
import org.chocosolver.util.ESat;
import org.chocosolver.util.objects.IntCircularQueue;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.queues.CircularQueue;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import java.util.Arrays;
import java.util.function.Consumer;
import static java.lang.System.arraycopy;
import static java.util.Arrays.copyOf;
import static org.chocosolver.solver.constraints.PropagatorPriority.LINEAR;
import static org.chocosolver.solver.variables.events.IEventType.ALL_EVENTS;
import static org.chocosolver.solver.variables.events.PropagatorEventType.CUSTOM_PROPAGATION;
import static org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils.unionOf;

/**
 * A <code>Propagator</code> class defines methods to react on a <code>Variable</code> objects modifications.
 * It is observed by <code>Constraint</code> objects and can notify them when a <code>Variable</code> event occurs.
 * <br/>
 * Propagator methods are assumed to be idempotent, ie :
 * Let f be a propagator method, such that f : D -> D' include D, where D the union of variable domains involved in f.
 * Then, f(D)=f(D').
 * <p>
 * <br/>
 * A <code>Propagator</code> declares a filtering algorithm to apply to the <code>Variables</code> objects
 * in scope in order to reduce their <code>Domain</code> objects.
 * That's why the <code>propagate</code> method should be adapted to the expected filtering algorithm.
 * This method is called through <code>Constraint</code> observers when an event occurs on a scoped <code>Variable</code>
 * object. <code>propagate</code> method can throw a <code>ContradictionException</code>
 * when this <code>Propagator</code> object detects a contradiction, within its filtering algorithm, like domain wipe out,
 * out of domain value instantiation or other incoherence.
 * <br/>
 * Furthermore, a <code>Propagator</code> object can be <i>entailed</i> : considering the current state of its <code>Variable</code>
 * objects, the internal filtering algorithm becomes useless (for example: NEQ propagator and a couple of <code>Variable</code>
 * objects with disjoint domains). In other words, whatever are the future events occurring on <code>Variable</code> objects,
 * new calls to <code>propagate</code> method would be useless.
 * <br/>
 * <code>this</code> can be deactivated using the <code>setPassive</code>method.
 * It automatically informs <code>Constraint</code> observers of this new "state".
 * <p>
 * The developer of a propagator must respect some rules to create a efficient propagator:
 * <br/>- internal references to variables must be achieved referencing the <code>this.vars</code> after the call to super,
 * this prevents from wrong references when a variable occurs more than once in the scope (See {@link org.chocosolver.solver.constraints.nary.count.PropCount_AC} for instance).
 * <br/>- //to complete
 *
 * @author Xavier Lorca
 * @author Charles Prud'homme
 * @author Jean-Guillaume Fages
 * @version 0.01, june 2010
 * @see org.chocosolver.solver.variables.Variable
 * @see Constraint
 * @since 0.01
 * @param <V> type of variables involved in this propagator
 */
public abstract class Propagator<V extends Variable> implements ICause, Identity, Comparable<Propagator> {

    /**
     * Status of this propagator on creation.
     */
    private static final short NEW = 0;

    /**
     * Status of this propagagator when reified.
     */
    private static final short REIFIED = 1;

    /**
     * Status of the propagator when activated (ie, after initial propagation).
     */
    protected static final short ACTIVE = 2;

    /**
     * Status of the propagator when entailed.
     */
    private static final short PASSIVE = 3;

    /**
     * For debugging purpose only, set to true to use default explanation schema, false to fail
     */
    @SuppressWarnings("WeakerAccess")
    public static boolean DEFAULT_EXPL = true;

    /**
     * Set to true to output the name of the constraint that use the default explanation schema
     */
    @SuppressWarnings("WeakerAccess")
    public static boolean OUTPUT_DEFAULT_EXPL = false;

    /**
     * Unique ID of this propagator.
     */
    private final int ID;

    /**
     * Current status of this propagator.
     * In: {@link #NEW}, {@link #REIFIED}, {@link #ACTIVE} and {@link #PASSIVE}.
     */
    protected short state = NEW;

    /**
     * Backtrackable operations to maintain the status on backtrack.
     */
    protected IOperation[] operations;

    /**
     * On propagator passivation, should this propagator be swapped from active to passive in its
     * variables' propagators list.
     */
    private final boolean swapOnPassivate;

    /**
     * When a propagator is removed while being passivate with swap operation,
     * this variable ensures that no side-effects occurs on backtrack
     */
    private boolean alive = true;

    /**
     * Priority of this propagator.
     * Mix between arity and compexity.
     */
    protected final PropagatorPriority priority;

    /**
     * Set to <tt>true</tt> to indidates that this propagator reacts to fine event.
     * If set to <tt>false</tt>, the method {@link #propagate(int, int)} will never be called.
     */
    protected final boolean reactToFineEvt;

    /**
     * Encapsuling constraint.
     */
    protected Constraint constraint;

    /**
     * Reference to the model declaring this propagator.
     */
    protected final Model model;

    /**
     * List of variables this propagators deal with.
     * A variable can occur more than once, but it is considered then as n distinct variables.
     */
    protected V[] vars;

    /**
     * Index of this propagator within each variable's propagators.
     */
    private int[] vindices;

    ////////////////////////////////////////////////////////////////////////////////////////////////
    // FOR PROPAGATION PURPOSE
    ////////////////////////////////////////////////////////////////////////////////////////////////
    /**
     * True if this is scheduled for propagation
     */
    private boolean scheduled;

    /**
     * This set of events (modified variables) to propagate next time
     */
    private IntCircularQueue eventsets;

    /**
     * This set of events' mask to propagate next time
     */
    private int[] eventmasks;

    /**
     * Position of this in the propgation engine
     */
    private int position = -1;

    /**
     * A bi-int-consumer
     */
    private interface IntIntConsumer {

        void accept(int a, int b);
    }

    /**
     * Default action to do on fine event : nothing
     */
    private IntIntConsumer fineevt = (i, m) -> {
    };

    /**
     * Denotes the reifying variable when this propagator is reified, null otherwise.
     */
    private BoolVar reifVar;

    /**
     * Creates a new propagator to filter the domains of vars.
     * <p>
     * <br/>
     * To limit memory consumption, the array of variables is <b>referenced directly</b> (no clone).
     * This is the responsibility of the propagator's developer to take care of that point.
     *
     * @param vars            variables of the propagator. Their modification will trigger
     *                        filtering
     * @param priority        priority of this propagator (lowest priority propagators are called
     *                        first)
     * @param reactToFineEvt  indicates whether or not this propagator must be informed of every
     *                        variable modification, i.e. if it should be incremental or not
     * @param swapOnPassivate indicates if, on propagator passivation, the propagator should be
     *                        ignored in its variables' propagators list.
     */
    protected Propagator(V[] vars, PropagatorPriority priority, boolean reactToFineEvt, boolean swapOnPassivate) {
        assert vars != null && vars.length > 0 && vars[0] != null : "wrong variable set in propagator constructor";
        this.model = vars[0].getModel();
        this.reactToFineEvt = reactToFineEvt;
        this.priority = priority;
        // To avoid too much memory consumption, the array of variables is referenced directly, no clone anymore.
        // This is the responsibility of the propagator's developer to take care of that point.
        if (model.getSettings().cloneVariableArrayInPropagator()) {
            this.vars = vars.clone();
        } else {
            this.vars = vars;
        }
        this.vindices = new int[vars.length];
        Arrays.fill(vindices, -1);
        ID = model.nextId();
        this.swapOnPassivate = model.getSettings().swapOnPassivate() & swapOnPassivate;
        if (this.swapOnPassivate) {
            operations = new IOperation[3 + vars.length];
            for (int i = 0; i < vars.length; i++) {
                int i0 = i;
                operations[3 + i] = () -> {
                    if (alive) {
                        doSwap(i0);
                    }
                };
            }
        } else {
            operations = new IOperation[3];
        }
        operations[0] = () -> state = NEW;
        operations[1] = () -> state = REIFIED;
        operations[2] = () -> state = ACTIVE;
        // for propagation purpose
        eventmasks = new int[vars.length];
        if (reactToFineEvent()) {
            eventsets = new IntCircularQueue(vars.length);
            eventmasks = new int[vars.length];
            fineevt = (i, m) -> {
                if (eventmasks[i] == 0) {
                    eventsets.addLast(i);
                }
                eventmasks[i] |= m;
            };
        }
    }

    /**
     * Creates a new propagator to filter the domains of vars.
     * <p>
     * <br/>
     * To limit memory consumption, the array of variables is <b>referenced directly</b> (no clone).
     * This is the responsibility of the propagator's developer to take care of that point.
     *
     * @param vars           variables of the propagator. Their modification will trigger filtering
     * @param priority       priority of this propagator (lowest priority propagators are called
     *                       first)
     * @param reactToFineEvt indicates whether or not this propagator must be informed of every
     *                       variable modification, i.e. if it should be incremental or not
     */
    protected Propagator(V[] vars, PropagatorPriority priority, boolean reactToFineEvt) {
        this(vars, priority, reactToFineEvt, false);
    }

    /**
     * Creates a non-incremental propagator which does not react to fine events but simply calls a
     * coarse propagation any time a variable in vars has changed.
     * This propagator has a regular (linear) priority.
     *
     * @param vars variables of the propagator. Their modification will trigger filtering
     */
    @SafeVarargs
    protected Propagator(V... vars) {
        this(vars, LINEAR, false);
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    @SafeVarargs
    protected final void addVariable(V... nvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void linkVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void unlinkVariables() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void defineIn(Constraint c) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPropagationConditions(int vIdx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Call the main filtering algorithm to apply to the <code>Domain</code> of the <code>Variable</code> objects.
     * It considers the current state of this objects to remove some values from domains and/or instantiate some variables.
     * Calling this method is done from 2 (and only 2) steps:
     * <br/>- at the initial propagation step,
     * <br/>- when involved in a reified constraint.
     * <br/>
     * It should initialized the internal data structure and apply filtering algorithm from scratch.
     *
     * @param evtmask type of propagation event <code>this</code> must consider.
     * @throws org.chocosolver.solver.exception.ContradictionException when a contradiction occurs, like domain wipe out or other incoherencies.
     */
    public abstract void propagate(int evtmask) throws ContradictionException;

    public void propagate(int idxVarInProp, int mask) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void forcePropagate(PropagatorEventType evt) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActive() throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setActive0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReifiedTrue() throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReifiedSilent(BoolVar boolVar) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked" })
    public void setPassive() throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doSwap(int i0) {
        vindices[i0] = vars[i0].swapOnActivate(this, i0);
    }

    protected void forcePropagationOnBacktrack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check wether <code>this</code> is entailed according to the current state of its internal structure.
     * At least, should check the satisfaction of <code>this</code> (when all is instantiated).
     *
     * @return ESat.TRUE if entailed, ESat.FALSE if not entailed, ESat.UNDEFINED if unknown
     */
    public abstract ESat isEntailed();

    public boolean isCompletelyInstantiated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int arity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public int dynPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fails() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Propagator o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoolVar reifiedWith() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReified() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // ACCESSORS
    //***********************************************************************************
    @Override
    public int getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final V getVar(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final V[] getVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public int[] getVIndices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public int getVIndice(int idx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public void setVIndices(int idx, int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getNbVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Constraint getConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final PropagatorPriority getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStateLess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReifiedAndSilent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    public boolean isPassive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean reactToFineEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void explain(ExplanationForSignedClause explanation, ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void defaultExplain(Propagator prop, ExplanationForSignedClause explanation, @SuppressWarnings("unused") ValueSortedMap<IntVar> front, Implications ig, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forEachIntVar(Consumer<IntVar> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////
    // FOR PROPAGATION PURPOSE
    ////////////////////////////////////////////////////////////////////////////////////////////////
    public int getPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPosition(int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void unschedule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void schedule() {
        scheduled = true;
    }

    public final boolean isScheduled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int doSchedule(CircularQueue<Propagator>[] queues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doScheduleEvent(int pindice, int mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doFinePropagation() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void doFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
