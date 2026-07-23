/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy;

import org.chocosolver.cutoffseq.GeometricalCutoffStrategy;
import org.chocosolver.cutoffseq.LubyCutoffStrategy;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.ResolutionPolicy;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.objective.ObjectiveStrategy;
import org.chocosolver.solver.objective.OptimizationPolicy;
import org.chocosolver.solver.search.restart.MonotonicRestartStrategy;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperator;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperatorFactory;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.decision.IbexDecision;
import org.chocosolver.solver.search.strategy.selectors.values.*;
import org.chocosolver.solver.search.strategy.selectors.variables.*;
import org.chocosolver.solver.search.strategy.strategy.*;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.SetVar;
import org.chocosolver.solver.variables.Variable;
import java.util.ArrayList;
import java.util.List;

public class Search {

    // ************************************************************************************
    // GENERIC PATTERNS
    // ************************************************************************************
    public static <V extends Variable> AbstractStrategy<V> lastConflict(AbstractStrategy<V> formerSearch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> bestBound(AbstractStrategy<IntVar> formerSearch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V extends Variable> AbstractStrategy<V> lastConflict(AbstractStrategy<V> formerSearch, int k) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V extends Variable> AbstractStrategy<V> conflictOrderingSearch(AbstractStrategy<V> formerSearch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy greedySearch(AbstractStrategy search) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy sequencer(AbstractStrategy... searches) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ************************************************************************************
    // SETVAR STRATEGIES
    // ************************************************************************************
    public static SetStrategy setVarSearch(VariableSelector<SetVar> varS, SetValueSelector valS, boolean enforceFirst, SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SetStrategy setVarSearch(SetVar... sets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ************************************************************************************
    // REALVAR STRATEGIES
    // ************************************************************************************
    public static RealStrategy realVarSearch(VariableSelector<RealVar> varS, RealValueSelector valS, double epsilon, boolean leftFirst, RealVar... rvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealStrategy realVarSearch(double epsilon, RealVar... reals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealStrategy realVarSearch(VariableSelector<RealVar> varS, RealValueSelector valS, boolean leftFirst, RealVar... rvars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealStrategy realVarSearch(RealVar... reals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ************************************************************************************
    // INTVAR STRATEGIES
    // ************************************************************************************
    public static IntStrategy intVarSearch(VariableSelector<IntVar> varSelector, IntValueSelector valSelector, DecisionOperator<IntVar> decisionOperator, IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntStrategy intVarSearch(VariableSelector<IntVar> varSelector, IntValueSelector valSelector, IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> intVarSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> domOverWDegSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> domOverWDegRefSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> activityBasedSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> conflictHistorySearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntStrategy randomSearch(IntVar[] vars, long seed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy<IntVar> objectiveStrategy(IntVar objective, OptimizationPolicy optPolicy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ************************************************************************************
    // SOME EXAMPLES OF STRATEGIES YOU CAN BUILD
    // ************************************************************************************
    public static IntStrategy inputOrderLBSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntStrategy inputOrderUBSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntStrategy minDomLBSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntStrategy minDomUBSearch(IntVar... vars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ************************************************************************************
    // DEFAULT STRATEGY (COMPLETE)
    // ************************************************************************************
    public static AbstractStrategy defaultSearch(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AbstractStrategy ibexSolving(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enum for commonly used variable selectors.
     *
     * <p>To declare a variable selector to be part of a search strategy,
     * use the following code:
     * <pre>
     *     {@code
     *     AbstractStrategy<IntVar> strat = Search.VarH.CHS.make(solver, vars, Search.VarH.MIN, true);
     *     solver.setSearch(strat);
     * </pre>
     */
    public enum VarH {

        /**
         * To select variables according Activity-based Search.
         * {@code valueSelector} parameter is ignored.
         *
         * @see ActivityBased
         */
        ABS {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables according to {@link #ABS}
         * Values can be selected with another heuristic.
         *
         * @see ActivityBased
         */
        ACTIVITY {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables according to Conflict History-based Search.
         *
         * @see ConflictHistorySearch
         */
        CHS {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables according to the size of their current domain.
         *
         * @see FirstFail
         */
        DOM {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables to constraint weighting.
         *
         * @see DomOverWDeg
         */
        DOMWDEG {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables to refined constraint weighting.
         *
         * @see DomOverWDegRef
         */
        DOMWDEGR {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select {@link Search#defaultSearch(Model)}
         */
        DEFAULT {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables according to Impact-based Search.
         * {@code valueSelector} parameter is ignored.
         *
         * @see ImpactBased
         */
        IBS {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables according to Impact-based Search.
         * Values can be selected with another heuristic.
         *
         * @see ImpactBased
         */
        IMPACT {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables according to their order in {@code vars}.
         */
        INPUT {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select variables randomly.
         */
        RAND {

            @Override
            public AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        /**
         * Declare the search strategy based on parameters
         *
         * @param solver        target solver
         * @param vars          array of integer variables
         * @param valueSelector the value selector enum
         * @param last          set to {@code true} to use {@link IntDomainLast} meta value strategy.
         * @return a search strategy on {@code IntVar[]}
         */
        public abstract AbstractStrategy<IntVar> make(Solver solver, IntVar[] vars, Search.ValH valueSelector, boolean last);
    }

    /**
     * Enum for commonly used value selectors.
     *
     * <p>To declare a value selector to be part of a search strategy,
     * use the following code:
     * <pre>
     *     {@code
     *     AbstractStrategy<IntVar> strat = Search.VarH.CHS.declare(solver, vars, Search.VarH.MIN, true);
     *     solver.setSearch(strat);
     * </pre>
     */
    public enum ValH {

        /**
         * To select the best value according to the best objective bound.
         *
         * @see IntDomainBest
         */
        BEST {

            @Override
            public IntValueSelector make(Solver solver, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Return {@link #BEST}.
         */
        DEFAULT {

            @Override
            public IntValueSelector make(Solver solver, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select the maximal value in the current domain of the selected variable.
         *
         * @see IntDomainMax
         */
        MAX {

            @Override
            public IntValueSelector make(Solver solver, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select the median value in the current domain of the selected variable.
         *
         * @see IntDomainMedian
         */
        MED {

            @Override
            public IntValueSelector make(Solver solver, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select the minimal value in the current domain of the selected variable.
         *
         * @see IntDomainMin
         */
        MIN {

            @Override
            public IntValueSelector make(Solver solver, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To select values randomly.
         *
         * @see IntDomainRandom
         */
        RAND {

            @Override
            public IntValueSelector make(Solver solver, boolean last) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        /**
         * Build the value selector
         *
         * @param solver solver to use in
         * @param last   set to {@code true} to use meta value selector based on last solution found.
         * @return a value selector
         */
        public abstract IntValueSelector make(Solver solver, boolean last);

        IntValueSelector last(Solver solver, IntValueSelector selector, boolean last) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Enum for commonly used value restarting policies.
     *
     * <p>To declare a value selector to be part of a search strategy,
     * use the following code:
     * <pre>
     *     {@code
     *     Search.Restarts.LUBY.declare(solver, 50, 5000);
     * </pre>
     */
    public enum Restarts {

        /**
         * Define no restart strategy.
         *
         * @apiNote Does not remove or erase previously defined restart policy
         */
        NONE {

            @Override
            public void declare(Solver solver, int cutoff, double factor, int offset) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To use a monotonic restart strategy.
         * <p>This policy will restart every {@code cutoff} failures, until {@code offset} restarts occur.
         *
         * @implNote {@code factor} is ignored.
         * @see MonotonicRestartStrategy
         */
        MONOTONIC {

            @Override
            public void declare(Solver solver, int cutoff, double factor, int offset) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To use a Luby restart strategy.
         *
         * @implNote {@code factor} is ignored.
         * @see LubyCutoffStrategy
         */
        LUBY {

            @Override
            public void declare(Solver solver, int cutoff, double factor, int offset) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * To use a geometric restart strategy.
         *
         * @see GeometricalCutoffStrategy
         */
        GEOMETRIC {

            @Override
            public void declare(Solver solver, int cutoff, double factor, int offset) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        public abstract void declare(Solver solver, int cutoff, double factor, int offset);
    }
}
