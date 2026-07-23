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

import org.chocosolver.memory.IStateDouble;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.search.loop.monitors.IMonitorContradiction;
import org.chocosolver.solver.search.loop.monitors.IMonitorDownBranch;
import org.chocosolver.solver.search.strategy.decision.Decision;
import org.chocosolver.solver.search.strategy.selectors.values.IntValueSelector;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.iterators.DisposableValueIterator;
import org.chocosolver.util.objects.IntList;
import java.util.Random;
import static org.chocosolver.util.tools.VariableUtils.searchSpaceSize;

/**
 * Implementation of the search described in:
 * "Impact-Based Search Strategies for Constraint Programming",
 * Philippe Refalo, CP2004.
 * <br/>
 * <p/>
 * Impacts of variables are first computed on initialisation, (only 3 values are tested for bounded variables);
 * Ties are broken randomly.
 *
 * @author Charles Prud'homme
 * @since 21/09/12
 */
public class ImpactBased extends AbstractStrategy<IntVar> implements IMonitorDownBranch, IMonitorContradiction, ICause {

    /**
     * The way value is selected for a given variable
     */
    private IntValueSelector valueSelector = new ImpactValueSelector();

    // aging parameter
    private final int aging;

    // impact per labeling
    private double[][] Ilabel;

    // initial lower bound of each variable
    private int[] offsets;

    // domains are divided into at most 2^s subdomains
    private int split;

    private IStateDouble searchSpaceSize;

    private int currentVar = -1, currentVal = -1;

    private IntList bests = new IntList();

    //  a random object to break ties
    private Random random;

    private int nodeImpact;

    private Model model;

    private boolean initOnly;

    // does the assignment leads to a failure
    private boolean asgntFailed;

    // does the learning pahse leads to a failure
    private boolean learnsAndFails;

    // a time limit for init()
    private long initTimeLimit = Integer.MAX_VALUE;

    // a time limit for init()
    private long reevalTimeLimit = Integer.MAX_VALUE;

    private int idx = 0;

    /**
     * Create an Impact-based search strategy with Node Impact strategy.
     * <p/>
     * <b>"Impact-Based Search Strategies for Constraint Programming",
     * Philippe Refalo, CP2004.</b>
     *
     * @param ivariables    variables of the problem (should be integers)
     * @param valueSelector a value selector. When set to null, the internal one based on impacts will be used.
     * @param alpha         aging parameter
     * @param split         split parameter for subdomains computation
     * @param nodeImpact    force update of impacts every <code>nodeImpact</code> nodes. Set value to 0 to avoid using it.
     * @param seed          a seed for random
     * @param initOnly      only apply the initialisation phase, do not update impact thereafter
     */
    public ImpactBased(IntVar[] ivariables, IntValueSelector valueSelector, int alpha, int split, int nodeImpact, long seed, boolean initOnly) {
        //TODO: node impacts
        super(ivariables);
        if (valueSelector != null) {
            this.valueSelector = valueSelector;
        }
        this.model = ivariables[0].getModel();
        this.aging = alpha;
        this.split = (int) Math.pow(2, split);
        this.searchSpaceSize = model.getEnvironment().makeFloat(1D);
        random = new Random(seed);
        this.nodeImpact = nodeImpact;
        this.initOnly = initOnly;
    }

