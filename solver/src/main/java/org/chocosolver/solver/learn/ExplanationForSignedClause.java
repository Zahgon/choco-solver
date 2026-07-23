/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.learn;

import org.chocosolver.solver.ICause;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Propagator;
import org.chocosolver.solver.constraints.nary.clauses.ClauseBuilder;
import org.chocosolver.solver.constraints.nary.clauses.ClauseStore;
import org.chocosolver.solver.constraints.nary.clauses.PropSignedClause;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.search.strategy.assignments.DecisionOperatorFactory;
import org.chocosolver.solver.search.strategy.decision.DecisionPath;
import org.chocosolver.solver.search.strategy.decision.IntDecision;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.events.IntEventType;
import org.chocosolver.util.PoolManager;
import org.chocosolver.util.objects.ValueSortedMap;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableSetUtils;
import java.util.HashMap;

/**
 * An implementation of {@link IExplanation} dedicated to learn signed clauses
 * <p>
 *
 * <p>
 * Project: choco-solver.
 *
 * @author Charles Prud'homme
 * @since 27/01/2017.
 */
public class ExplanationForSignedClause extends IExplanation {

    /**
     * Conflicting nodes
     */
    private ValueSortedMap<IntVar> front;

    /**
     * Literals that explains the conflict
     */
    private HashMap<IntVar, IntIterableRangeSet> literals;

    /**
     * The decision to refute (ie, point to jump to wrt the current decision path).
     * @implSpec 0 represents the ROOT node,
     * any value greater than the decision path is ignored,
     * otherwise it represents the decision to refute in the decision path.
     */
    private int assertLevel = 0;

    /**
     * The implication graph
     */
    private final Implications mIG;

    private PoolManager<IntIterableRangeSet> manager;

    public ExplanationForSignedClause(Implications ig) {
        front = new ValueSortedMap<>();
        literals = new HashMap<>();
        manager = new PoolManager<>();
        mIG = ig;
    }

