/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver;

import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.learn.AbstractEventObserver;
import org.chocosolver.solver.objective.IBoundsManager;
import org.chocosolver.solver.objective.IObjectiveManager;
import org.chocosolver.solver.objective.ObjectiveFactory;
import org.chocosolver.solver.propagation.PropagationEngine;
import org.chocosolver.solver.search.SearchState;
import org.chocosolver.solver.search.limits.ICounter;
import org.chocosolver.solver.search.loop.Reporting;
import org.chocosolver.solver.search.loop.learn.Learn;
import org.chocosolver.solver.search.loop.learn.LearnNothing;
import org.chocosolver.solver.search.loop.monitors.ISearchMonitor;
import org.chocosolver.solver.search.loop.monitors.SearchMonitorList;
import org.chocosolver.solver.search.loop.move.Move;
import org.chocosolver.solver.search.loop.move.MoveBinaryDFS;
import org.chocosolver.solver.search.loop.move.MoveSeq;
import org.chocosolver.solver.search.loop.propagate.Propagate;
import org.chocosolver.solver.search.loop.propagate.PropagateBasic;
import org.chocosolver.solver.search.measure.IMeasures;
import org.chocosolver.solver.search.measure.MeasuresRecorder;
import org.chocosolver.solver.search.strategy.Search;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.decision.DecisionPath;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.trace.IOutputFactory;
import org.chocosolver.solver.variables.Task;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.ESat;
import org.chocosolver.util.criteria.Criterion;
import java.io.PrintStream;
import java.util.*;
import static org.chocosolver.solver.Solver.Action.*;
import static org.chocosolver.solver.constraints.Constraint.Status.FREE;
import static org.chocosolver.util.ESat.*;

/**
 * This class is inspired from :
 * <cite>
 * Inspired from "Unifying search algorithms for CSP" N. Jussien and O. Lhomme, Technical report 02-3-INFO, EMN
 * </cite>
 * <p>
 * It declares a search loop made of three components:
 * <ul>
 * <li>
 * Propagate: it aims at propagating information throughout the constraint network when a decision is made,
 * </li>
 * <li>
 * Learn: it aims at ensuring that the search mechanism will avoid (as much as possible) to get back to states that have been explored and proved to be solution-less,
 * </li>
 * <li>
 * Move: aims at, unlike other ones, not pruning the search space but rather exploring it.
 * </li>
 * <p>
 * </ul>
 * <p>
 * Created by cprudhom on 01/09/15.
 * Project: choco.
 * @author Charles Prud'homme
 * @since 01/09/15.
 */
public class Solver implements ISolver, IMeasures, IOutputFactory {

    /**
     * Define the possible actions of SearchLoop
     */
    public enum Action {

        /**
         * Initialization step
         */
        initialize,
        /**
         * propagation step
         */
        propagate,
        /**
         * fixpoint step
         */
        fixpoint,
        /**
         * extension step
         */
        extend,
        /**
         * validation step
         */
        validate,
        /**
         * reparation step
         */
        repair
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////    PRIVATE FIELDS     //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /**
     * The standard output stream (default: System.out)
     */
    private transient PrintStream out = System.out;

    /**
     * The standard error stream (default: System.err)
     */
    private transient PrintStream err = System.err;

    /**
     * The propagate component of this search loop
     */
    protected Propagate P;

    /**
     * The learning component of this search loop
     */
    protected Learn L;

    /**
     * The moving component of this search loop
     */
    protected Move M;

    /**
     * The declaring model
     */
    protected Model mModel;

    /**
     * The objective manager declare
     */
    @SuppressWarnings("WeakerAccess")
    protected IObjectiveManager objectivemanager;

    /**
     * The next action to execute in the search <u>loop</u>
     */
    protected Action action;

    /**
     * The measure recorder to keep up to date
     */
    @SuppressWarnings("WeakerAccess")
    protected MeasuresRecorder mMeasures;

    /**
     * The current decision
     */
    @SuppressWarnings("WeakerAccess")
    protected DecisionPath dpath;

    /**
     * Index of the initial world, before initialization.
     * May be different from 0 if some external backups have been made.
     */
    private int rootWorldIndex = 0;

    /**
     * Index of the world where the search starts, after initialization.
     */
    private int searchWorldIndex = 0;

    /**
     * List of stopping criteria.
     * When at least one is satisfied, the search loop ends.
     */
    protected List<Criterion> criteria;

    /**
     * Indicates if the default search loop is in use (set to <tt>true</tt> in that case).
     */
    private boolean defaultSearch = false;

    /**
     * Indicates if a complementary search strategy should be added (set to <tt>true</tt> in that case).
     */
    private boolean completeSearch = false;

    /**
     * An events observer
     */
    private AbstractEventObserver eventObserver;

    /**
     * List of search monitors attached to this search loop
     */
    @SuppressWarnings("WeakerAccess")
    protected SearchMonitorList searchMonitors;

    /**
     * The propagation engine to use
     */
    protected PropagationEngine engine;

    /**
     * Internal unique contradiction exception, used on propagation failures
     */
    protected final ContradictionException exception;

    /**
     * Problem feasbility:
     * - UNDEFINED if unknown,
     * - TRUE if satisfiable,
     * - FALSE if unsatisfiable
     */
    protected ESat feasible = ESat.UNDEFINED;

    /**
     * Counter that indicates how many world should be rolled back when backtracking
     */
    private int jumpTo;

    /**
     * Set to <tt>true</tt> to stop the search loop *
     */
    protected boolean stop;