    public ImpactBased(IntVar[] vars, int i, int i1, int i2, long seed, boolean initOnly) {
        this(vars, null, 2, 512, 2048, 0, initOnly);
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
    public boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onContradiction(ContradictionException cex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterDownBranch(boolean left) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute the impact of a <b>variable</b>
     *
     * @param idx index of the variable
     * @return the impact of the variable idx
     */
    private double computeImpact(int idx) {
        IntVar var = vars[idx];
        if (var.hasEnumeratedDomain()) {
            int of = offsets[idx];
            DisposableValueIterator it = var.getValueIterator(true);
            double impact = 0.0;
            while (it.hasNext()) {
                int val = it.next();
                impact += Ilabel[idx][val - of];
            }
            it.dispose();
            return impact - var.getDomainSize();
        } else {
            return Ilabel[idx][0] - var.getDomainSize();
        }
    }

    /**
     * Compute the impact of an <b>assignment</b>
     *
     * @param v      the variable
     * @param a      the value
     * @param before search space size before the assignment
     * @return the impact I(v = a)
     */
    private double computeImpact(IntVar v, int a, double before) {
        model.getEnvironment().worldPush();
        double after;
        try {
            v.instantiateTo(a, this);
            model.getSolver().getEngine().propagate();
            after = searchSpaceSize(vars);
            return 1.0d - (after / before);
        } catch (ContradictionException e) {
            model.getSolver().getEngine().flush();
            model.getEnvironment().worldPop();
            model.getEnvironment().worldPush();
            // if the value leads to fail, then the value can be removed from the domain
            try {
                v.removeValue(a, this);
                model.getSolver().getEngine().propagate();
            } catch (ContradictionException ex) {
                learnsAndFails = true;
                model.getSolver().getEngine().flush();
            }
            return 1.0d;
        } finally {
            model.getEnvironment().worldPop();
        }
    }

    /**
     * Compute the impact of an <b>assignment</b>
     *
     * @param v      the variable
     * @param a      the value
     * @param before search space size before the assignment
     * @return the impact I(v = a)
     */
    private double computeImpactB(IntVar v, int a, int b, double before) {
        model.getEnvironment().worldPush();
        double after;
        try {
            v.updateBounds(a, b, this);
            model.getSolver().getEngine().propagate();
            after = searchSpaceSize(vars);
            return 1.0d - (after / before);
        } catch (ContradictionException e) {
            model.getSolver().getEngine().flush();
            model.getEnvironment().worldPop();
            model.getEnvironment().worldPush();
            // if the value leads to fail, then the value can be removed from the domain
            try {
                v.removeInterval(a, b, this);
                model.getSolver().getEngine().propagate();
            } catch (ContradictionException ex) {
                learnsAndFails = true;
                model.getSolver().getEngine().flush();
            }
            return 1.0d;
        } finally {
            model.getEnvironment().worldPop();
        }
    }

    /**
     * Update the impact of an assignment I(v=a)
     *
     * @param nImpact new impact
     * @param varIdx  index of the variable
     * @param valIdx  index of the value
     */
    private void updateImpact(double nImpact, int varIdx, int valIdx) {
        valIdx = Ilabel[varIdx].length > 1 ? valIdx - offsets[varIdx] : 0;
        double impact = Ilabel[varIdx][valIdx] * (aging - 1);
        impact += nImpact;
        impact /= aging;
        assert !Double.isNaN(impact);
        Ilabel[varIdx][valIdx] = impact;
    }

    private void reevaluateImpact() {
        if (!initOnly && nodeImpact > 0 && model.getSolver().getNodeCount() % nodeImpact == 0) {
            //            System.out.printf("[r] ...");
            long tl = System.currentTimeMillis() + this.reevalTimeLimit;
            double before = searchSpaceSize.get();
            learnsAndFails = false;
            for (; idx < vars.length; idx++) {
                IntVar v = vars[idx];
                int dsz = v.getDomainSize();
                if (System.currentTimeMillis() > tl) {
                    //                    System.out.printf(".. %.2f%%\n", (i * 100D /  vars.length));
                    if (learnsAndFails) {
                        learnsAndFails = false;
                    }
                    return;
                }
                if (!v.isInstantiated()) {
                    // if the variable is not instantiated
                    if (v.hasEnumeratedDomain()) {
                        if (v.getDomainSize() < split) {
                            // try each value
                            DisposableValueIterator it = v.getValueIterator(true);
                            while (it.hasNext()) {
                                int a = it.next();
                                double im = computeImpact(v, a, before);
                                assert !Double.isNaN(im);
                                updateImpact(im, idx, a);
                            }
                            it.dispose();
                        } else {
                            // estimate per subdomains
                            int size = dsz / split;
                            int a, b;
                            DisposableValueIterator it = v.getValueIterator(true);
                            while (it.hasNext()) {
                                int step = 0;
                                a = b = it.next();
                                while (step < size && it.hasNext()) {
                                    b = it.next();
                                    step++;
                                }
                                double im = computeImpactB(v, a, b, before);
                                for (int j = a; j <= b; j++) {
                                    updateImpact(im, idx, j);
                                }
                            }
                            it.dispose();
                        }
                    } else {
                        // A. choose 3 values in the domain to have an estimation of the impact
                        double i1 = computeImpact(v, v.getLB(), before);
                        double i2 = computeImpact(v, v.getUB(), before);
                        double i3 = computeImpact(v, (v.getLB() + v.getUB()) / 2, before);
                        double im = (i1 + i2 + i3) / 3d;
                        assert !Double.isNaN(im);
                        updateImpact(im, idx, 0);
                    }
                }
            }
            if (idx == vars.length) {
                idx = 0;
            }
            if (learnsAndFails) {
                learnsAndFails = false;
            }
            //            System.out.printf(".. 100%%\n");
        }
    }

    private class ImpactValueSelector implements IntValueSelector {

        @Override
        public int selectValue(IntVar var) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
