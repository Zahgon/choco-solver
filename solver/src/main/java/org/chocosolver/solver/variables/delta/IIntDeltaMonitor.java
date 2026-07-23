/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.variables.delta;

import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.util.procedure.IntProcedure;
import org.chocosolver.util.procedure.SafeIntProcedure;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 25/05/12
 */
public interface IIntDeltaMonitor extends IDeltaMonitor {

    /**
     * Apply 'proc' on each value removed. No filtering allowed
     * @param proc a procedure
     */
    void forEachRemVal(SafeIntProcedure proc);

    /**
     * Apply 'proc' on each value removed. Filtering allowed
     * @param proc a procedure
     * @throws ContradictionException if contradiction occurs
     */
    void forEachRemVal(IntProcedure proc) throws ContradictionException;

    /**
     * @return a rough estimation of the number of removed values
     */
    int sizeApproximation();

    enum Default implements IIntDeltaMonitor {

        NONE {

            @Override
            public int sizeApproximation() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void freeze() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void unfreeze() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void forEachRemVal(SafeIntProcedure proc) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void forEachRemVal(IntProcedure proc) throws ContradictionException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }
}
