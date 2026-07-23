/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.search.loop.learn;

import org.chocosolver.solver.ISelf;
import org.chocosolver.solver.Settings;
import org.chocosolver.solver.Solver;
import org.chocosolver.solver.learn.AbstractEventObserver;
import org.chocosolver.solver.learn.EventRecorder;
import org.chocosolver.solver.learn.ExplanationForSignedClause;

/**
 * Interface to define how to learn during the solving process (e.g. CBJ, DBT...)
 * @author Charles Prud'Homme, Jean-Guillaume Fages
 */
public interface ILearnFactory extends ISelf<Solver> {

    default void setNoLearning() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void setLearningSignedClauses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
