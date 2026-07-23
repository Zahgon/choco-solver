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

import gnu.trove.set.hash.THashSet;
import org.chocosolver.solver.*;
import org.chocosolver.solver.learn.XParameters;
import org.chocosolver.solver.search.loop.move.MoveBinaryDFS;
import org.chocosolver.solver.search.strategy.Search;
import org.chocosolver.solver.search.strategy.strategy.AbstractStrategy;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.solver.variables.Variable;
import org.kohsuke.args4j.Argument;
import org.kohsuke.args4j.CmdLineException;
import org.kohsuke.args4j.CmdLineParser;
import org.kohsuke.args4j.Option;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * A regular parser with default and common services
 * Created by cprudhom on 01/09/15.
 * Project: choco-parsers.
 */
public abstract class RegParser implements IParser {

    public static boolean PRINT_LOG = true;

    /**
     * Name of the parser
     */
    private final String parser_cmd;

    @Argument(required = true, metaVar = "file", usage = "File to parse.")
    public String instance;

    @SuppressWarnings({ "unused", "FieldMayBeFinal" })
    @Option(name = "-pa", aliases = { "--parser" }, usage = "Parser to use.\n" + "0: automatic\n " + "1: FlatZinc (.fzn)\n" + "2: XCSP3 (.xml or .lzma)\n" + "3: MPS (.mps)\n" + "4: JSON (.json).")
    private int pa = 0;

    @Option(name = "-limit", handler = LimitHandler.class, usage = "Resolution limits (XXhYYmZZs,Nruns,Msols) where each is optional (no space allowed).")
    protected ParserParameters.LimConf limits = new ParserParameters.LimConf(-1, -1, -1);

    @Option(name = "-stat", aliases = { "--print-statistics" }, usage = "Print statistics on each solution (default: false).")
    protected boolean stat = false;

    @Option(name = "-csv", aliases = { "--print-csv" }, usage = "Print statistics on exit (default: false).")
    protected boolean csv = false;

    @Option(name = "-f", aliases = { "--free-search" }, usage = "Ignore search strategy.")
    protected boolean free = false;

    @Option(name = "-varh", aliases = { "--varHeuristic" }, depends = { "-f" }, usage = "Define the variable heuristic to use.")
    public Search.VarH varH = Search.VarH.DEFAULT;

    @Option(name = "-valh", aliases = { "--valHeuristic" }, depends = { "-f" }, usage = "Define the value heuristic to use.")
    public Search.ValH valH = Search.ValH.DEFAULT;

    @Option(name = "-restarts", handler = RestartHandler.class, depends = { "-f" }, usage = "Define the restart heuristic to use. Expected format: (policy,cutoff,offset)  (no space allowed)")
    public ParserParameters.ResConf restarts = new ParserParameters.ResConf(Search.Restarts.LUBY, 500, 5000);

    @Option(name = "-lc", aliases = { "--lact-conflict" }, depends = { "-f" }, forbids = { "-cos" }, usage = "Tell the solver to use last-conflict reasoning.")
    protected int lc = 1;

    @Option(name = "-cos", depends = { "-f" }, forbids = { "-lc" }, usage = "Tell the solver to use conflict ordering search.")
    protected boolean cos = false;

    @Option(name = "-last", depends = { "-f" }, usage = "Tell the solver to use use progress (or phase) saving.")
    protected boolean last = false;

    @Option(name = "-a", aliases = { "--all" }, usage = "Search for all solutions (default: false).")
    public boolean all = false;

    @Option(name = "-p", aliases = { "--nb-cores" }, usage = "Number of cores available for parallel search (default: 1).")
    protected int nb_cores = 1;

    @Option(name = "-seed", usage = "Set the seed for random number generator. ")
    protected long seed = 0L;

    @Option(name = "-exp", usage = "Plug explanation in (default: false).")
    public boolean exp = false;

    @Option(name = "-dfx", usage = "Force default explanation algorithm.")
    public boolean dftexp = false;

    @Option(name = "-s", aliases = { "--settings" }, usage = "Configuration settings.")
    protected File settingsFile = null;

    /**
     * List of listeners
     */
    protected List<ParserListener> listeners = new LinkedList<>();

    /**
     * Default settings to apply
     */
    protected Settings defaultSettings;

    /**
     * The resolution portfolio
     */
    protected ParallelPortfolio portfolio = new ParallelPortfolio();

    /**
     * Indicates that the resolution stops on user instruction
     */
    protected boolean userinterruption = true;

    /**
     * Action to do on user interruption
     */
    protected final Thread statOnKill = actionOnKill();

    /**
     * Execution time
     */
    long time;

    /**
     * Create a default regular parser
     *
     * @param parser_cmd name of the parser
     */
    protected RegParser(String parser_cmd) {
        this.time = System.currentTimeMillis();
        this.parser_cmd = parser_cmd;
    }

    public abstract char getCommentChar();

    public abstract Settings createDefaultSettings();

    public final Settings getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create the solver
     */
    public abstract void createSolver();

    public final void addListener(ParserListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void removeListener(ParserListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean setUp(String... args) throws SetUpException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a complementary search on non-decision variables
     *
     * @param m a Model
     */
    private static void makeComplementarySearch(Model m) {
        Solver solver = m.getSolver();
        if (solver.getSearch() != null) {
            IntVar[] ovars = new IntVar[m.getNbVars()];
            THashSet<Variable> dvars = new THashSet<>();
            dvars.addAll(Arrays.asList(solver.getSearch().getVariables()));
            int k = 0;
            for (IntVar iv : m.retrieveIntVars(true)) {
                if (!dvars.contains(iv)) {
                    ovars[k++] = iv;
                }
            }
            // do not enumerate on the complementary search (greedy assignment)
            if (k > 0) {
                solver.setSearch(solver.getSearch(), Search.lastConflict(Search.domOverWDegSearch(Arrays.copyOf(ovars, k))));
            }
        }
    }

    @Override
    public final void configureSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Model getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int bestModelID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean runInTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
