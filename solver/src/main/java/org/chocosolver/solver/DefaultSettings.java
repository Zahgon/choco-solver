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

import org.chocosolver.memory.Except_0;
import org.chocosolver.memory.ICondition;
import org.chocosolver.solver.search.strategy.Search;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.util.ESat;
import java.io.InputStream;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

/**
 * A concrete implementation of Settings that enables to modify settings programmatically.
 *
 * <p> Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 14/12/2017.
 */
public class DefaultSettings implements Settings {

    /**
     * Default welcome message
     */
    private static final String DEFAULT_WELCOME_MESSAGE = "** Choco 4.10.3 (2020-07) : Constraint Programming Solver, Copyright (c) 2010-2020";

    private static final String DEFAULT_PREFIX = "TMP_";

    private String welcomeMessage = DEFAULT_WELCOME_MESSAGE;

    private Predicate<Solver> modelChecker = s -> !ESat.FALSE.equals(s.isSatisfied());

    private boolean enableViews = true;

    private int maxDomSizeForEnumerated = 32_768;

    private int minCardForSumDecomposition = 1024;

    private boolean enableTableSubstitution = true;

    private int maxTupleSizeForSubstitution = 10_000;

    private double MCRDecimalPrecision = 1e-4d;

    private boolean sortPropagatorActivationWRTPriority = true;

    private Function<Model, AbstractStrategy> defaultSearch = Search::defaultSearch;

    private ICondition environmentHistorySimulationCondition = new Except_0();

    private boolean warnUser = false;

    private boolean enableDecompositionOfBooleanSum = false;

    private IntPredicate enableIncrementalityOnBoolSum = i -> i > 10;

    private boolean cloneVariableArrayInPropagator = true;

    private boolean enableACOnTernarySum = false;

    private String defaultPrefix = DEFAULT_PREFIX;

    private boolean enableSAT = false;

    private boolean swapOnPassivate = false;

    private boolean checkDeclaredConstraints = true;

    private boolean printAllUndeclaredConstraints = false;

    private byte hybridEngine = 0b00;

    private int nbMaxLearnt = 100_000;

    private int maxLearntCardinlity = Integer.MAX_VALUE / 100;

    private float clauseReductionRatio = .5f;

    private int dominancePerimeter = 4;

    private boolean explainGlobalFailureInSum = true;

    private Function<Model, Solver> initSolver = Solver::new;

    public DefaultSettings() {
        // when assert is on, the assert properties is load
        assert loadAssert() : "Cannot load default properties";
    }

    protected String getPropertyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean loadAssert() {
        InputStream inStream = this.getClass().getClassLoader().getResourceAsStream(getPropertyName());
        try {
            this.load(inStream);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public String getWelcomeMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setWelcomeMessage(String welcomeMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean checkModel(Solver solver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setModelChecker(Predicate<Solver> modelChecker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean enableViews() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setEnableViews(boolean enableViews) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxDomSizeForEnumerated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setMaxDomSizeForEnumerated(int maxDomSizeForEnumerated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMinCardForSumDecomposition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setMinCardinalityForSumDecomposition(int defaultMinCardinalityForSumDecomposition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean enableTableSubstitution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setEnableTableSubstitution(boolean enableTableSubstitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxTupleSizeForSubstitution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getMCRDecimalPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setMCRDecimalPrecision(double precision) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setMaxTupleSizeForSubstitution(int maxTupleSizeForSubstitution) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean sortPropagatorActivationWRTPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setSortPropagatorActivationWRTPriority(boolean sortPropagatorActivationWRTPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AbstractStrategy makeDefaultSearch(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setDefaultSearch(Function<Model, AbstractStrategy> defaultSearch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ICondition getEnvironmentHistorySimulationCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setEnvironmentHistorySimulationCondition(ICondition environmentHistorySimulationCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean warnUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setWarnUser(boolean warnUser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean enableDecompositionOfBooleanSum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setEnableDecompositionOfBooleanSum(boolean enableDecompositionOfBooleanSum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean enableIncrementalityOnBoolSum(int nbvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setEnableIncrementalityOnBoolSum(IntPredicate enableIncrementalityOnBoolSum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean cloneVariableArrayInPropagator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setCloneVariableArrayInPropagator(boolean cloneVariableArrayInPropagator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean enableACOnTernarySum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setEnableACOnTernarySum(boolean enable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String defaultPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setDefaultPrefix(String defaultPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean enableSAT() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setEnableSAT(boolean enableSAT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean swapOnPassivate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setSwapOnPassivate(boolean swapOnPassivate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean checkDeclaredConstraints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setCheckDeclaredConstraints(boolean checkDeclaredConstraints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean printAllUndeclaredConstraints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setPrintAllUndeclaredConstraints(boolean printAllUndeclaredConstraints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Solver initSolver(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultSettings setInitSolver(Function<Model, Solver> initSolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte enableHybridizationOfPropagationEngine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setHybridizationOfPropagationEngine(byte hybrid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNbMaxLearntClauses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setNbMaxLearntClauses(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getRatioForClauseStoreReduction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setRatioForClauseStoreReduction(float f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxLearntClauseCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setMaxLearntClauseCardinality(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLearntClausesDominancePerimeter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings setLearntClausesDominancePerimeter(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean explainGlobalFailureInSum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings explainGlobalFailureInSum(boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
