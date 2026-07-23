/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.strategy.selectors.variables;

import gnu.trove.list.TIntList;
import gnu.trove.list.array.TIntArrayList;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.search.limits.FailCounter;
import org.chocosolver.solver.search.loop.monitors.IMonitorDownBranch;
import org.chocosolver.solver.search.loop.monitors.IMonitorRestart;
import org.chocosolver.solver.search.loop.move.Move;
import org.chocosolver.solver.search.loop.move.MoveRestart;
import org.chocosolver.solver.search.restart.MonotonicRestartStrategy;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperatorFactory;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.selectors.values.IntValueSelector;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.IVariableMonitor;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IEventType;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.objects.ArrayVal;
import org.chocosolver.util.objects.IVal;
import org.chocosolver.util.objects.IntMap;
import org.chocosolver.util.objects.MapVal;
import java.util.BitSet;
import java.util.Comparator;
import java.util.Random;
import static java.lang.Integer.MAX_VALUE;

/**
 * Implementation of the search described in:
 * "Activity-Based Search for Black-Box Constraint Propagramming Solver",
 * Laurent Michel and Pascal Van Hentenryck, CPAIOR12.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 07/06/12
 */
public class ActivityBased extends AbstractStrategy<IntVar> implements IMonitorDownBranch, IMonitorRestart, IVariableMonitor<IntVar>, Comparator<IntVar> {

    /*, VariableSelector<IntVar>*/
    private static final double ONE = 1.0f;

    private static final double[] distribution = new double[] { // two-sided 95%
    999.99d, // 1...5
    12.706f, // 1...5
    4.303f, // 1...5
    3.182f, // 1...5
    2.776f, // 1...5
    2.571f, // 6...10
    2.447f, // 6...10
    2.365f, // 6...10
    2.306f, // 6...10
    2.262f, // 6...10
    2.228f, // 10...15
    2.201f, // 10...15
    2.179f, // 10...15
    2.160f, // 10...15
    2.145f, // 10...15
    2.131f, // 16...20
    2.120f, // 16...20
    2.110f, // 16...20
    2.101f, // 16...20
    2.093f, // 16...20
    2.086f, // 21...25
    2.080f, // 21...25
    2.074f, // 21...25
    2.069f, // 21...25
    2.064f, // 21...25
    2.060f, // 26...30
    2.056f, // 26...30
    2.052f, // 26...30
    2.048f, // 26...30
    2.045f, // 26...30
    2.042f, // 31...35
    2.040f, // 31...35
    2.037f, // 31...35
    2.035f, // 31...35
    2.032f, // 31...35
    2.030f, // 36...40
    2.028f, // 36...40
    2.026f, // 36...40
    2.024f, // 36...40
    2.023f, // 36...40
    2.021f, // 60, 80, 100, 120, 140
    2.000f, // 60, 80, 100, 120, 140
    1.990f, // 60, 80, 100, 120, 140
    1.984f, // 60, 80, 100, 120, 140
    1.980f, // 60, 80, 100, 120, 140
    1.977f, // 160, 180, 200, 250, inf
    1.975f, // 160, 180, 200, 250, inf
    1.973f, // 160, 180, 200, 250, inf
    1.972f, // 160, 180, 200, 250, inf
    1.969f, // 160, 180, 200, 250, inf
    1.960f };

    private static double distribution(int n) {
        if (n <= 0) {
            throw new UnsupportedOperationException();
        } else if (n < 41) {
            return distribution[n - 1];
        } else if (n < 61) {
            return distribution[40];
        } else if (n < 81) {
            return distribution[41];
        } else if (n < 101) {
            return distribution[42];
        } else if (n < 121) {
            return distribution[43];
        } else if (n < 141) {
            return distribution[44];
        } else if (n < 161) {
            return distribution[45];
        } else if (n < 181) {
            return distribution[46];
        } else if (n < 201) {
            return distribution[47];
        } else if (n < 251) {
            return distribution[48];
        } else {
            return distribution[49];
        }
    }

    //////////////////////////////
    //////////////////////////////
    //////////////////////////////
    private final Model model;

    private IntValueSelector valueSelector = new ActivityValueSelector();

    private final IntMap v2i;

    private final IntVar[] vars;

    // activity of all variables
    private final double[] A;

    // the mean -- maintained incrementally
    private final double[] mA;

    // the variance -- maintained incrementally -- std dev = sqrt(sA/path-1)
    private final double[] sA;

    // activity of each value of all variables
    private final IVal[] vAct;

    // store affected variables
    private final BitSet affected;

    // g for aging, d for interval size estimation
    private final double g, d;

    // forget parameter
    private final int a;

    // is this still in a sampling phase
    private boolean sampling;

    // probing size
    private int nb_probes;

    // CPRU: add this to force sampling phase
    private int samplingIterationForced;

    //  a random object for the sampling phase
    private Random random;

    private int currentVar = -1, currentVal = -1;

    private TIntList bests = new TIntArrayList();

    private boolean restartAfterEachFail = true;

    private Move rfMove;

    public ActivityBased(final Model model, IntVar[] vars, IntValueSelector valueSelector, double g, double d, int a, int samplingIterationForced, long seed) {
        super(vars);
        this.model = model;
        this.vars = vars;
        if (valueSelector != null) {
            this.valueSelector = valueSelector;
        }
        A = new double[vars.length];
        mA = new double[vars.length];
        sA = new double[vars.length];
        vAct = new IVal[vars.length];
        affected = new BitSet(vars.length);
        this.v2i = new IntMap(vars.length);
        assert g >= 0.0f && g <= 1.0f;
        this.g = g;
        assert d >= 0.0f && d <= 1.0f;
        this.d = d;
        assert a > 0;
        this.a = a;
        sampling = true;
        random = new Random(seed);
        nb_probes = 0;
        this.samplingIterationForced = samplingIterationForced;
        //        idx_large = 0; // start the first variable
        model.getSolver().setRestartOnSolutions();
        //        init(vars);
    }

    public ActivityBased(IntVar[] vars) {
        this(vars[0].getModel(), vars, null, 0.999d, 0.2d, 8, 1, 0);
    }

    @Override
    public boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Decision<IntVar> computeDecision(IntVar variable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Decision<IntVar> getDecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(IntVar o1, IntVar o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getActivity(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onUpdate(IntVar var, IEventType evt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeDownBranch(boolean left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterDownBranch(boolean left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeRestart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterRestart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void removeRFMove() {
        Solver sl = model.getSolver();
        Move m = sl.getMove();
        if (rfMove != null) {
            if (m == rfMove) {
                sl.setMove(rfMove.getChildMoves().get(0));
            } else {
                while (m.getChildMoves() != null && m.getChildMoves().get(0) != rfMove) {
                    m = m.getChildMoves().get(0);
                }
                if (m.getChildMoves() != rfMove) {
                    m.setChildMoves(rfMove.getChildMoves());
                }
            }
        }
    }

    /**
     * Return true if the interval is small enough
     *
     * @param idx idx of the variable to check
     * @return true if the confidence interval is small enough, false otherwise
     */
    private boolean checkInterval(int idx) {
        if (!vars[idx].isInstantiated()) {
            double stdev = Math.sqrt(sA[idx] / (nb_probes - 1));
            double a = distribution(nb_probes) * stdev / Math.sqrt(nb_probes);
            //            logger.debug("m: {}, v: {}, et: {} => {}", new Object[]{mA[idx], sA[idx], stdev, (a / mA[idx])});
            return (a / mA[idx]) < d;
        }
        return true;
    }

    private class ActivityValueSelector implements IntValueSelector {

        @Override
        public int selectValue(IntVar variable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
