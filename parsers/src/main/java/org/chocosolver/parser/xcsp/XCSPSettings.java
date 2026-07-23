/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser.xcsp;

import org.chocosolver.solver.DefaultSettings;
import org.chocosolver.solver.Settings;
import java.io.InputStream;
import java.util.Properties;

/**
 * Created by cprudhom on 01/09/15.
 * Project: choco-parsers.
 */
public class XCSPSettings extends DefaultSettings {

    private final boolean DEBUG = false;

    private boolean print = false;

    public XCSPSettings() {
        loadProperties();
    }

    @Override
    protected String getPropertyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadProperties() {
        this.setEnableSAT(true);
        this.setPrintConstraints(DEBUG);
        this.setWarnUser(DEBUG);
        this.setCheckDeclaredConstraints(DEBUG);
        this.setHybridizationOfPropagationEngine((byte) 0b00);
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
