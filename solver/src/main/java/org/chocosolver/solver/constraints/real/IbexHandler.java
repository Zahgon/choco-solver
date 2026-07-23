/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.real;

import gnu.trove.list.TDoubleList;
import gnu.trove.list.array.TDoubleArrayList;
import gnu.trove.map.hash.TObjectIntHashMap;
import org.chocosolver.solver.Cause;
import org.chocosolver.solver.ICause;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.RealVar;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.tools.VariableUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Pattern;
import static java.lang.Math.ceil;
import static java.lang.Math.floor;

/**
 * Utility class to build the right Ibex instance.
 *
 * The main idea is to delegate filtering of full real constraints and partially real constraints to
 * Ibex.
 *
 * Because Ibex does not support removing a contractor, this class makes up for this lack.
 *
 * Anytime a contractor has to be removed from Ibex, the instance is killed and recreated lazily.
 * <p> Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 29/09/2017.
 */
public class IbexHandler {

    private static final Pattern p1 = Pattern.compile("\\{_");

    /**
     * Ibex instances.
     */
    private Ibex ibex;

    /**
     * Store for each function declared, the index of the corresponding contractor in Ibex. Since
     * Ibex instance is lazily created, the mapping can be dynamically updated.
     */
    private TObjectIntHashMap<RealPropagator> ibexCtr = new TObjectIntHashMap<>(16, 0.5f, -1);

    /**
     * Store, for each function declared, indices of the associated variables.
     */
    private TObjectIntHashMap<Variable> ibexVar = new TObjectIntHashMap<>(16, 0.5f, -1);

    /**
     * List of all variables known by Ibex
     */
    private List<Variable> vars = new ArrayList<>();

    /**
     * Each boolean indicates whether a variable is integral or not.
     */
    private TDoubleList precisions = new TDoubleArrayList();

    /**
     * Each boolean indicates whether a variable is integral or not.
     */
    private double[] domains;

    /**
     * Indicates whether the constraint store changed
     */
    private boolean hasChanged = false;

    /**
     * Indicates whether the resolution status 0: not started, 1: started, 2: search over.
     */
    private byte startSolve = 0;

    /**
     * build Ibex instance.
     * Since Ibex' parser is not thread safe, this method is synchronized
     * @param ibex ibex instance to build.
     */
    private synchronized static void build(Ibex ibex) {
        if (!ibex.build()) {
            throw new SolverException("Malformed Ibex function");
        }
    }

    public void declare(RealPropagator prop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void remove(RealPropagator prop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void contract(RealPropagator prop) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // NOT TESTED: it has to deal with environment backup, like a move.
    private void start_solve() {
        startSolve = 0;
        Ibex mIbex = getIbexInstance();
        extractDomains();
        int result = mIbex.start_solve(domains);
        switch(result) {
            case // success, a solution was found
            Ibex.STARTED:
                break;
            case Ibex.DISCRETE_NOT_INSTANCIATED:
            case Ibex.NOT_BUILT:
            case Ibex.BAD_DOMAIN:
                throw new IllegalStateException("Ibex cannot initialize the solving, error #" + result + " is thrown");
        }
    }

    public boolean nextSolution(boolean reinit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void injectDomain() throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Ibex getIbexInstance() {
        if (hasChanged && ibex != null) {
            ibex.release();
            ibex = null;
        }
        if (ibex == null) {
            createInstance();
        }
        return ibex;
    }

    /**
     * Extract domains of all variables (required by Ibex)
     */
    private void extractDomains() {
        for (int i = 0; i < vars.size(); i++) {
            if (VariableUtils.isReal(vars.get(i))) {
                RealVar rvar = (RealVar) vars.get(i);
                domains[2 * i] = rvar.getLB();
                domains[2 * i + 1] = rvar.getUB();
            } else {
                IntVar ivar = (IntVar) vars.get(i);
                domains[2 * i] = ivar.getLB();
                domains[2 * i + 1] = ivar.getUB();
            }
        }
    }

    /**
     * Extract domains of all variables (required by Ibex)
     *
     * @param cause propagator that trigger the filtering
     * @throws ContradictionException in case of a failure
     */
    private void injectDomains(ICause cause) throws ContradictionException {
        for (int i = 0; i < vars.size(); i++) {
            if (VariableUtils.isReal(vars.get(i))) {
                RealVar rvar = (RealVar) vars.get(i);
                rvar.updateBounds(domains[2 * i], domains[2 * i + 1], cause);
            } else {
                IntVar ivar = (IntVar) vars.get(i);
                ivar.updateBounds((int) ceil(domains[2 * i]), (int) floor(domains[2 * i + 1]), cause);
            }
        }
    }

    /**
     * Compute the reification indicator of 'prop'
     *
     * @param prop propagator to filter
     * @return {@link Ibex#TRUE} if 'prop' is not reified or reified to 'true', {@link Ibex#FALSE}
     * if 'prop' is reified to 'false' or {@link Ibex#FALSE_OR_TRUE} if 'prop' reified to
     * 'undefined'
     */
    private int getReif(RealPropagator prop) {
        if (prop.reified == null) {
            return Ibex.TRUE;
        } else if (prop.reified.isInstantiated()) {
            return prop.reified.isInstantiatedTo(1) ? Ibex.TRUE : Ibex.FALSE;
        } else {
            return Ibex.FALSE_OR_TRUE;
        }
    }

    /**
     * Create the instance of Ibex
     */
    private synchronized void createInstance() {
        RealPropagator[] props = ibexCtr.keySet().stream().sorted(Comparator.comparingInt(Propagator::getId)).toArray(RealPropagator[]::new);
        // first pass to collect variable
        vars.clear();
        precisions.clear();
        ibexVar.clear();
        for (int i = 0; i < props.length; i++) {
            for (int j = 0; j < props[i].getNbVars() - (props[i].reified != null ? 1 : 0); j++) {
                Variable var = props[i].getVar(j);
                if (!ibexVar.contains(var)) {
                    ibexVar.put(var, vars.size());
                    vars.add(var);
                    precisions.add(VariableUtils.isReal(var) ? ((RealVar) var).getPrecision() : -1);
                }
            }
        }
        ibex = new Ibex(precisions.toArray());
        int k = 0;
        // first pass to modify functions wrt to variables
        for (int i = 0; i < props.length; i++) {
            String fct = props[i].functions;
            for (int j = 0; j < props[i].getNbVars() - (props[i].reified != null ? 1 : 0); j++) {
                fct = fct.replaceAll("\\{" + j + "\\}", "{_" + ibexVar.get(props[i].getVar(j)) + "}");
            }
            ibexCtr.put(props[i], k++);
            ibex.add_ctr(p1.matcher(fct).replaceAll("{"));
        }
        domains = new double[vars.size() * 2];
        hasChanged = false;
        // build is synchronized because Ibex parser is not thread safe
        IbexHandler.build(ibex);
    }

    @Override
    protected void finalize() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
