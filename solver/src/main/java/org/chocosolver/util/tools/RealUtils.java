/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.tools;

import org.chocosolver.solver.expression.continuous.arithmetic.RealIntervalConstant;
import org.chocosolver.util.objects.RealInterval;

/**
 * Some tools for float computing.
 * Inspired from IAMath : interval.sourceforge.net
 * <br/>
 *
 * @author Charles Prud'homme
 * @author Guillaum Rochart
 * @since 23/01/2020
 */
public class RealUtils {

    private static final double ZERO = 0.0;

    private static final double NEG_ZER0 = 0.0 * -1.0;

    public static double nextFloat(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double prevFloat(double x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval add(RealInterval x, RealInterval y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval sub(RealInterval x, RealInterval y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval mul(RealInterval x, RealInterval y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval odiv(RealInterval x, RealInterval y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval odiv_wrt(RealInterval x, RealInterval y, RealInterval res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval firstHalf(RealInterval i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval secondHalf(RealInterval i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double iPower_lo(double x, int p) {
        // TODO : to check !
        // x >= 0 et p > 1 entier
        if (x == 0)
            return 0;
        if (x == 1)
            return 1;
        return prevFloat(Math.exp(prevFloat(p * prevFloat(Math.log(x)))));
    }

    private static double iPower_up(double x, int p) {
        if (x == 0)
            return 0;
        if (x == 1)
            return 1;
        return nextFloat(Math.exp(nextFloat(p * nextFloat(Math.log(x)))));
    }

    private static RealInterval evenIPower(RealInterval i, int p) {
        double inf, sup;
        if (i.getLB() >= 0.0) {
            if (i.getLB() == Double.POSITIVE_INFINITY) {
                inf = Double.POSITIVE_INFINITY;
                sup = Double.POSITIVE_INFINITY;
            } else {
                inf = iPower_lo(i.getLB(), p);
                if (i.getUB() == Double.POSITIVE_INFINITY) {
                    sup = Double.POSITIVE_INFINITY;
                } else {
                    sup = iPower_up(i.getUB(), p);
                }
            }
        } else if (i.getUB() <= 0.0) {
            if (i.getUB() == Double.NEGATIVE_INFINITY) {
                inf = Double.POSITIVE_INFINITY;
                sup = Double.POSITIVE_INFINITY;
            } else {
                inf = iPower_lo(-i.getUB(), p);
                if (i.getLB() == Double.NEGATIVE_INFINITY) {
                    sup = Double.POSITIVE_INFINITY;
                } else {
                    sup = iPower_up(-i.getLB(), p);
                }
            }
        } else {
            inf = 0;
            if (i.getLB() == Double.NEGATIVE_INFINITY || i.getUB() == Double.POSITIVE_INFINITY) {
                sup = Double.POSITIVE_INFINITY;
            } else {
                sup = Math.max(iPower_up(-i.getLB(), p), iPower_up(i.getUB(), p));
            }
        }
        return new RealIntervalConstant(inf, sup);
    }

    private static RealInterval oddIPower(RealInterval i, int p) {
        double inf, sup;
        if (i.getLB() >= 0.0) {
            if (i.getLB() == Double.POSITIVE_INFINITY) {
                inf = Double.POSITIVE_INFINITY;
                sup = Double.POSITIVE_INFINITY;
            } else {
                inf = iPower_lo(i.getLB(), p);
                if (i.getUB() == Double.POSITIVE_INFINITY) {
                    sup = Double.POSITIVE_INFINITY;
                } else {
                    sup = iPower_up(i.getUB(), p);
                }
            }
        } else if (i.getUB() <= 0.0) {
            if (i.getUB() == Double.NEGATIVE_INFINITY) {
                inf = Double.NEGATIVE_INFINITY;
                sup = Double.NEGATIVE_INFINITY;
            } else {
                sup = -iPower_lo(-i.getUB(), p);
                if (i.getLB() == Double.NEGATIVE_INFINITY) {
                    inf = Double.NEGATIVE_INFINITY;
                } else {
                    inf = -iPower_up(-i.getLB(), p);
                }
            }
        } else {
            if (i.getLB() == Double.NEGATIVE_INFINITY) {
                inf = Double.NEGATIVE_INFINITY;
            } else {
                inf = -iPower_up(-i.getLB(), p);
            }
            if (i.getUB() == Double.POSITIVE_INFINITY) {
                sup = Double.POSITIVE_INFINITY;
            } else {
                sup = iPower_up(i.getUB(), p);
            }
        }
        return new RealIntervalConstant(inf, sup);
    }

    public static RealInterval iPower(RealInterval i, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static double iRoot_lo(double x, int p) {
        // TODO : to check !!
        double d_lo = prevFloat(1.0 / (double) p);
        double d_hi = nextFloat(1.0 / (double) p);
        if (x == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        } else if (x == 0)
            return 0;
        else if (x == 1)
            return 1;
        else if (x < 1)
            return prevFloat(Math.exp(prevFloat(d_hi * prevFloat(Math.log(x)))));
        else
            return prevFloat(Math.exp(prevFloat(d_lo * prevFloat(Math.log(x)))));
    }

    private static double iRoot_up(double x, int p) {
        double d_lo = prevFloat(1.0 / (double) p);
        double d_hi = nextFloat(1.0 / (double) p);
        if (x == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        } else if (x == 0)
            return 0;
        else if (x == 1)
            return 1;
        else if (x < 1)
            return nextFloat(Math.exp(nextFloat(d_lo * nextFloat(Math.log(x)))));
        else
            return nextFloat(Math.exp(nextFloat(d_hi * nextFloat(Math.log(x)))));
    }

    private static RealInterval evenIRoot(RealInterval i, int p) {
        if (i.getUB() < 0) {
            System.err.println("Erreur !!");
        }
        double inf = i.getLB() < 0. ? 0. : iRoot_lo(i.getLB(), p);
        double sup = iRoot_up(i.getUB(), p);
        return new RealIntervalConstant(inf, sup);
    }

    private static RealInterval evenIRoot(RealInterval i, int p, RealInterval res) {
        if (i.getUB() < 0) {
            System.err.println("Erreur !!");
        }
        double inf, sup;
        if (i.getLB() < 0)
            inf = 0;
        else
            inf = iRoot_lo(i.getLB(), p);
        sup = iRoot_up(i.getUB(), p);
        if (res.getUB() < inf)
            return new RealIntervalConstant(-sup, -inf);
        else if (res.getLB() > sup)
            return new RealIntervalConstant(inf, sup);
        else
            return new RealIntervalConstant(-sup, sup);
    }

    private static RealInterval oddIRoot(RealInterval i, int p) {
        double inf, sup;
        if (i.getLB() >= 0) {
            inf = iRoot_lo(i.getLB(), p);
        } else {
            inf = -iRoot_up(-i.getLB(), p);
        }
        if (i.getUB() >= 0) {
            sup = iRoot_up(i.getUB(), p);
        } else {
            sup = -iRoot_lo(-i.getUB(), p);
        }
        return new RealIntervalConstant(inf, sup);
    }

    public static RealInterval iRoot(RealInterval i, int p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval iRoot(RealInterval i, int p, RealInterval res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static RealInterval sinRange(int a, int b) {
        switch(4 * a + b) {
            case 1:
                return new RealIntervalConstant(1.0, 1.0);
            case 2:
            case 13:
                return new RealIntervalConstant(0.0, 1.0);
            case 6:
            case 12:
                return new RealIntervalConstant(0.0, 0.0);
            case 7:
            case 8:
                return new RealIntervalConstant(-1.0, 0.0);
            case 11:
                return new RealIntervalConstant(-1.0, -1.0);
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static RealInterval cos(RealInterval i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval sin(RealInterval i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval asin_wrt(RealInterval i, RealInterval res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RealInterval acos_wrt(RealInterval i, RealInterval res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
