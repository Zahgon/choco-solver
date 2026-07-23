/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.cnf;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.BoolVar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/**
 * A tool box to convert logical expressions into CNF.
 * <br/>
 *
 * @author Charles Prud'homme, Xavier Lorca
 * @since 23 nov. 2010
 */
public class LogicTreeToolBox {

    /**
     * This class is a factory, no need to create it.
     */
    protected LogicTreeToolBox() {
    }

    public static ILogical toCNF(LogOp logOp, Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void expandNot(LogOp n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void merge(LogOp.Operator op, LogOp n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("ConstantConditions")
    public static LogOp developOr(LogOp n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogOp distribute(LogOp n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the array of {@link BoolVar} from <code>node</code>
     * @param node a logical expression
     * @return the array of {@link BoolVar} from <code>node</code>
     */
    private static BoolVar[] extract(ILogical node) {
        if (node.isLit()) {
            return new BoolVar[] { (BoolVar) node };
        } else {
            return ((LogOp) node).flattenBoolVar();
        }
    }

    public static ILogical simplify(ILogical t, Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ILogical simplifySingleton(ILogical l, Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reorder <code>l</code> in order to eliminate duplicates
     * @param t the logical expression to order and reduce
     * @return reordered logical expression
     */
    private static ILogical orderAndReduce(ILogical t) {
        if (t.isLit())
            return t;
        LogOp n = (LogOp) t;
        ILogical[] children = n.getChildren();
        for (int i = 0; i < children.length; i++) {
            if (!children[i].isLit()) {
                Arrays.sort(((LogOp) children[i]).getChildren(), LogicTreeToolBox::sameLogical);
            }
        }
        Arrays.sort(children, LogicTreeToolBox::sameLogical);
        int i = 0;
        int k = children.length - 1;
        while (i < k) {
            if (sameLogical(children[i], children[i + 1]) == 0) {
                System.arraycopy(children, i + 1, children, i, children.length - i - 1);
                k--;
            } else {
                i++;
            }
        }
        if (k == 0) {
            return children[0];
        } else {
            return new LogOp(n.operator, n.type, Arrays.copyOf(children, k + 1));
        }
    }

    /**
     * Sort a logical expression wrt to NOT
     * @param logOp logical expression to sort
     */
    private static void sort(LogOp logOp) {
        Arrays.sort(logOp.getChildren(), (o1, o2) -> {
            if (o1.isNot() == o2.isNot()) {
                return 0;
            } else if (o2.isNot()) {
                return -1;
            }
            return 1;
        });
    }

    private static int sameLogical(ILogical o1, ILogical o2) {
        if (o1.isLit()) {
            if (o2.isLit()) {
                return sameLit(o1, o2);
            } else {
                return -1;
            }
        } else {
            if (o2.isLit()) {
                return 1;
            } else {
                LogOp l1 = (LogOp) o1;
                LogOp l2 = (LogOp) o2;
                return sameChild(l1, l2);
            }
        }
    }

    private static int sameLit(ILogical o1, ILogical o2) {
        int diff = ((BoolVar) o1).getId() - ((BoolVar) o2).getId();
        if (diff == 0) {
            if (o1.isNot() == o2.isNot()) {
                return 0;
            } else if (o2.isNot()) {
                return -1;
            }
            return 1;
        } else {
            return diff;
        }
    }

    private static int sameChild(LogOp l1, LogOp l2) {
        if (l1.getNbChildren() == l2.getNbChildren()) {
            // assume l1 and l2 are already sorted
            int i = 0;
            int same = 0;
            ILogical ll1, ll2;
            while (i < l1.getNbChildren() && same == 0) {
                ll1 = l1.getChildren()[i];
                ll2 = l2.getChildren()[i];
                assert ll1.isLit();
                assert ll2.isLit();
                same = sameLit(ll1, ll2);
                i++;
            }
            return same;
        } else {
            return l1.getNbChildren() - l2.getNbChildren();
        }
    }
}
