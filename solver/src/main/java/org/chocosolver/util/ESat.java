/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 18 nov. 2010
 */
public enum ESat {

    TRUE, FALSE, UNDEFINED;

    public static ESat eval(boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ESat not(ESat sat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
