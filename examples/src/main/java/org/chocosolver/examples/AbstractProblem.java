/*
 * This file is part of examples, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.examples;

import org.chocosolver.parser.IParser;
import org.chocosolver.parser.SetUpException;
import org.chocosolver.solver.Model;
import org.kohsuke.args4j.CmdLineException;
import org.kohsuke.args4j.CmdLineParser;
import org.kohsuke.args4j.Option;
import static java.lang.Runtime.getRuntime;

/**
 * A class that provides a pattern to declare a model and solve it. <br/>
 *
 * @author Charles Prud'homme
 * @since 31/03/11
 */
public abstract class AbstractProblem implements IParser {

    /**
     * A seed for random purpose
     */
    @Option(name = "-seed", usage = "Seed for Shuffle propagation engine.", required = false)
    protected long seed = 29091981;

    /**
     * Declared problem
     */
    protected Model model;

    private boolean userInterruption = true;

    @Override
    public boolean setUp(String... args) throws SetUpException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configureSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tearDown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean userInterruption() {
        return userInterruption;
    }

    public final void execute(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Thread actionOnKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
