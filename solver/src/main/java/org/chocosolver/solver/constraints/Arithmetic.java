/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.binary.*;
import org.chocosolver.solver.constraints.unary.PropEqualXC;
import org.chocosolver.solver.constraints.unary.PropGreaterOrEqualXC;
import org.chocosolver.solver.constraints.unary.PropLessOrEqualXC;
import org.chocosolver.solver.constraints.unary.PropNotEqualXC;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.solver.variables.IntVar;

/**
 * A constraint dedicated to arithmetic operations.
 * <br/>
 * There are three available definitions:
 * <li>
 * <ul>VAR op CSTE,</ul>
 * <ul>VAR op VAR,</ul>
 * <ul>VAR op VAR op CSTE</ul>
 * </li>
 * where VAR is a variable, CSTE a constant and op is an operator among {"=", "!=","<", ">", "<=, ">="} or{"+", "-"}.
 *
 * @author Charles Prud'homme
 * @since 21/06/12
 */
public class Arithmetic extends Constraint {

    // operators.
    private final Operator op1, op2;

    // required visibility to allow exportation
    protected final int cste;

    private final IntVar[] vars;

    private static boolean isOperation(Operator operator) {
        return operator.equals(Operator.PL) || operator.equals(Operator.MN);
    }

    // for JSON
    @SuppressWarnings("WeakerAccess")
    protected Arithmetic(String name, IntVar[] vars, Operator op1, Operator op2, int cste, Propagator prop) {
        super(name, prop);
        this.vars = vars;
        this.op1 = op1;
        this.op2 = op2;
        this.cste = cste;
    }

    Arithmetic(IntVar var, Operator op, int cste) {
        this(ConstraintsName.ARITHM, new IntVar[] { var }, op, Operator.NONE, cste, createProp(var, op, cste));
    }

    private static Propagator createProp(IntVar var, Operator op, int cste) {
        switch(op) {
            case // X = C
            EQ:
                return new PropEqualXC(var, cste);
            case // X =/= C
            NQ:
                return new PropNotEqualXC(var, cste);
            case // X >= C
            GE:
                return new PropGreaterOrEqualXC(var, cste);
            case // X > C -->  X >= C + 1
            GT:
                return new PropGreaterOrEqualXC(var, cste + 1);
            case // X <= C
            LE:
                return new PropLessOrEqualXC(var, cste);
            case // X < C --> X <= C - 1
            LT:
                return new PropLessOrEqualXC(var, cste - 1);
            default:
                throw new SolverException("Incorrect formula; operator should be one of those:{=, !=, >=, >, <=, <}");
        }
    }

    Arithmetic(IntVar var1, Operator op, IntVar var2) {
        this(ConstraintsName.ARITHM, new IntVar[] { var1, var2 }, op, Operator.PL, 0, createProp(var1, op, var2));
    }

    private static Propagator createProp(IntVar var1, Operator op, IntVar var2) {
        switch(op) {
            case // X = Y
            EQ:
                return new PropEqualX_Y(var1, var2);
            case // X =/= Y
            NQ:
                return new PropNotEqualX_Y(var1, var2);
            case //  X >= Y
            GE:
                return new PropGreaterOrEqualX_Y(new IntVar[] { var1, var2 });
            case //  X > Y --> X >= Y + 1
            GT:
                return new PropGreaterOrEqualX_YC(new IntVar[] { var1, var2 }, 1);
            case //  X <= Y --> Y >= X
            LE:
                return new PropGreaterOrEqualX_Y(new IntVar[] { var2, var1 });
            case //  X < Y --> Y >= X + 1
            LT:
                return new PropGreaterOrEqualX_YC(new IntVar[] { var2, var1 }, 1);
            default:
                throw new SolverException("Incorrect formula; operator should be one of those:{=, !=, >=, >, <=, <}");
        }
    }

    Arithmetic(IntVar var1, Operator op1, IntVar var2, Operator op2, int cste) {
        this(ConstraintsName.ARITHM, new IntVar[] { var1, var2 }, op1, op2, cste, createProp(var1, op1, var2, op2, cste));
        if (isOperation(op1) == isOperation(op2)) {
            throw new SolverException("Incorrect formula; operators must be different!");
        }
    }

    private static Propagator createProp(IntVar var1, Operator op1, IntVar var2, Operator op2, int cste) {
        if (op1 == null)
            throw new UnsupportedOperationException();
        if (op2 == null)
            throw new UnsupportedOperationException();
        if (isOperation(op1) == isOperation(op2)) {
            throw new SolverException("Incorrect formula; operators must be different!");
        }
        IntVar[] vars = new IntVar[] { var1, var2 };
        if (op1 == Operator.PL) {
            switch(op2) {
                case // X+Y = C
                EQ:
                    return new PropEqualXY_C(vars, cste);
                case // X+Y != C
                NQ:
                    return new PropNotEqualXY_C(vars, cste);
                case // X+Y >= C
                GE:
                    return new PropGreaterOrEqualXY_C(vars, cste);
                case // X+Y > C --> X+Y >= C+1
                GT:
                    return new PropGreaterOrEqualXY_C(vars, cste + 1);
                case // X+Y <= C
                LE:
                    return new PropLessOrEqualXY_C(vars, cste);
                case // X+Y < C --> X+Y <= C-1
                LT:
                    return new PropLessOrEqualXY_C(vars, cste - 1);
                default:
                    throw new SolverException("Incorrect formula; operator should be one of those:{=, !=, >=, >, <=, <}");
            }
        } else {
            Operator op = op2;
            if (op1 != Operator.MN) {
                cste *= (op2 == Operator.PL ? 1 : -1);
                op = op1;
            }
            switch(op) {
                case // X-Y = C --> X = Y+C
                EQ:
                    if (cste == 0)
                        return new PropEqualX_Y(vars[0], vars[1]);
                    return new PropEqualX_YC(vars, cste);
                case // X-Y != C --> X != Y+C
                NQ:
                    if (cste == 0)
                        return new PropNotEqualX_Y(vars[0], vars[1]);
                    return new PropNotEqualX_YC(vars, cste);
                case // X-Y >= C --> X >= Y+C
                GE:
                    if (cste == 0)
                        return new PropGreaterOrEqualX_Y(vars);
                    return new PropGreaterOrEqualX_YC(vars, cste);
                case // X-Y > C --> X >= Y+C+1
                GT:
                    if (cste == -1)
                        return new PropGreaterOrEqualX_Y(vars);
                    return new PropGreaterOrEqualX_YC(vars, cste + 1);
                case // X-Y <= C --> Y >= X-C
                LE:
                    if (cste == 0)
                        return new PropGreaterOrEqualX_Y(new IntVar[] { var2, var1 });
                    return new PropGreaterOrEqualX_YC(new IntVar[] { var2, var1 }, -cste);
                case // X-Y < C --> Y >= X-C+1
                LT:
                    if (cste == 1)
                        return new PropGreaterOrEqualX_Y(new IntVar[] { var2, var1 });
                    return new PropGreaterOrEqualX_YC(new IntVar[] { var2, var1 }, -cste + 1);
                default:
                    throw new SolverException("Incorrect formula; operator should be one of those:{=, !=, >=, >, <=, <}");
            }
        }
    }

    @Override
    public Constraint makeOpposite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
