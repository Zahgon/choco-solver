/*
 * This file is part of choco-parsers, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.parser;

import org.chocosolver.solver.search.strategy.Search;
import org.kohsuke.args4j.CmdLineException;
import org.kohsuke.args4j.CmdLineParser;
import org.kohsuke.args4j.OptionDef;
import org.kohsuke.args4j.spi.Messages;
import org.kohsuke.args4j.spi.OneArgumentOptionHandler;
import org.kohsuke.args4j.spi.Setter;

/**
 * <br/>
 *
 * @author Charles Prud'homme
 * @since 15/06/2020
 */
public class RestartHandler extends OneArgumentOptionHandler<ParserParameters.ResConf> {

    public RestartHandler(CmdLineParser parser, OptionDef option, Setter<? super ParserParameters.ResConf> setter) {
        super(parser, option, setter);
    }

    @Override
    public String getDefaultMetaVariable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ParserParameters.ResConf parse(String argument) throws NumberFormatException, CmdLineException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
