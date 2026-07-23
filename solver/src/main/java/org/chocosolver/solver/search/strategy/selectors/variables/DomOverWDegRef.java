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

import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.search.loop.monitors.IMonitorContradiction;
import org.chocosolver.solver.search.strategy.selectors.values.IntValueSelector;
import org.chocosolver.solver.variables.IntVar;
import java.util.HashMap;

/**
 * Implementation of refined DowOverWDeg.
 *
 * @author Charles Prud'homme
 * @implNote This is based on "Refining Constraint Weighting." Wattez et al. ICTAI 2019.
 * <a href="https://dblp.org/rec/conf/ictai/WattezLPT19">https://dblp.org/rec/conf/ictai/WattezLPT19</a>
 * @since 12/06/20
 */
@SuppressWarnings("rawtypes")
public class DomOverWDegRef extends AbstractCriterionBasedStrategy implements IMonitorContradiction {

    /**
     * Map (propagator - weight), where weight is the number of times the propagator fails.
     */
    protected HashMap<Integer, double[]> p2w;

    private final IncWeight incWeight;

    /**
     * Creates a DomOverWDegRef variable selector with "CACD" as weight incrementer.
     *
     * @param variables     decision variables
     * @param seed          seed for breaking ties randomly
     * @param valueSelector a value selector
     */
    public DomOverWDegRef(IntVar[] variables, long seed, IntValueSelector valueSelector) {
        this(variables, seed, valueSelector, "CACD");
    }

    /**
     * Creates a DomOverWDeg variable selector
     *
     * @param variables     decision variables
     * @param seed          seed for breaking ties randomly
     * @param valueSelector a value selector
     * @param incWeight     name of the weight incrementer to use (among: "ONE", "IA", "CA", "CD", "CACD")
     */
    public DomOverWDegRef(IntVar[] variables, long seed, IntValueSelector valueSelector, String incWeight) {
        super(variables, seed, valueSelector);
        Model model = variables[0].getModel();
        p2w = new HashMap<>(10);
        this.incWeight = IncWeight.valueOf(incWeight.toUpperCase());
    }

    @Override
    public boolean init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public void onContradiction(ContradictionException cex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected double weight(IntVar v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private enum IncWeight {

        ONE {

            @Override
            public int inc(Propagator p, IntVar x) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , IA {

            @Override
            public int inc(Propagator p, IntVar x) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , CA {

            Propagator p;

            int fv;

            @Override
            void clearCache() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int inc(Propagator p, IntVar x) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , CD {

            @Override
            public int inc(Propagator p, IntVar x) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , CACD {

            @Override
            void clearCache() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public int inc(Propagator p, IntVar x) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        abstract int inc(Propagator p, IntVar x);

        void clearCache() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
