/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.monitors;

/**
 * An interface to monitor up branch actions in the search loop
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 13/12/12
 */
public interface IMonitorUpBranch extends ISearchMonitor {

    default void beforeUpBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterUpBranch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
