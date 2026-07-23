/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.propagation;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.solver.variables.events.PropagatorEventType;
import org.chocosolver.util.iterators.EvtScheduler;
import org.chocosolver.util.objects.queues.CircularQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

/**
 * This engine is priority-driven constraint-oriented seven queues engine.
 * <br/>On a call to {@code onVariableUpdate}, it stores the event generated and schedules the propagator in
 * one of the 7 queues wrt to its priority for future revision.
 * <p>
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 05/07/12
 */
public class PropagationEngine {

    @SuppressWarnings("WeakerAccess")
    public static boolean CHECK_SCOPE = false;

    /**
     * Mask to deal with emptiness (see {@link #notEmpty})
     */
    private static final int WORD_MASK = 0xffffffff;

    /**
     * The model declaring this engine
     */
    private final Model model;

    /**
     * The array of propagators to execute
     */
    private final List<Propagator> propagators;

    /**
     * To deal with propagators added dynamically
     */
    private final DynPropagators dynPropagators;

    /**
     * The main structure of this engine: seven circular queues,
     * each of them is dedicated to store propagator to execute wrt their priority.
     */
    private final CircularQueue<Propagator>[] pro_queue;

    private final CircularQueue<Variable> var_queue;

    private final CircularQueue<Propagator> awake_queue;

    /**
     * The last propagator executed
     */
    private Propagator lastProp;

    /**
     * One bit per queue: true if the queue is not empty.
     */
    private int notEmpty;

    /**
     * PropagatorEventType's mask for delayed propagation
     */
    private int delayedPropagationType;

    /**
     * Set to <tt>true</tt> once {@link #initialize()} has been called.
     */
    private boolean init;

    /**
     * When set to '0b00', this works as a constraint-oriented propagation engine;
     * when set to '0b01', this workds as an hybridization between variable and constraint oriented
     * propagation engine.
     * when set to '0b10', this workds as a variable- oriented propagation engine.
     */
    private final byte hybrid;

    /**
     * For dynamyc addition, avoid creating a new lambda at each call
     */
    private final Consumer<Propagator> consumer = new Consumer<Propagator>() {

        @Override
        public void accept(Propagator propagator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * A seven-queue propagation engine.
     * Each of the seven queues deals with on priority.
     * When a propagator needs to be executed, it is scheduled in the queue corresponding to its priority.
     * The lowest priority queue is emptied before one element of the second lowest queue is popped, etc.
     *
     * @param model the declaring model
     */
    public PropagationEngine(Model model) {
        this.model = model;
        //noinspection unchecked
        this.pro_queue = new CircularQueue[8];
        for (int i = 0; i < 8; i++) {
            pro_queue[i] = new CircularQueue<>(16);
        }
        this.var_queue = new CircularQueue<>(16);
        this.awake_queue = new CircularQueue<>(16);
        this.dynPropagators = new DynPropagators();
        this.propagators = new ArrayList<>();
        this.hybrid = model.getSettings().enableHybridizationOfPropagationEngine();
    }

    public void initialize() throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "NullableProblems" })
    public void propagate() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if some propagators were added or have to be propagated on backtrack
     * @throws ContradictionException if a propagation fails
     */
    private void activatePropagators() throws ContradictionException {
        // get current index
        int cw = model.getEnvironment().getWorldIndex();
        dynPropagators.descending(cw, consumer);
        while (!awake_queue.isEmpty()) {
            execute(awake_queue.pollFirst());
        }
    }

    public void execute(Propagator propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void manageModifications() {
        if (!var_queue.isEmpty()) {
            do {
                schedule(var_queue.pollFirst());
            } while (hybrid < 2 && !var_queue.isEmpty());
        }
    }

    private int nextNotEmpty() {
        if (notEmpty == 0)
            return -1;
        return Integer.numberOfTrailingZeros(notEmpty);
    }

    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onVariableUpdate(Variable variable, IEventType type, ICause cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void schedule(Variable variable) {
        int mask = variable.getMask();
        if (mask > 0) {
            ICause cause = variable.getCause();
            Propagator[] vpropagators = variable.getPropagators();
            int[] vindices = variable.getPIndices();
            Propagator prop;
            EvtScheduler si = variable.getEvtScheduler();
            //noinspection unchecked
            si.init(mask);
            while (si.hasNext()) {
                int p = variable.getDindex(si.next());
                int t = variable.getDindex(si.next());
                for (; p < t; p++) {
                    prop = vpropagators[p];
                    if (prop.isActive() && cause != prop) {
                        schedule(prop, vindices[p], mask);
                    }
                }
            }
        }
        variable.clearEvents();
    }

    public void schedule(Propagator prop, int pindice, int mask) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delayedPropagation(Propagator propagator, PropagatorEventType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void onPropagatorExecution(Propagator propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void desactivatePropagator(Propagator propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ignoreModifications() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dynamicAddition(boolean permanent, Propagator... ps) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateInvolvedVariables(Propagator p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void propagateOnBacktrack(Propagator propagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dynamicDeletion(Propagator... ps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void remove(Propagator propagator) {
        int idx = propagator.getPosition();
        if (idx > -1) {
            assert propagators.get(idx) == propagator : "Try to remove the wrong propagator";
            // todo: improve
            shift(idx);
            propagator.setPosition(-1);
            propagators.remove(propagators.size() - 1);
        }
    }

    private void shift(int from) {
        for (int i = from; i < propagators.size() - 1; i++) {
            propagators.set(i, propagators.get(i + 1));
            propagators.get(i).setPosition(i);
        }
    }

    private class DynPropagators {

        private Propagator[] elements;

        private int[] keys;

        private int size;

        DynPropagators() {
            elements = new Propagator[16];
            keys = new int[16];
            size = 0;
        }

        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void add(Propagator e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void ensureCapacity() {
            if (size >= elements.length - 1) {
                Propagator[] tmp = elements;
                elements = new Propagator[elements.length * 3 / 2];
                System.arraycopy(tmp, 0, elements, 0, size);
                int[] itmp = keys;
                keys = new int[elements.length];
                System.arraycopy(itmp, 0, keys, 0, size);
            }
        }

        void addOrUpdate(Propagator e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void remove(Propagator e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void removeAt(int p) {
            if (p < size - 1) {
                System.arraycopy(elements, p + 1, elements, p, size - p);
                System.arraycopy(keys, p + 1, keys, p, size - p);
            }
            elements[--size] = null;
            keys[size] = 0;
        }

        private int indexOf(Propagator e) {
            for (int i = 0; i < size; i++) {
                if (e.equals(elements[i])) {
                    return i;
                }
            }
            return -1;
        }

        void descending(int w, Consumer<Propagator> cons) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
