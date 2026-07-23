/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
/**
 * Created by IntelliJ IDEA.
 * User: Jean-Guillaume Fages
 * Date: 27/10/12
 * Time: 01:56
 */
package org.chocosolver.util.objects.setDataStructures;

import org.chocosolver.memory.IEnvironment;
import org.chocosolver.solver.Model;
import org.chocosolver.util.objects.setDataStructures.bitset.Set_BitSet;
import org.chocosolver.util.objects.setDataStructures.bitset.Set_Std_BitSet;
import org.chocosolver.util.objects.setDataStructures.constant.Set_CstInterval;
import org.chocosolver.util.objects.setDataStructures.constant.Set_FixedArray;
import org.chocosolver.util.objects.setDataStructures.iterable.IntIterableRangeSet;
import org.chocosolver.util.objects.setDataStructures.linkedlist.Set_LinkedList;
import org.chocosolver.util.objects.setDataStructures.swapList.Set_Std_Swap;
import org.chocosolver.util.objects.setDataStructures.swapList.Set_Std_Swap2;
import org.chocosolver.util.objects.setDataStructures.swapList.Set_Swap;
import org.chocosolver.util.objects.setDataStructures.swapList.Set_Swap2;

/**
 * Factory for creating sets
 *
 * @author Jean-Guillaume Fages
 * @since Oct 2012
 */
public class SetFactory {

    //***********************************************************************************
    // FACTORY - STORED SET
    //***********************************************************************************
    public static boolean HARD_CODED = true;

    public static ISet makeStoredSet(SetType type, int offSet, Model model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // FACTORY - SET
    //***********************************************************************************
    public static ISet makeSet(SetType type, int offSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ISet makeRangeSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- List
    public static ISet makeLinkedList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Bit Set
    public static ISet makeBitSet(int offSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Bipartite Set
    public static ISet makeBipartiteSet(int offSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ISet makeSmallBipartiteSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- Constant Set
    public static ISet makeConstantSet(int[] cst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ISet makeConstantSet(int lb, int ub) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