    @Override
    public void extractConstraint(Model mModel, ClauseStore ngstore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void recycle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void learnSolution(DecisionPath path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void learnSignedClause(ContradictionException cex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initFront(ContradictionException cex) {
        mIG.collectNodesFromConflict(cex, front);
        // deal with global conflict
        if (cex.v == null) {
            if (Propagator.class.isAssignableFrom(cex.c.getClass())) {
                if (XParameters.PROOF) {
                    System.out.printf("\nCstr: %s\n", cex.c);
                    System.out.print("Pivot: none\n");
                }
                explain(cex.c, -1);
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }

    private void loop() {
        int current;
        do {
            current = front.pollLastValue();
            mIG.predecessorsOf(current, front);
            if (XParameters.PROOF) {
                System.out.printf("\nCstr: %s\n", mIG.getCauseAt(current));
                System.out.printf("Pivot: %s = %s\n", mIG.getIntVarAt(current).getName(), mIG.getDomainAt(current));
            }
            explain(mIG.getCauseAt(current), current);
            if (XParameters.PROOF) {
                System.out.printf("Expl: %s\n-----", literals);
            }
            // filter irrelevant nodes
            relax();
        } while (!stop());
    }

    private void explain(ICause cause, int p) {
        if (p == -1 || XParameters.DEFAULT_X && Propagator.class.isAssignableFrom(cause.getClass()) && !PropSignedClause.class.isAssignableFrom(cause.getClass()) && !ClauseStore.SignedClause.class.isAssignableFrom(cause.getClass())) {
            Propagator<IntVar> propagator = (Propagator<IntVar>) cause;
            Propagator.defaultExplain(propagator, this, front, mIG, p);
        } else {
            cause.explain(this, front, mIG, p);
        }
        // check reification
        checkReification(cause, p);
    }

    private void checkReification(ICause cause, int p) {
        if (Propagator.class.isAssignableFrom(cause.getClass())) {
            Propagator<IntVar> propagator = (Propagator<IntVar>) cause;
            if (propagator.isReified()) {
                BoolVar b = propagator.reifiedWith();
                assert !propagator.isReifiedAndSilent();
                mIG.findPredecessor(front, b, p == -1 ? mIG.size() : p);
                if (b.isInstantiated()) {
                    IntIterableRangeSet set = getFreeSet();
                    set.add(1 - b.getValue());
                    if (XParameters.FINE_PROOF)
                        System.out.print("Reif: ");
                    addLiteral(b, set, false);
                } else {
                    throw new UnsupportedOperationException("Oh nooo!");
                }
            }
        }
    }

    private void relax() {
        int l, k = -1;
        while (!front.isEmpty() && (l = front.getLastValue()) != k) {
            // remove variable in 'front' but not in literals
            // achieved lazily by only evaluating the right-most one
            if (!literals.containsKey(mIG.getIntVarAt(l))) {
                front.pollLastValue();
            } else {
                int p = mIG.getPredecessorOf(l);
                // todo improve
                // go left as long as the right-most variable in 'front' contradicts 'literals'
                if (p < l && /* to avoid going "before" root */
                !IntIterableSetUtils.intersect(literals.get(mIG.getIntVarAt(l)), mIG.getDomainAt(p))) {
                    front.replace(mIG.getIntVarAt(l), p);
                }
            }
            k = l;
        }
    }

    /**
     * Estimate if conflict analysis can stop:
     * <ul>
     * <li>the rightmost node in conflict is a decision</li>
     * <li>or it is above the first decision</li>
     * </ul>
     * @return <i>true</i> if the conflict analysis can stop
     */
    private boolean stop() {
        int max;
        if (front.isEmpty() || IntEventType.VOID.getMask() == mIG.getEventMaskAt(max = front.getLastValue()) || mIG.getDecisionLevelAt(max) == 1) {
            if (XParameters.PROOF)
                System.out.print("\nbacktrack to ROOT\n-----");
            assertLevel = mIG.getIntVarAt(0).getModel().getSolver().getDecisionPath().getDecision(0).getPosition();
        } else /*// check UIP
              // WARNING: the following code does not work. It cannot be applied stricto-senso from SAT
              // Since a variable may have been modified more than once in a decision level, unlike SAT
            {
            int prev = front.getLowerValue(max);
            int dl = mIG.getDecisionLevelAt(max);
            if (prev == -1 || mIG.getDecisionLevelAt(prev) != dl) {
                // find backtrack point
                while (max > 0 && !IntDecision.class.isAssignableFrom(mIG.getCauseAt(max).getClass())) {
                    max--;
                }
                //assert mIG.getDecisionLevelAt(max) != dl;
                assert IntDecision.class.isAssignableFrom(mIG.getCauseAt(max).getClass());
                if (PROOF)
                    System.out.printf("\nbacktrack to %s\n-----", mIG.getCauseAt(max));
                if (ASSERT_NO_LEFT_BRANCH && !((IntDecision) mIG.getCauseAt(max)).hasNext()) {
                    throw new SolverException("Weak explanation found. Try to backjump to :" + mIG.getCauseAt(max) + "\n" + literals);
                }
                assertLevel = ((IntDecision) mIG.getCauseAt(max)).getPosition();
            }
            /*/
        if (IntDecision.class.isAssignableFrom(mIG.getCauseAt(max).getClass())) {
            if (XParameters.PROOF)
                System.out.printf("\nbacktrack to %s\n-----", mIG.getCauseAt(max));
            if (XParameters.ASSERT_NO_LEFT_BRANCH && !((IntDecision) mIG.getCauseAt(max)).hasNext()) {
                throw new SolverException("Weak explanation found. Try to backjump to :" + mIG.getCauseAt(max) + "\n" + literals);
            }
            assertLevel = ((IntDecision) mIG.getCauseAt(max)).getPosition();
            //*/
        }
        return assertLevel != Integer.MAX_VALUE;
    }

    public void addLiteral(IntVar var, IntIterableRangeSet dom, boolean pivot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addLiteralInternal(IntVar var, IntIterableRangeSet dom, boolean pivot) {
        IntIterableRangeSet rset = literals.get(var);
        if (rset == null) {
            if (dom.size() > 0) {
                if (XParameters.FINE_PROOF)
                    System.out.printf("%s: %s\n", var.getName(), dom);
                literals.put(var, dom);
            } else {
                if (XParameters.FINE_PROOF)
                    System.out.printf("%s: %s -- skip\n", var.getName(), dom);
                returnSet(dom);
            }
        } else {
            if (pivot) {
                if (XParameters.FINE_PROOF)
                    System.out.printf("%s: %s ∩ %s", var.getName(), rset, dom);
                IntIterableSetUtils.intersectionOf(rset, dom);
                if (XParameters.FINE_PROOF)
                    System.out.printf(" = %s", rset);
            } else {
                if (XParameters.FINE_PROOF)
                    System.out.printf("%s: %s ∪ %s", var.getName(), rset, dom);
                IntIterableSetUtils.unionOf(rset, dom);
                if (XParameters.FINE_PROOF)
                    System.out.printf(" = %s", rset);
            }
            if (rset.size() == 0) {
                assert !var.isBool() || rset.contains(0) || !rset.contains(1);
                if (XParameters.FINE_PROOF)
                    System.out.print(" -- remove");
                literals.remove(var);
                front.remove(var);
                returnSet(rset);
            }
            if (XParameters.FINE_PROOF)
                System.out.print("\n");
            returnSet(dom);
        }
    }

    public int getCardinality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAssertingLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getFreeSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getFreeSet(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getFreeSet(int a, int b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void returnSet(IntIterableRangeSet set) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getSet(int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getSet(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getComplementSet(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntIterableRangeSet getRootSet(IntVar var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ValueSortedMap<IntVar> getFront() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HashMap<IntVar, IntIterableRangeSet> getLiterals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
