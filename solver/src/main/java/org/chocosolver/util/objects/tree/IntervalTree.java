/*
 * This file is part of choco-solver, http://choco-solver.org/
 *
 * Copyright (c) 2026, IMT Atlantique. All rights reserved.
 *
 * Licensed under the BSD 4-clause license.
 *
 * See LICENSE file in the project root for full license information.
 */
package org.chocosolver.util.objects.tree;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * The following class is adapted from: a
 * <a href="https://github.com/masonmlai/interval-tree">balanced binary-search tree keyed by
 * Interval objects</a>.
 *
 * <p> The underlying data-structure is a red-black tree largely implemented from CLRS (Introduction
 * to Algorithms, 2nd edition) with the interval-tree extensions mentioned in section 14.3
 *
 * @param <T> - the type of Interval this tree contains
 * @author <a href="https://github.com/masonmlai" >Mason M Lai</a>
 */
public class IntervalTree<T extends Interval> implements Iterable<T> {

    // The root Node.
    private Node root;

    // The sentinel Node to represent the absence of a node.
    private Node nil;

    // Size of the tree. Updated by insert() and Node#delete()
    private int size;

    /**
     * Constructs an empty IntervalTree.
     */
    public IntervalTree() {
        nil = new Node();
        root = nil;
        size = 0;
    }

    ///////////////////////////////////
    // Tree -- General query methods //
    ///////////////////////////////////
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Node in this IntervalTree that contains the given Interval. <p> This method returns the
     * nil Node if the Interval t cannot be found.
     *
     * @param t - the Interval to search for.
     */
    private Node search(T t) {
        return root.search(t);
    }

