# Invert Binary Tree

## Problem
Given the `root` of a binary tree, invert the tree, and return its root.

## Approach
We recursively visit every node. At each node, we swap its left child with its right child. 

## Why It Works
Inverting a tree is simply a matter of mirroring the left and right subtrees at every possible juncture. Post-order traversal (or pre-order) naturally ensures that the operation cascades through the entire data structure.

## Complexity
- **Time:** O(n) — every node must be visited to swap its children.
- **Space:** O(h) — the recursion stack memory usage, bounded by tree height.

## Java Solution
```java
package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;

public class InvertBinaryTree {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode temp = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(temp);
        return root;
    }
}
```
