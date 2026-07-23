/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.flatzinc;

import org.chocosolver.parser.ParserListener;
import org.chocosolver.solver.constraints.Constraint;
import org.chocosolver.solver.constraints.Propagator;
import java.util.ArrayList;
import static org.chocosolver.parser.RegParser.PRINT_LOG;

/**
 * A base listener for Flatzinc parser, dedicated to single thread resolution.
 * <br/>
 *
 * @author Charles Prud'homme
 * @version choco-parsers
 * @since 21/10/2014
 */
public class BaseFlatzincListener implements ParserListener {

    long creationTime;

    final Flatzinc fznparser;

    public BaseFlatzincListener(Flatzinc fznparser) {
        this.fznparser = fznparser;
    }

    @Override
    public void beforeParsingParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterParsingParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeSolverCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterSolverCreation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeParsingFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterParsingFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeConfiguringSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterConfiguringSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeSolving() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterSolving() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
