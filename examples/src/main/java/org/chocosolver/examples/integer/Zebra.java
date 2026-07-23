/*
 * This file is part of examples, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.examples.integer;

import org.chocosolver.examples.AbstractProblem;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.IntVar;

/**
 * Simple example which solve Zebra puzzle
 * <br/>
 *
 * @author GK
 * @since 29/01/19
 */
public class Zebra extends AbstractProblem {

    // 1. five houses
    private final String[] sHouse = { "House 1", "House 2", "House 3", "House 4", "House 5" };

    private final int SIZE = sHouse.length;

    private final int NATIONALITY = 0, COLOR = 1, CIGARETTE = 2, PET = 3, DRINK = 4;

    private final String[] sAttrTitle = { "Nationality", "Color", "Cigarette", "Pet", "Drink" };

    private final String[][] sAttr = { { "Ukranian", "Norwegian", "Englishman", "Spaniard", "Japanese" }, { "Red", "Blue", "Yellow", "Green", "Ivory" }, { "Old Gold", "Parliament", "Kools", "Lucky Strike", "Chesterfield" }, { "Zebra", "Dog", "Horse", "Fox", "Snails" }, { "Coffee", "Tea", "Water", "Milk", "Orange juice" } };

    private IntVar[][] attr;

    private IntVar zebra;

    @Override
    public void buildModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void configureSearch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void solve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void print(IntVar[][] pos) {
        System.out.printf("%-13s%-13s%-13s%-13s%-13s%-13s%n", "", sHouse[0], sHouse[1], sHouse[2], sHouse[3], sHouse[4]);
        for (int i = 0; i < SIZE; i++) {
            String[] sortedLine = new String[SIZE];
            for (int j = 0; j < SIZE; j++) {
                sortedLine[pos[i][j].getValue() - 1] = sAttr[i][j];
            }
            System.out.printf("%-13s", sAttrTitle[i]);
            for (int j = 0; j < SIZE; j++) {
                System.out.printf("%-13s", sortedLine[j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
