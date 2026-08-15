# Kth Smallest Element in a BST

## Problem
Given the `root` of a binary search tree, and an integer `k`, return the `k`th smallest value (1-indexed) of all the values of the nodes in the tree.

## Approach
We use an in-order traversal (left, root, right). We maintain a counter that decrements each time we visit a node's data. When the counter reaches 0, we have found the `k`th smallest element.

## Why It Works
The defining property of a Binary Search Tree is that an in-order traversal visits the nodes in strictly non-decreasing sorted order. Thus, stopping at the `k`th visited element guarantees finding the `k`th smallest element effortlessly.

## Complexity
- **Time:** O(h + k) — we must descend `h` steps to reach the minimum, and then we visit `k` nodes.
- **Space:** O(h) — recursive call stack size.

## Java Solution
```java
package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;

public class KthSmallestElementInABST {
    private int count;
    private int result;
    public int kthSmallest(TreeNode root, int k) {
        count = k;
        inorder(root);
        return result;
    }
    private void inorder(TreeNode node) {
        if (node == null || count == 0) return;
        inorder(node.left);
        if (--count == 0) result = node.val;
        inorder(node.right);
    }
}
```