    public boolean contains(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T get(int s, int e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<T> minimum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<T> maximum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterator<T> overlappers(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forAllBelow(int lb, Consumer<T> ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forAllAbove(int ub, Consumer<T> ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////////////////////////
    // Tree -- Insertion methods //
    ///////////////////////////////
    public boolean insert(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //////////////////////////////
    // Tree -- Deletion methods //
    //////////////////////////////
    public boolean delete(T t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A representation of a node in an interval tree.
     */
    private class Node implements Interval {

        /* Most of the "guts" of the interval tree are actually methods called
         * by nodes. For example, IntervalTree#delete(val) searches up the Node
         * containing val; then that Node deletes itself with Node#delete().
         */
        private T interval;

        private Node parent;

        private Node left;

        private Node right;

        private boolean isBlack;

        private int maxEnd;

        /**
         * Constructs a Node with no data. <p> This Node has a null interval field, is black, and
         * has all pointers pointing at itself. This is intended to be used as the sentinel node in
         * the tree ("nil" in CLRS).
         */
        private Node() {
            parent = this;
            left = this;
            right = this;
            blacken();
        }

        /**
         * Constructs a Node containing the given Interval.
         *
         * @param interval - the Interval to be contained within this Node
         */
        public Node(T interval) {
            this.interval = interval;
            parent = nil;
            left = nil;
            right = nil;
            maxEnd = interval.end();
            redden();
        }

        public T interval() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int start() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int end() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ///////////////////////////////////
        // Node -- General query methods //
        ///////////////////////////////////
        /**
         * Searches the subtree rooted at this Node for the given Interval.
         *
         * @param t - the Interval to search for
         * @return the Node with the given Interval, if it exists; otherwise, the sentinel Node
         */
        private Node search(T t) {
            Node n = this;
            while (!n.isNil() && t.compareTo(n) != 0) {
                n = t.compareTo(n) < 0 ? n.left : n.right;
            }
            return n;
        }

        /**
         * Searches the subtree rooted at this Node for the given Interval.
         *
         * @param s - the starting time of the Interval to search for
         * @param e - the ending time of the Interval to search for
         * @return the Node with the given Interval, if it exists; otherwise, the sentinel Node
         */
        private Node search(int s, int e) {
            Node n = this;
            int c;
            while (!n.isNil() && (c = n.compareTo(s, e)) != 0) {
                n = c > 0 ? n.left : n.right;
            }
            return n;
        }

        /**
         * Searches the subtree rooted at this Node for its minimum Interval.
         *
         * @return the Node with the minimum Interval, if it exists; otherwise, the sentinel Node
         */
        private Node minimumNode() {
            Node n = this;
            while (!n.left.isNil()) {
                n = n.left;
            }
            return n;
        }

        /**
         * Searches the subtree rooted at this Node for its maximum Interval.
         *
         * @return the Node with the maximum Interval, if it exists; otherwise, the sentinel Node
         */
        private Node maximumNode() {
            Node n = this;
            while (!n.right.isNil()) {
                n = n.right;
            }
            return n;
        }

        /**
         * The successor of this Node.
         *
         * @return the Node following this Node, if it exists; otherwise the sentinel Node
         */
        private Node successor() {
            if (!right.isNil()) {
                return right.minimumNode();
            }
            Node x = this;
            Node y = parent;
            while (!y.isNil() && x == y.right) {
                x = y;
                y = y.parent;
            }
            return y;
        }

        /**
         * The predecessor of this Node.
         *
         * @return the Node preceding this Node, if it exists; otherwise the sentinel Node
         */
        private Node predecessor() {
            if (!left.isNil()) {
                return left.maximumNode();
            }
            Node x = this;
            Node y = parent;
            while (!y.isNil() && x == y.left) {
                x = y;
                y = y.parent;
            }
            return y;
        }

        ///////////////////////////////////////
        // Node -- Overlapping query methods //
        ///////////////////////////////////////
        /**
         * Returns the minimum Node from this Node's subtree that overlaps the given Interval.
         *
         * @param start - the starting point of the Interval to consider
         * @param end   - the ending point of the Interval to consider
         * @return the minimum Node from this Node's subtree that overlaps the Interval t, if one
         * exists; otherwise, the sentinel Node
         */
        private Node minimumOverlappingNode(int start, int end) {
            Node result = nil;
            Node n = this;
            if (!n.isNil() && n.maxEnd > start) {
                while (true) {
                    if (n.overlaps(start, end)) {
                        // This node overlaps. There may be a lesser overlapper
                        // down the left subtree. No need to consider the right
                        // as all overlappers there will be greater.
                        result = n;
                        n = n.left;
                        if (n.isNil() || n.maxEnd <= start) {
                            // Either no left subtree, or nodes can't overlap.
                            break;
                        }
                    } else {
                        // This node doesn't overlap.
                        // Check the left subtree if an overlapper may be there
                        Node left = n.left;
                        if (!left.isNil() && left.maxEnd > start) {
                            n = left;
                        } else {
                            // Left subtree cannot contain an overlapper. Check the
                            // right sub-tree.
                            if (n.start() >= end) {
                                // Nothing in the right subtree can overlap
                                break;
                            }
                            n = n.right;
                            if (n.isNil() || n.maxEnd <= start) {
                                // No right subtree, or nodes can't overlap.
                                break;
                            }
                        }
                    }
                }
            }
            return result;
        }

        /**
         * Returns the minimum Node from this Node's subtree that overlaps the given Interval.
         *
         * @param t - the given Interval
         * @return the minimum Node from this Node's subtree that overlaps the Interval t, if one
         * exists; otherwise, the sentinel Node
         */
        private Node minimumOverlappingNode(T t) {
            Node result = nil;
            Node n = this;
            if (!n.isNil() && n.maxEnd > t.start()) {
                while (true) {
                    if (n.overlaps(t)) {
                        // This node overlaps. There may be a lesser overlapper
                        // down the left subtree. No need to consider the right
                        // as all overlappers there will be greater.
                        result = n;
                        n = n.left;
                        if (n.isNil() || n.maxEnd <= t.start()) {
                            // Either no left subtree, or nodes can't overlap.
                            break;
                        }
                    } else {
                        // This node doesn't overlap.
                        // Check the left subtree if an overlapper may be there
                        Node left = n.left;
                        if (!left.isNil() && left.maxEnd > t.start()) {
                            n = left;
                        } else {
                            // Left subtree cannot contain an overlapper. Check the
                            // right sub-tree.
                            if (n.start() >= t.end()) {
                                // Nothing in the right subtree can overlap
                                break;
                            }
                            n = n.right;
                            if (n.isNil() || n.maxEnd <= t.start()) {
                                // No right subtree, or nodes can't overlap.
                                break;
                            }
                        }
                    }
                }
            }
            return result;
        }

        /**
         * An Iterator over all values in this Node's subtree that overlap the given Interval t.
         *
         * @param start - the starting point of the overlapping Interval
         * @param end   - the ending point of the overlapping Interval
         */
        private Iterator<T> overlappers(int start, int end) {
            return new OverlapperIterator(this, start, end);
        }

        /**
         * The next Node (relative to this Node) which overlaps the given Interval [start,end]
         *
         * @param start - the starting point of the overlapping Interval
         * @param end   - the ending point of the overlapping Interval
         * @return the next Node that overlaps the Interval [start,end], if one exists; otherwise,
         * the sentinel Node
         */
        private Node nextOverlappingNode(int start, int end) {
            Node x = this;
            Node rtrn = nil;
            // First, check the right subtree for its minimum overlapper.
            if (!right.isNil()) {
                rtrn = x.right.minimumOverlappingNode(start, end);
            }
            // If we didn't find it in the right subtree, walk up the tree and
            // check the parents of left-children as well as their right subtrees.
            while (!x.parent.isNil() && rtrn.isNil()) {
                if (x.isLeftChild()) {
                    rtrn = x.parent.overlaps(start, end) ? x.parent : x.parent.right.minimumOverlappingNode(start, end);
                }
                x = x.parent;
            }
            return rtrn;
        }

        private Node nextOverlappingNode(T t) {
            Node x = this;
            Node rtrn = nil;
            // First, check the right subtree for its minimum overlapper.
            if (!right.isNil()) {
                rtrn = x.right.minimumOverlappingNode(t);
            }
            // If we didn't find it in the right subtree, walk up the tree and
            // check the parents of left-children as well as their right subtrees.
            while (!x.parent.isNil() && rtrn.isNil()) {
                if (x.isLeftChild()) {
                    rtrn = x.parent.overlaps(t) ? x.parent : x.parent.right.minimumOverlappingNode(t);
                }
                x = x.parent;
            }
            return rtrn;
        }

        //////////////////////////////
        // Node -- Deletion methods //
        //////////////////////////////
        //TODO: Should we rewire the Nodes rather than copying data?
        //      I suspect this method causes some code which seems like it
        //      should work to fail.
        /**
         * Deletes this Node from its tree. <p> More specifically, removes the data held within this
         * Node from the tree. Depending on the structure of the tree at this Node, this particular
         * Node instance may not be removed; rather, a different Node may be deleted and that Node's
         * contents copied into this one, overwriting the previous contents.
         */
        private boolean delete() {
            if (isNil()) {
                // Can't delete the sentinel node.
                return false;
            }
            Node y = this;
            if (hasTwoChildren()) {
                // If the node to remove has two children,
                // copy the successor's data into it and
                y = successor();
                // remove the successor. The successor is
                copyData(y);
                // guaranteed to both exist and have at most
                maxEndFixup();
            }
            // one child, so we've converted the two-
            // child case to a one- or no-child case.
            Node x = y.left.isNil() ? y.right : y.left;
            x.parent = y.parent;
            if (y.isRoot()) {
                root = x;
            } else if (y.isLeftChild()) {
                y.parent.left = x;
                y.maxEndFixup();
            } else {
                y.parent.right = x;
                y.maxEndFixup();
            }
            if (y.isBlack) {
                x.deleteFixup();
            }
            size--;
            return true;
        }

        ////////////////////////////////////////////////
        // Node -- Tree-invariant maintenance methods //
        ////////////////////////////////////////////////
        public boolean isRoot() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isNil() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isLeftChild() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isRightChild() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasNoChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasTwoChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets this Node's color to black.
         */
        private void blacken() {
            isBlack = true;
        }

        /**
         * Sets this Node's color to red.
         */
        private void redden() {
            isBlack = false;
        }

        public boolean isRed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * A pointer to the grandparent of this Node.
         */
        private Node grandparent() {
            return parent.parent;
        }

        /**
         * Sets the maxEnd value for this Node. <p> The maxEnd value should be the highest of: <ul>
         * <li>the end value of this node's data <li>the maxEnd value of this node's left child, if
         * not null <li>the maxEnd value of this node's right child, if not null </ul><p> This
         * method will be correct only if the left and right children have correct maxEnd values.
         */
        private void resetMaxEnd() {
            int val = interval.end();
            if (!left.isNil()) {
                val = Math.max(val, left.maxEnd);
            }
            if (!right.isNil()) {
                val = Math.max(val, right.maxEnd);
            }
            maxEnd = val;
        }

        /**
         * Sets the maxEnd value for this Node, and all Nodes up to the root of the tree.
         */
        private void maxEndFixup() {
            Node n = this;
            n.resetMaxEnd();
            while (!n.parent.isNil()) {
                n = n.parent;
                n.resetMaxEnd();
            }
        }

        /**
         * Performs a left-rotation on this Node.
         *
         * @see - Cormen et al. "Introduction to Algorithms", 2nd ed, pp. 277-279.
         */
        private void leftRotate() {
            Node y = right;
            right = y.left;
            if (!y.left.isNil()) {
                y.left.parent = this;
            }
            y.parent = parent;
            if (parent.isNil()) {
                root = y;
            } else if (isLeftChild()) {
                parent.left = y;
            } else {
                parent.right = y;
            }
            y.left = this;
            parent = y;
            resetMaxEnd();
            y.resetMaxEnd();
        }

        /**
         * Performs a right-rotation on this Node.
         *
         * @see - Cormen et al. "Introduction to Algorithms", 2nd ed, pp. 277-279.
         */
        private void rightRotate() {
            Node y = left;
            left = y.right;
            if (!y.right.isNil()) {
                y.right.parent = this;
            }
            y.parent = parent;
            if (parent.isNil()) {
                root = y;
            } else if (isLeftChild()) {
                parent.left = y;
            } else {
                parent.right = y;
            }
            y.right = this;
            parent = y;
            resetMaxEnd();
            y.resetMaxEnd();
        }

        /**
         * Copies the data from a Node into this Node.
         *
         * @param o - the other Node containing the data to be copied
         */
        private void copyData(Node o) {
            interval = o.interval;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Ensures that red-black constraints and interval-tree constraints are maintained after an
         * insertion.
         */
        private void insertFixup() {
            Node z = this;
            while (z.parent.isRed()) {
                if (z.parent.isLeftChild()) {
                    Node y = z.parent.parent.right;
                    if (y.isRed()) {
                        z.parent.blacken();
                        y.blacken();
                        z.grandparent().redden();
                        z = z.grandparent();
                    } else {
                        if (z.isRightChild()) {
                            z = z.parent;
                            z.leftRotate();
                        }
                        z.parent.blacken();
                        z.grandparent().redden();
                        z.grandparent().rightRotate();
                    }
                } else {
                    Node y = z.grandparent().left;
                    if (y.isRed()) {
                        z.parent.blacken();
                        y.blacken();
                        z.grandparent().redden();
                        z = z.grandparent();
                    } else {
                        if (z.isLeftChild()) {
                            z = z.parent;
                            z.rightRotate();
                        }
                        z.parent.blacken();
                        z.grandparent().redden();
                        z.grandparent().leftRotate();
                    }
                }
            }
            root.blacken();
        }

        /**
         * Ensures that red-black constraints and interval-tree constraints are maintained after
         * deletion.
         */
        private void deleteFixup() {
            Node x = this;
            while (!x.isRoot() && x.isBlack) {
                if (x.isLeftChild()) {
                    Node w = x.parent.right;
                    if (w.isRed()) {
                        w.blacken();
                        x.parent.redden();
                        x.parent.leftRotate();
                        w = x.parent.right;
                    }
                    if (w.left.isBlack && w.right.isBlack) {
                        w.redden();
                        x = x.parent;
                    } else {
                        if (w.right.isBlack) {
                            w.left.blacken();
                            w.redden();
                            w.rightRotate();
                            w = x.parent.right;
                        }
                        w.isBlack = x.parent.isBlack;
                        x.parent.blacken();
                        w.right.blacken();
                        x.parent.leftRotate();
                        x = root;
                    }
                } else {
                    Node w = x.parent.left;
                    if (w.isRed()) {
                        w.blacken();
                        x.parent.redden();
                        x.parent.rightRotate();
                        w = x.parent.left;
                    }
                    if (w.left.isBlack && w.right.isBlack) {
                        w.redden();
                        x = x.parent;
                    } else {
                        if (w.left.isBlack) {
                            w.right.blacken();
                            w.redden();
                            w.leftRotate();
                            w = x.parent.left;
                        }
                        w.isBlack = x.parent.isBlack;
                        x.parent.blacken();
                        w.left.blacken();
                        x.parent.rightRotate();
                        x = root;
                    }
                }
            }
            x.blacken();
        }

        ///////////////////////////////
        // Node -- Debugging methods //
        ///////////////////////////////
        /**
         * Whether or not the subtree rooted at this Node is a valid binary-search tree.
         *
         * @param min - a lower-bound Node
         * @param max - an upper-bound Node
         */
        private boolean isBST(Node min, Node max) {
            if (isNil()) {
                // Leaves are a valid BST, trivially.
                return true;
            }
            if (min != null && compareTo(min) <= 0) {
                // This Node must be greater than min
                return false;
            }
            if (max != null && compareTo(max) >= 0) {
                // and less than max.
                return false;
            }
            // Children recursively call method with updated min/max.
            return left.isBST(min, this) && right.isBST(this, max);
        }

        /**
         * Whether or not the subtree rooted at this Node is balanced. <p> Balance determination is
         * done by calculating the black-height.
         *
         * @param black - the expected black-height of this subtree
         */
        private boolean isBalanced(int black) {
            if (isNil()) {
                // Leaves have a black-height of zero,
                return black == 0;
            }
            // even though they are black.
            if (isBlack) {
                black--;
            }
            return left.isBalanced(black) && right.isBalanced(black);
        }

        /**
         * Whether or not the subtree rooted at this Node has a valid red-coloring. <p> A red-black
         * tree has a valid red-coloring if every red node has two black children.
         */
        private boolean hasValidRedColoring() {
            if (isNil()) {
                return true;
            } else if (isBlack) {
                return left.hasValidRedColoring() && right.hasValidRedColoring();
            } else {
                return left.isBlack && right.isBlack && left.hasValidRedColoring() && right.hasValidRedColoring();
            }
        }

        /**
         * Whether or not the subtree rooted at this Node has consistent maxEnd values. <p> The
         * maxEnd value of an interval-tree Node is equal to the maximum of the end-values of all
         * intervals contained in the Node's subtree.
         */
        private boolean hasConsistentMaxEnds() {
            if (isNil()) {
                // 1. sentinel node
                return true;
            }
            if (hasNoChildren()) {
                // 2. leaf node
                return maxEnd == end();
            } else {
                boolean consistent = maxEnd >= end();
                if (hasTwoChildren()) {
                    // 3. two children
                    return consistent && maxEnd >= left.maxEnd && maxEnd >= right.maxEnd && left.hasConsistentMaxEnds() && right.hasConsistentMaxEnds();
                } else if (left.isNil()) {
                    // 4. one child -- right
                    return consistent && maxEnd >= right.maxEnd && right.hasConsistentMaxEnds();
                } else {
                    return // 5. one child -- left
                    consistent && maxEnd >= left.maxEnd && left.hasConsistentMaxEnds();
                }
            }
        }
    }

    ///////////////////////
    // Tree -- Iterators //
    ///////////////////////
    /**
     * An Iterator which walks along this IntervalTree's Nodes in ascending order.
     */
    private class TreeNodeIterator implements Iterator<Node> {

        private Node next;

        private TreeNodeIterator(Node root) {
            next = root.minimumNode();
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An Iterator which walks along this IntervalTree's Intervals in ascending order. <p> This
     * class just wraps a TreeNodeIterator and extracts each Node's Interval.
     */
    private class TreeIterator implements Iterator<T> {

        private TreeNodeIterator nodeIter;

        private TreeIterator(Node root) {
            nodeIter = new TreeNodeIterator(root);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An Iterator which walks along this IntervalTree's Nodes that overlap a given Interval in
     * ascending order.
     */
    private class OverlappingNodeIteratorBound implements Iterator<Node> {

        private Node next;

        private int start;

        private int end;

        private OverlappingNodeIteratorBound(Node root, int start, int end) {
            this.start = start;
            this.end = end;
            next = root.minimumOverlappingNode(start, end);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An Iterator which walks along this IntervalTree's Nodes that overlap a given Interval in
     * ascending order.
     */
    private class OverlappingNodeIterator implements Iterator<Node> {

        private Node next;

        private T interval;

        private OverlappingNodeIterator(Node root, T t) {
            interval = t;
            next = root.minimumOverlappingNode(interval);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An Iterator which walks along this IntervalTree's Intervals that overlap a given Interval in
     * ascending order. <p> This class just wraps an OverlappingNodeIterator and extracts each
     * Node's Interval.
     */
    private class OverlapperIterator implements Iterator<T> {

        private Iterator<Node> nodeIter;

        private OverlapperIterator(Node root, T t) {
            nodeIter = new OverlappingNodeIterator(root, t);
        }

        private OverlapperIterator(Node root, int start, int end) {
            nodeIter = new OverlappingNodeIteratorBound(root, start, end);
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    ///////////////////////////////
    // Tree -- Debugging methods //
    ///////////////////////////////
    /**
     * Whether or not this IntervalTree is a valid binary-search tree. <p> This method will return
     * false if any Node is less than its left child or greater than its right child. <p> This
     * method is used for debugging only, and its access is changed in testing.
     */
    @SuppressWarnings("unused")
    private boolean isBST() {
        return root.isBST(null, null);
    }

    /**
     * Whether or not this IntervalTree is balanced. <p> This method will return false if all of the
     * branches (from root to leaf) do not contain the same number of black nodes. (Specifically,
     * the black-number of each branch is compared against the black-number of the left-most
     * branch.) <p> This method is used for debugging only, and its access is changed in testing.
     */
    @SuppressWarnings("unused")
    private boolean isBalanced() {
        int black = 0;
        Node x = root;
        while (!x.isNil()) {
            if (x.isBlack) {
                black++;
            }
            x = x.left;
        }
        return root.isBalanced(black);
    }

    /**
     * Whether or not this IntervalTree has a valid red coloring. <p> This method will return false
     * if all of the branches (from root to leaf) do not contain the same number of black nodes.
     * (Specifically, the black-number of each branch is compared against the black-number of the
     * left-most branch.) <p> This method is used for debugging only, and its access is changed in
     * testing.
     */
    @SuppressWarnings("unused")
    private boolean hasValidRedColoring() {
        return root.hasValidRedColoring();
    }

    /**
     * Whether or not this IntervalTree has consistent maxEnd values. <p> This method will only
     * return true if each Node has a maxEnd value equal to the highest interval end value of all
     * the intervals in its subtree. <p> This method is used for debugging only, and its access is
     * changed in testing.
     */
    @SuppressWarnings("unused")
    private boolean hasConsistentMaxEnds() {
        return root.hasConsistentMaxEnds();
    }
}
