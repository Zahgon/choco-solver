/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.solver.constraints.nary.automata.FA;

import dk.brics.automaton.*;
import gnu.trove.iterator.TIntIterator;
import gnu.trove.map.hash.TIntIntHashMap;
import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.set.hash.TIntHashSet;
import org.chocosolver.solver.exception.SolverException;
import org.chocosolver.util.tools.StringUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

/**
 * Created by IntelliJ IDEA.
 * User: julien
 * Date: Mar 15, 2010
 * Time: 12:53:23 PM
 */
public class FiniteAutomaton implements IAutomaton {

    //***********************************************************************************
    // VARIABLES
    //***********************************************************************************
    private Automaton representedBy;

    private TObjectIntHashMap<State> stateToIndex;

    private ArrayList<State> states;

    private TIntHashSet alphabet;

    private int nbStates;

    private HashSet<State> nexts = new HashSet<>();

    private int min = Character.MIN_VALUE;

    private int max = Character.MAX_VALUE;

    private final static TIntIntHashMap charFromIntMap = new TIntIntHashMap(16, .5f, -1, -1);

    private final static TIntIntHashMap intFromCharMap = new TIntIntHashMap(16, .5f, -1, -1);

    static {
        int delta = 0;
        for (int i = Character.MIN_VALUE; i <= Character.MAX_VALUE; i++) {
            while ((char) (i + delta) == '"' || (char) (i + delta) == '{' || (char) (i + delta) == '}' || (char) (i + delta) == '<' || (char) (i + delta) == '>' || (char) (i + delta) == '[' || (char) (i + delta) == ']' || (char) (i + delta) == '(' || (char) (i + delta) == ')') delta++;
            charFromIntMap.put(i, i + delta);
            intFromCharMap.put(i + delta, i);
        }
    }

    //***********************************************************************************
    // CONSTRUCTORS
    //***********************************************************************************
    public FiniteAutomaton() {
        this.representedBy = new Automaton();
        this.stateToIndex = new TObjectIntHashMap<>();
        this.states = new ArrayList<>();
        this.alphabet = new TIntHashSet();
    }

    /**
     * Create a finite automaton based on a regular expression.
     * The regexp accepts digits  and numbers, in [0,65535].
     * However, to distinguish a number from a suite of digits, the former must be surrounded by '<' and '>'.
     * For instance, "12<34>" stands for a '1' (digit), followed by a '2' (digit) followed by a '34' (number).
     *
     * @param regexp the regular expression
     * @param min    an overall minimum value for transitions
     * @param max    an overall maximum value for transitions
     */
    public FiniteAutomaton(String regexp, int min, int max) {
        this();
        String correct = StringUtils.toCharExp(regexp);
        this.representedBy = new RegExp(correct).toAutomaton();
        this.min = Math.max(Character.MIN_VALUE, min);
        this.max = Math.min(Character.MAX_VALUE, max);
        syncStates();
    }

    /**
     * Create a finite automaton based on a regular expression.
     * The regexp accepts digits  and numbers, in [0,65535].
     * However, to distinguish a number from a suite of digits, the former must be surrounded by '<' and '>'.
     * For instance, "12<34>" stands for a '1' (digit), followed by a '2' (digit) followed by a '34' (number).
     *
     * @param regexp the regular expression
     */
    public FiniteAutomaton(String regexp) {
        this(regexp, Character.MIN_VALUE, Character.MAX_VALUE);
    }

    public FiniteAutomaton(FiniteAutomaton other) {
        perfectCopy(other);
    }

    private FiniteAutomaton(Automaton a, TIntHashSet alphabet) {
        this();
        fill(a, alphabet);
    }

    //***********************************************************************************
    // STATIC METHODS
    //***********************************************************************************
    public static int getIntFromChar(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static char getCharFromInt(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int max(TIntHashSet hs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int min(TIntHashSet hs) {
        int min = Integer.MAX_VALUE;
        for (TIntIterator it = hs.iterator(); it.hasNext(); ) {
            int n = it.next();
            if (n < min)
                min = n;
        }
        return min;
    }

    //***********************************************************************************
    // API METHODS
    //***********************************************************************************
    public void fill(Automaton a, TIntHashSet alphabet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbStates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNbSymbols() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int addState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeSymbolFromAutomaton(int symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTransition(int source, int destination, int... symbols) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteTransition(int source, int destination, int symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int delta(int source, int symbol) throws NonDeterministicOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delta(int source, int symbol, TIntHashSet states) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addToAlphabet(int a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeFromAlphabet(int a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getInitialState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFinal(int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNotFinal(int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInitialState(int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFinal(int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFinal(int... states) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNonFinal(int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNonFInal(int... states) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean run(int[] word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Automaton makeBricsAutomaton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IAutomaton repeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IAutomaton repeat(int min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IAutomaton repeat(int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void minimize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reduce() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeDeadTransitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FiniteAutomaton union(FiniteAutomaton otherI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FiniteAutomaton intersection(IAutomaton otherI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FiniteAutomaton complement(TIntHashSet alphabet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FiniteAutomaton complement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FiniteAutomaton concatenate(FiniteAutomaton otherI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEpsilon(int source, int destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeterministic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeterministic(boolean deterministic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TIntHashSet getFinalStates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void toDotty(String f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toDot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TIntHashSet getAlphabet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<int[]> getTransitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<int[]> getTransitions(int state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayList<int[]> _removeSymbolFromAutomaton(int alpha) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FiniteAutomaton clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //***********************************************************************************
    // PRIVATE METHODS
    //***********************************************************************************
    private void perfectCopy(FiniteAutomaton other) {
        this.representedBy = new Automaton();
        this.states = new ArrayList<>();
        this.stateToIndex = new TObjectIntHashMap<>();
        this.alphabet = new TIntHashSet();
        this.nbStates = other.nbStates;
        for (int i = 0; i < other.nbStates; i++) {
            State s = new State();
            this.states.add(s);
            this.stateToIndex.put(s, i);
            if (!other.isNotFinal(i))
                s.setAccept(true);
            if (other.getInitialState() == i)
                this.representedBy.setInitialState(s);
        }
        List<int[]> transitions = other.getTransitions();
        for (int[] t : transitions) {
            this.addTransition(t[0], t[1], t[2]);
        }
    }

    private void checkState(int... state) throws StateNotInAutomatonException {
        int sz = states.size();
        for (int s : state) if (s >= sz) {
            throw new StateNotInAutomatonException(s);
        }
    }

    private void syncStates() {
        this.alphabet.clear();
        this.states.clear();
        this.stateToIndex.clear();
        int idx = 0;
        for (State s : representedBy.getStates()) {
            states.add(s);
            stateToIndex.put(s, idx++);
            for (Transition t : s.getTransitions()) {
                char m = (char) Math.max(min, t.getMin());
                char M = (char) Math.min(max, t.getMax());
                for (char c = m; c <= M; c++) {
                    alphabet.add(getIntFromChar(c));
                }
            }
        }
        nbStates = states.size();
    }

    private void appendDot(Transition t, StringBuilder b) {
        int destIdx = stateToIndex.get(t.getDest());
        b.append(" -> ").append(destIdx).append(" [label=\"");
        b.append("{");
        b.append(getIntFromChar(t.getMin()));
        if (t.getMin() != t.getMax()) {
            char m = (char) (Math.max(min, t.getMin()) + 1);
            char M = (char) Math.min(max, t.getMax());
            for (char c = m; c <= M; c++) {
                b.append(",");
                b.append(getIntFromChar(c));
            }
        }
        b.append("}");
        b.append("\"]\n");
    }
}
