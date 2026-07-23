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

import gnu.trove.map.hash.TIntObjectHashMap;
import org.chocosolver.memory.EnvironmentBuilder;
import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.ConstraintsName;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.nary.clauses.ClauseBuilder;
import org.chocosolver.solver.constraints.nary.clauses.ClauseConstraint;
import org.chocosolver.solver.constraints.nary.cnf.PropFalse;
import org.chocosolver.solver.constraints.nary.cnf.PropTrue;
import org.chocosolver.solver.constraints.nary.cnf.SatConstraint;
import org.chocosolver.solver.constraints.nary.nogood.NogoodConstraint;
import org.chocosolver.solver.constraints.real.IbexHandler;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.objective.IObjectiveManager;
import org.chocosolver.solver.objective.ObjectiveFactory;
import org.chocosolver.solver.propagation.PropagationEngine;
import org.chocosolver.solver.variables.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * The <code>Model</code> is the header component of Constraint Programming.
 * It embeds the list of <code>Variable</code> (and their <code>Domain</code>), the <code>Constraint</code>'s network,
 * and a <code>IPropagationEngine</code> to pilot the propagation.<br/>
 * <code>Model</code> includes a <code>AbstractSearchLoop</code> to guide the search loop: applying decisions and propagating,
 * running backups and rollbacks and storing solutions.
 *
 * @author Xavier Lorca
 * @author Charles Prud'homme
 * @author Jean-Guillaume Fages
 * @author Arnaud Malapert
 * @version 0.01, june 2010
 * @see org.chocosolver.solver.variables.Variable
 * @see org.chocosolver.solver.constraints.Constraint
 * @since 0.01
 */
public class Model implements IModel {

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////// PRIVATE FIELDS /////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static boolean MAXIMIZE = true;

    public static boolean MINIMIZE = false;

    /**
     * Name of internal hook dedicated to store declared {@link org.chocosolver.solver.variables.Task}.
     */
    public static final String TASK_SET_HOOK_NAME = "H_TASKSET";

    public static final String MINISAT_HOOK_NAME = "H_MINISAT";

    public static final String NOGOODS_HOOK_NAME = "H_NOGOODS";

    public static final String CLAUSES_HOOK_NAME = "H_CLAUSES";

    public static final String CLAUSESBUILDER_HOOK_NAME = "H_CLAUSESBUILDER";

    public static final String IBEX_HOOK_NAME = "H_IBEX";

    /**
     * Settings to use with this solver
     */
    private final Settings settings;

    /**
     * A map to cache constants (considered as fixed variables)
     */
    private TIntObjectHashMap<IntVar> cachedConstants;

    /**
     * Variables of the model
     */
    private Variable[] vars;

    /**
     * Index of the last added variable
     */
    private int vIdx;

    /**
     * Store the number of declared {@link IntVar}, including {@link BoolVar}.
     */
    private int nbIntVar;

    /**
     * Store the number of declared {@link BoolVar}.
     */
    private int nbBoolVar;

    /**
     * Store the number of declared {@link SetVar}.
     */
    private int nbSetVar;

    /**
     * Store the number of declared {@link RealVar}.
     */
    private int nbRealVar;

    /**
     * Constraints of the model
     */
    private Constraint[] cstrs;

    /**
     * Index of the last added constraint
     */
    private int cIdx;

    /**
     * Environment, based of the search tree (trailing or copying)
     */
    private final IEnvironment environment;

    /**
     * Resolver of the model, controls propagation and search
     */
    private final Solver solver;

    /**
     * Variable to optimize, possibly null.
     */
    private Variable objective;

    /**
     * Precision to consider when optimizing a RealVariable
     */
    private double precision = 0.0001D;

    /**
     * Model name
     */
    private String name;

    /**
     * Stores this model's creation time -- in nanoseconds
     */
    private long creationTime;

    /**
     * Counter used to set ids to variables and propagators
     */
    private int id = 1;

    /**
     * Counter used to name variables created internally
     */
    private int nameId = 1;

    /**
     * Enable attaching hooks to a model.
     */
    private Map<String, Object> hooks;

    /**
     * Resolution policy (sat/min/max)
     */
    private ResolutionPolicy policy = ResolutionPolicy.SATISFACTION;

    /**
     * A seed for randomness
     */
    private long seed = 0L;

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////// CONSTRUCTORS ///////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /**
     * Creates a Model object to formulate a decision problem by declaring variables and posting constraints.
     * The model is named <code>name</code> and it uses a specific backtracking <code>environment</code>.
     *
     * @param environment a backtracking environment to allow search
     * @param name        The name of the model (for logging purpose)
     * @param settings settings to use
     */
    public Model(IEnvironment environment, String name, Settings settings) {
        this.name = name;
        this.vars = new Variable[32];
        this.vIdx = 0;
        this.cstrs = new Constraint[32];
        this.cIdx = 0;
        this.environment = environment;
        this.creationTime = System.nanoTime();
        this.cachedConstants = new TIntObjectHashMap<>(16, 1.5f, Integer.MAX_VALUE);
        this.objective = null;
        this.hooks = new HashMap<>();
        this.settings = settings;
        this.solver = settings.initSolver(this);
    }

