/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.variables.Variable;
import org.chocosolver.util.ESat;
import org.chocosolver.util.tools.StringUtils;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 02/02/12
 */
public enum Reporting {
    ;

    public static String onDecisions(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String onUninstiatedVariables(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String onUnsatisfiedConstraints(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("StringBufferReplaceableByString")
    public static String fullReport(Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
