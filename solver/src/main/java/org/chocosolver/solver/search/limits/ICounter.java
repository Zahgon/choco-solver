/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.limits;

import org.chocosolver.util.criteria.Criterion;
import org.chocosolver.util.criteria.LongCriterion;

/**
 * An interface to define count smth during search process
 *
 * @author Charles Prud'homme
 * @see NodeCounter
 * @see BacktrackCounter
 * @see FailCounter
 * @see SolutionCounter
 * @since 15 juil. 2010
 */
public interface ICounter extends Criterion, LongCriterion {

    void init();

    void update();

    long getLimitValue();

    void overrideLimit(long newLimit);

    long currentValue();

    enum Impl implements ICounter {

        None {

            @Override
            public boolean isMet(long value) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isMet() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void init() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void update() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public long getLimitValue() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void overrideLimit(long newLimit) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public long currentValue() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }
}
