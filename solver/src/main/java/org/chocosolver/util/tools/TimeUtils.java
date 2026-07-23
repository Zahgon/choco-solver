/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.tools;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TimeUtils {

    /**
     * To convert milliseconds in nanoseconds
     */
    public static final long MILLISECONDS_IN_NANOSECONDS = 1000 * 1000;

    /**
     * Pattern for days
     */
    private static final Pattern Dp = Pattern.compile("(\\d+)d");

    /**
     * Pattern for hours
     */
    private static final Pattern Hp = Pattern.compile("(\\d+)h");

    /**
     * Pattern for minutes
     */
    private static final Pattern Mp = Pattern.compile("(\\d+)m");

    /**
     * Pattern for seconds
     */
    private static final Pattern Sp = Pattern.compile("(\\d+(\\.\\d+)?)s");

    private TimeUtils() {
    }

    public static long convertInMilliseconds(String duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long convertInSeconds(String duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
