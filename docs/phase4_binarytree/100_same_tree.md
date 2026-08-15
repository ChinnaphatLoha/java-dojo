# Same Tree

## Problem
Given the roots of two binary trees `p` and `q`, write a function to check if they are the same or not. Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

## Approach
We recursively check if the current nodes of both trees have identical values, and whether their respective left subtrees and right subtrees are identical.

## Why It Works
The problem maps directly to a pre-order traversal comparison. By simultaneously visiting the same structural points in both trees, any deviation in topology (null mismatch) or data (value mismatch) immediately bubbles up a false flag.

## Complexity
- **Time:** O(n) — we visit every node at most once, where n is the number of nodes in the smaller tree.
- **Space:** O(h) — recursive call stack proportional to the tree height.

## Java Solution
```java
package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;

public class SameTree {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null || p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
```
