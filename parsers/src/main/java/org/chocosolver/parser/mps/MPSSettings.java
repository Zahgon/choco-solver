/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.mps;

import org.chocosolver.solver.DefaultSettings;
import org.chocosolver.solver.Settings;
import java.util.Properties;

/**
 * Created by cprudhom on 01/09/15.
 * Project: choco-parsers.
 */
public class MPSSettings extends DefaultSettings {

    private final boolean DEBUG = false;

    private boolean print = false;

    public MPSSettings() {
        loadProperties();
    }

    private void loadProperties() {
        this.setPrintConstraints(DEBUG);
        this.setWarnUser(DEBUG);
        this.setCheckDeclaredConstraints(DEBUG);
        this.setModelChecker(solver -> true);
        this.setPrintConstraints(DEBUG);
    }

    public boolean printConstraints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Settings setPrintConstraints(boolean print) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Settings load(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Properties store() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