    /**
     * Creates a Model object to formulate a decision problem by declaring variables and posting constraints.
     * The model is named <code>name</code> and it uses a specific backtracking <code>environment</code>.
     *
     * @param environment a backtracking environment to allow search
     * @param name        The name of the model (for logging purpose)
     */
    public Model(IEnvironment environment, String name) {
        this(environment, name, new DefaultSettings());
    }

    /**
     * Creates a Model object to formulate a decision problem by declaring variables and posting constraints.
     * The model is named <code>name</code> and it uses a specific backtracking <code>environment</code>.
     *
     * @param name        The name of the model (for logging purpose)
     * @param settings settings to use
     */
    public Model(String name, Settings settings) {
        this(new EnvironmentBuilder().fromFlat().build(), name, settings);
    }

    /**
     * Creates a Model object to formulate a decision problem by declaring variables and posting constraints.
     * The model is named <code>name</code> and uses the default (trailing) backtracking environment.
     *
     * @param name The name of the model (for logging purpose)
     * @see Model#Model(org.chocosolver.memory.IEnvironment, String, Settings)
     */
    public Model(String name) {
        this(new EnvironmentBuilder().fromFlat().build(), name, new DefaultSettings());
    }

    /**
     * Creates a Model object to formulate a decision problem by declaring variables and posting constraints.
     * The model is uses the default (trailing) backtracking environment.
     *
     * @param settings settings to use
     * @see Model#Model(org.chocosolver.memory.IEnvironment, String, Settings)
     */
    public Model(Settings settings) {
        this(new EnvironmentBuilder().fromFlat().build(), "Model-" + nextModelNum(), settings);
    }

    /**
     * Creates a Model object to formulate a decision problem by declaring variables and posting constraints.
     * The model uses the default (trailing) backtracking environment.
     *
     * @see Model#Model(String)
     */
    public Model() {
        this("Model-" + nextModelNum());
    }

    /**
     * For autonumbering anonymous models.
     */
    private static int modelInitNumber;

    /**
     * @return next model's number, for anonymous models.
     */
    private static synchronized int nextModelNum() {
        return modelInitNumber++;
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////// GETTERS ////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public long getCreationTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolutionPolicy getResolutionPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TIntObjectHashMap<IntVar> getCachedConstants() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Constraint trueConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Constraint falseConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Solver getSolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Variable[] getVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Variable getVar(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbIntVar(boolean includeBoolVar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntVar[] retrieveIntVars(boolean includeBoolVar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbBoolVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BoolVar[] retrieveBoolVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbSetVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetVar[] retrieveSetVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbRealVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RealVar[] retrieveRealVars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Constraint[] getCstrs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbCstrs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IEnvironment getEnvironment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Variable getObjective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getHook(String hookName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> getHooks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SatConstraint getMinisat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeMinisat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NogoodConstraint getNogoodStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeNogoodStore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClauseConstraint getClauseConstraint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClauseBuilder getClauseBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IbexHandler getIbexHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Settings getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////// SETTERS ////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SuppressWarnings("unchecked")
    public void setObjective(boolean maximize, Variable objective) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearObjective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrecision(double p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSeed(long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSeed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addHook(String hookName, Object hookObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeHook(String hookName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeAllHooks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////         RELATED TO VAR              ////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void associates(Variable variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unassociates(Variable variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nextId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nextNameId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////     RELATED TO CSTR DECLARATION     ////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    public void post(Constraint... cs) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add constraints to the model.
     *
     * @param permanent specify whether the constraints are added permanently (if set to true) or temporary (ie, should be removed on backtrack)
     * @param cs        list of constraints
     * @throws SolverException if a constraint is posted twice, posted although reified or reified twice.
     */
    private void _post(boolean permanent, Constraint... cs) throws SolverException {
        PropagationEngine engine = getSolver().getEngine();
        // check if the resolution already started -> if true, dynamic addition
        boolean dynAdd = engine.isInitialized();
        // then prepare storage of the constraints
        if (cIdx + cs.length >= cstrs.length) {
            int nsize = cstrs.length;
            while (cIdx + cs.length >= nsize) {
                nsize *= 3 / 2 + 1;
            }
            Constraint[] tmp = cstrs;
            cstrs = new Constraint[nsize];
            System.arraycopy(tmp, 0, cstrs, 0, cIdx);
        }
        // specific behavior for dynamic addition and/or reified constraints
        for (Constraint c : cs) {
            for (Propagator p : c.getPropagators()) {
                if (p.isPassive()) {
                    throw new SolverException("Try to add a constraint with a passive propagator");
                }
                p.getConstraint().checkNewStatus(Constraint.Status.POSTED);
                p.linkVariables();
            }
            if (dynAdd) {
                engine.dynamicAddition(permanent, c.getPropagators());
            }
            c.declareAs(Constraint.Status.POSTED, cIdx);
            cstrs[cIdx++] = c;
        }
    }

    public void postTemp(Constraint... cs) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unpost(Constraint... constraints) throws SolverException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //////////////////////////////////////////// RELATED TO I/O ////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //////////////////////////////////////////// RELATED TO MODELING FACTORIES /////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @Override
    public Model ref() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
