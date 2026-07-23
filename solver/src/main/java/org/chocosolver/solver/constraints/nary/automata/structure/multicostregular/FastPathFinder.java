/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.automata.structure.multicostregular;

import gnu.trove.stack.TIntStack;
import java.util.Arrays;
import org.chocosolver.solver.constraints.nary.automata.PropMultiCostRegular;
import org.chocosolver.solver.exception.ContradictionException;
import org.chocosolver.solver.variables.IntVar;
import org.chocosolver.util.objects.StoredIndexedBipartiteSet;

/**
 * Created by IntelliJ IDEA.
 * User: julien
 * Mail: julien.menana{at}emn.fr
 * Date: Nov 19, 2009
 * Time: 5:50:53 PM
 */
public class FastPathFinder {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private StoredDirectedMultiGraph graph;

    private int[] sp;

    private int nbLayer;

    private int nbR;

    // = new double[graph.GNodes.spfs.length][graph.nbR+1];
    public double[][] spfs;

    // = new double[graph.GNodes.spfs.length][graph.nbR+1];
    public double[][] spft;

    // = new double[graph.GNodes.spfs.length][graph.nbR+1];
    private double[][] lpfs;

    // = new double[graph.GNodes.spfs.length][graph.nbR+1];
    private double[][] lpft;

    private boolean[] modified = new boolean[2];

    // prevSP is a shortcut to graph.GNodes.prevSPI
    private int[][] prevSP, nextSP, prevLP, nextLP;

    private double[] tmpU;

    //***********************************************************************************
    // CONSTRUCTOR
    //***********************************************************************************
    public FastPathFinder(StoredDirectedMultiGraph graph) {
        this.graph = graph;
        this.sp = new int[graph.layers.length - 1];
        this.nbLayer = graph.layers.length - 1;
        this.nbR = this.graph.nbR - 1;
        this.tmpU = new double[nbR];
        spfs = this.graph.GNodes.spfsI;
        spft = this.graph.GNodes.spftI;
        lpfs = this.graph.GNodes.lpfsI;
        lpft = this.graph.GNodes.lpftI;
        prevSP = this.graph.GNodes.prevSPI;
        nextSP = this.graph.GNodes.nextSPI;
        prevLP = this.graph.GNodes.prevLPI;
        nextLP = this.graph.GNodes.nextLPI;
    }

    //***********************************************************************************
    // METHODS
    //***********************************************************************************
    private double getCost(int e, int resource, double[] u, boolean lagrange, boolean max) {
        double cost;
        if (!lagrange)
            cost = graph.GArcs.originalCost[e][resource];
        else {
            double tmp = 0.0;
            for (int k = 1; k <= nbR; k++) {
                tmp += (u[k - 1]) * graph.GArcs.originalCost[e][k];
            }
            if (max)
                tmp = -tmp;
            cost = graph.GArcs.originalCost[e][0] + tmp;
        }
        graph.GArcs.temporaryCost[e] = cost;
        return cost;
    }

    private double[] simplifyLagrangian(double[] u) {
        for (int k = 1; k <= nbR; k++) tmpU[k - 1] = u[k - 1] - u[k - 1 + nbR];
        return tmpU;
    }

    private static boolean isAllZero(double[] u) {
        for (double d : u) {
            if (d != 0.0)
                return false;
        }
        return true;
    }

    public void computeLongestPath(TIntStack removed, double lb, double[] u, boolean lagrange, boolean max, int resource, PropMultiCostRegular propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double getLongestPathValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getLongestPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void computeShortestPath(TIntStack removed, double ub, double[] u, boolean lagrange, boolean max, int resource, PropMultiCostRegular propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double getShortestPathValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getShortestPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean[] computeShortestAndLongestPath(TIntStack removed, IntVar[] z, PropMultiCostRegular propagator) throws ContradictionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