    /**
     * Set to <tt>true</tt> when no more reparation can be achieved, ie entire search tree explored.
     */
    private boolean canBeRepaired = true;

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////      CONSTRUCTOR      //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /**
     * Create a resolver based for the model <i>aModel</i>.
     *
     * @param aModel the target model
     */
    protected Solver(Model aModel) {
        mModel = aModel;
        engine = new PropagationEngine(mModel);
        exception = new ContradictionException();
        eventObserver = AbstractEventObserver.SILENT_OBSERVER;
        objectivemanager = ObjectiveFactory.SAT();
        dpath = new DecisionPath(aModel.getEnvironment());
        action = initialize;
        mMeasures = new MeasuresRecorder(mModel.getName());
        criteria = new ArrayList<>();
        mMeasures.setSearchState(SearchState.NEW);
        mMeasures.setBoundsManager(objectivemanager);
        searchMonitors = new SearchMonitorList();
        setMove(new MoveBinaryDFS());
        setPropagate(new PropagateBasic());
        setNoLearning();
    }

    public void throwsException(ICause c, Variable v, String s) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ContradictionException getContradictionException() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////     SEARCH LOOP       //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public boolean solve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    public boolean searchLoop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////      MAIN METHODS     //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    protected boolean initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void propagate(boolean left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void fixpoint() {
        try {
            mMeasures.incFixpointCount();
            objectivemanager.postDynamicCut();
            engine.propagate();
            action = propagate;
        } catch (ContradictionException ce) {
            engine.flush();
            //            mMeasures.incFailCount();
            jumpTo = 1;
            action = repair;
            searchMonitors.onContradiction(ce);
        }
    }

    protected void extend() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void repair() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search loop validate phase
     * @return <code>true</code> if a solution is found
     */
    private boolean validate() {
        if (!getModel().getSettings().checkModel(this)) {
            throw new SolverException("The current solution does not satisfy the checker." + "Either (a) the search strategy is not complete or " + "(b) the model is not constrained enough or " + "(c) a constraint's checker (\"isSatisfied()\") is not correct or " + "(d) some constraints' filtering algorithm (\"propagate(...)\") is not correct.\n" + Reporting.fullReport(mModel));
        }
        feasible = TRUE;
        mMeasures.incSolutionCount();
        if (mModel.getResolutionPolicy() == ResolutionPolicy.SATISFACTION && mMeasures.getSolutionCount() == 1) {
            mMeasures.updateTimeToBestSolution();
        } else if (mModel.getResolutionPolicy() != ResolutionPolicy.SATISFACTION) {
            boolean bestSolutionHasBeenUpdated = objectivemanager.updateBestSolution();
            if (bestSolutionHasBeenUpdated) {
                mMeasures.updateTimeToBestSolution();
            }
        }
        searchMonitors.onSolution();
        jumpTo = 1;
        action = repair;
        return true;
    }

    /**
     * Close the search:
     * - set satisfaction
     * - update statistics
     */
    private void closeSearch() {
        if (mMeasures.getSearchState() == SearchState.RUNNING) {
            mMeasures.setSearchState(SearchState.TERMINATED);
        }
        feasible = FALSE;
        if (mMeasures.getSolutionCount() > 0) {
            feasible = TRUE;
            if (objectivemanager.isOptimization()) {
                mMeasures.setObjectiveOptimal(!isStopCriterionMet());
            }
        } else if (isStopCriterionMet()) {
            mMeasures.setObjectiveOptimal(false);
            feasible = UNDEFINED;
        }
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void hardReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void propagate() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void restart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the state of the root node (after the initial propagation)
     * Has an immediate effect
     */
    private void restoreRootNode() {
        IEnvironment environment = mModel.getEnvironment();
        while (environment.getWorldIndex() > searchWorldIndex) {
            getMeasures().incBackTrackCount();
            environment.worldPop();
        }
        dpath.synchronize();
    }

    public boolean moveForward(Decision decision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean moveBackward() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////        GETTERS        //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Learn getLearner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Move getMove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Propagate getPropagate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IEnvironment getEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DecisionPath getDecisionPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <V extends Variable> AbstractStrategy<V> getSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <V extends Variable> IObjectiveManager<V> getObjectiveManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDefaultSearchUsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSearchCompleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    public boolean hasEndedUnexpectedly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStopCriterionMet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSearchWorldIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MeasuresRecorder getMeasures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractEventObserver getEventObserver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropagationEngine getEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ESat isFeasible() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ESat isSatisfied() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getJumpTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLearnOff() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////        SETTERS        //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void setLearner(Learn l) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMove(Move... m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPropagate(Propagate p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setObjectiveManager(IObjectiveManager om) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSearch(AbstractStrategy... strategies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEventObserver(AbstractEventObserver explainer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEngine(PropagationEngine propagationEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    public void makeCompleteStrategy(boolean isComplete) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addStopCriterion(Criterion... criterion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeStopCriterion(Criterion... criterion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    public void removeAllStopCriteria() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SearchMonitorList getSearchMonitors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void plugMonitor(ISearchMonitor sm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unplugMonitor(ISearchMonitor sm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("WeakerAccess")
    public void unplugAllSearchMonitors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJumpTo(int jto) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////       FACTORY         //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public Solver ref() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////       MEASURES        //////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public String getModelName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getTimeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimeCountInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getTimeToBestSolutionInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getReadingTimeCountInNanoSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getReadingTimeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNodeCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getBackTrackCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getBackjumpCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getFailCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getFixpointCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRestartCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSolutionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getDecisionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getMaxDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCurrentDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasObjective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isObjectiveOptimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Number getBestSolutionValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SearchState getSearchState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IBoundsManager getBoundsManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////       OUTPUT        ////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public void setOut(PrintStream printStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrintStream getOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setErr(PrintStream printStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PrintStream getErr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
