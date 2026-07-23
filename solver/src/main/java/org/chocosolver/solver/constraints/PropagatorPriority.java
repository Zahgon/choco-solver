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

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 11 aug. 2010
 */
public enum PropagatorPriority {

    // 8 = PROPAGATE;
    UNARY(1),
    // 8 = PROPAGATE;
    BINARY(2),
    // 8 = PROPAGATE;
    TERNARY(3),
    // 8 = PROPAGATE;
    LINEAR(4),
    // 8 = PROPAGATE;
    QUADRATIC(5),
    // 8 = PROPAGATE;
    CUBIC(6),
    // 8 = PROPAGATE;
    VERY_SLOW(7);

    public final int priority;

    PropagatorPriority(int prio) {
        this.priority = prio;
    }

    public static PropagatorPriority get(int prio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
