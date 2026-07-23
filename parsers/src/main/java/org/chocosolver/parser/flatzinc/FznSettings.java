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

import org.chocosolver.solver.DefaultSettings;
import org.chocosolver.solver.Settings;
import java.util.Properties;

/**
 * Basic settings for Fzn
 * Created by cprudhom on 08/12/14.
 * Project: choco-parsers.
 */
public class FznSettings extends DefaultSettings {

    private boolean print = false;

    private boolean adhocReification = true;

    public FznSettings() {
        loadProperties();
    }

    @Override
    protected String getPropertyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void loadProperties() {
        this.setCheckDeclaredConstraints(false);
        //        this.setModelChecker(solver -> true);
        this.setHybridizationOfPropagationEngine((byte) 0b10);
        this.setLearntClausesDominancePerimeter(0);
        this.setNbMaxLearntClauses(Integer.MAX_VALUE);
        this.setRatioForClauseStoreReduction(.66f);
    }

    public boolean printConstraints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Settings setPrintConstraints(boolean print) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean adhocReification() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Settings setAdHocReification(boolean adhoc) {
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
