# Maximum Depth of Binary Tree

## Problem
Given the `root` of a binary tree, return its maximum depth. The maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.

## Approach
We use DFS recursion. The maximum depth of a node is 1 plus the maximum of the depths of its left and right subtrees. 

## Why It Works
Tree structures are inherently recursive. This inductive approach works perfectly by deferring computation to base cases (null nodes have depth 0), then building the answer back up the tree.

## Complexity
- **Time:** O(n) — we visit every node in the tree exactly once.
- **Space:** O(h) — where h is the height of the tree (for the recursion stack). Worst case O(n) for a skewed tree, O(log n) for a balanced tree.

## Java Solution
```java
package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;

public class MaximumDepthOfBinaryTree {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
```
