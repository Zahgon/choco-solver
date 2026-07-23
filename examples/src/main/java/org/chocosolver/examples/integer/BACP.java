/*
 * This file is part of examples, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.examples.integer;

import org.chocosolver.examples.AbstractProblem;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.BoolVar;
import org.chocosolver.solver.variables.IntVar;

/**
 * A curriculum is a set of courses with prerequisites.
 * <p/>
 * Each course must be assigned within a set number of periods.
 * <p/>
 * A course cannot be scheduled before its prerequisites.
 * <p/>
 * Each course confers a number of academic credits (it's "load").
 * <p/>
 * Students have lower and upper bounds on the number of credits
 * they can study for in a given period.
 * <p/>
 * Students have lower and upper bounds on the number of courses
 * they can study for in a given period.
 * <p/>
 * The goal is to assign a period to every course satisfying these
 * criteria, minimising the load for all periods.
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 20/07/12
 */
public class BACP extends AbstractProblem {

    int n_courses = 50;

    int n_periods = 10;

    int load_per_period_lb = 2;

    int load_per_period_ub = 100;

    int courses_per_period_lb = 2;

    int courses_per_period_ub = 10;

    int[] course_load = { 6, 3, 5, 3, 7, 8, 1, 9, 4, 9, 8, 8, 4, 5, 6, 3, 2, 1, 3, 1, 1, 2, 6, 7, 6, 10, 10, 1, 7, 3, 4, 2, 7, 9, 7, 4, 6, 7, 2, 2, 5, 9, 9, 10, 4, 6, 4, 5, 6, 6 };

    IntVar[] course_period;

    BoolVar[][] x;

    IntVar[] load;

    IntVar objective;

    @Override
    public void buildModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void prerequisite(int a, int b) {
        model.arithm(course_period[b - 1], "<", course_period[a - 1]).post();
    }

    @Override
    public void solve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
