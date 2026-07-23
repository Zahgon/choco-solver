/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.clauses;

import gnu.trove.map.hash.TIntObjectHashMap;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.learn.XParameters;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.view.BoolNotView;
import org.chocosolver.solver.variables.view.EqView;
import org.chocosolver.solver.variables.view.LeqView;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils;
import org.chocosolver.util.tools.VariableUtils;
import java.util.*;

/**
 * A signed clause builder
 *
 * <p> Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 12/10/2016.
 */
public class ClauseBuilder {

    /**
     * When the nogood is true (based on variables declared domain)
     */
    private static short ALWAYSTRUE = 0b10;

    /**
     * * When the nogood is unknown
     */
    private static short UNKNOWN = 0b01;

    /**
     * When the nogood is false (based on variables declared domain)
     */
    private static short FALSE = 0b00;

    /**
     * Sets of variables
     */
    private Set<IntVar> vars;

    /**
     * Sets of forbidden values
     */
    private final TIntObjectHashMap<IntIterableRangeSet> sets;

    /**
     * Status of the nogood to build
     */
    private short status = FALSE;

    /**
     * Initial state of the variables
     */
    private final TIntObjectHashMap<IntIterableRangeSet> initialDomains;

    /**
     * Nogood builder, to ease declaration of nogoods
     *
     * @param mModel model to declare the nogoods in
     */
    public ClauseBuilder(Model mModel) {
        vars = new HashSet<>();
        sets = new TIntObjectHashMap<>();
        initialDomains = new TIntObjectHashMap<>();
        Arrays.stream(mModel.retrieveIntVars(true)).forEach(v -> initialDomains.put(v.getId(), IntIterableSetUtils.extract(v)));
    }

    public ClauseBuilder put(IntVar var, IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getInitialDomain(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void buildNogood(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void eliminateViews() {
        Stack<IntVar> keys = vars.stream().filter(VariableUtils::isView).collect(Stack<IntVar>::new, Stack::push, Vector::addAll);
        while (!keys.isEmpty()) {
            IntVar v = keys.pop();
            if (v instanceof EqView) {
                eliminateEqView((EqView) v, keys);
            } else if (v instanceof LeqView) {
                eliminateLeqView((LeqView) v, keys);
            } else if (v instanceof BoolNotView) {
                eliminateNotView((BoolNotView) v, keys);
            }
        }
    }

    private void eliminateEqView(EqView ev, Stack<IntVar> keys) {
        IntIterableRangeSet set = sets.get(ev.getId());
        assert set.size() == 1;
        assert set.min() >= 0 && set.max() <= 1;
        IntVar vv = ev.getVariable();
        if (set.min() == 1) {
            if (vars.contains(vv)) {
                sets.get(vv.getId()).add(ev.cste);
            } else {
                put(vv, new IntIterableRangeSet(ev.cste));
                if (VariableUtils.isView(vv)) {
                    keys.push(vv);
                }
            }
        } else if (set.min() == 0) {
            IntIterableRangeSet es = initialDomains.get(vv.getId()).duplicate();
            es.remove(ev.cste);
            if (vars.contains(vv)) {
                sets.get(vv.getId()).addAll(es);
            } else {
                put(vv, es);
                if (VariableUtils.isView(vv)) {
                    keys.push(vv);
                }
            }
        }
        set.clear();
    }

    private void eliminateLeqView(LeqView lv, Stack<IntVar> keys) {
        IntIterableRangeSet set = sets.get(lv.getId());
        assert set.size() == 1;
        assert set.min() >= 0 && set.max() <= 1;
        IntVar vv = lv.getVariable();
        IntIterableRangeSet root = initialDomains.get(vv.getId()).duplicate();
        if (set.min() == 1) {
            root.retainBetween(IntIterableRangeSet.MIN, lv.cste);
        } else if (set.min() == 0) {
            root.removeBetween(IntIterableRangeSet.MIN, lv.cste);
        }
        if (vars.contains(vv)) {
            sets.get(vv.getId()).addAll(root);
        } else {
            put(vv, root);
            if (VariableUtils.isView(vv)) {
                keys.push(vv);
            }
        }
        set.clear();
    }

    private void eliminateNotView(BoolNotView nv, Stack<IntVar> keys) {
        IntIterableRangeSet set = sets.get(nv.getId());
        BoolVar vv = nv.not();
        assert set.size() == 1;
        int value = set.min();
        if (vars.contains(vv)) {
            sets.get(vv.getId()).add(1 - value);
        } else {
            put(vv, new IntIterableRangeSet(1 - value));
            if (VariableUtils.isView(vv)) {
                keys.push(vv);
            }
        }
        set.clear();
    }
}
