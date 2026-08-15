# Diameter of Binary Tree

## Problem
Given the `root` of a binary tree, return the length of the diameter of the tree. The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.

## Approach
We define a recursive function that returns the max depth of a given node. Inside this function, we compute the depths of the left and right subtrees. The diameter passing through the current node is `left_depth + right_depth`. We maintain a global variable to track the maximum diameter found so far across all nodes, and return `1 + max(left_depth, right_depth)` for the caller.

## Why It Works
The longest path might not involve the absolute root of the entire tree. By computing the local diameter (left + right depths) at every single node during our recursive depth calculation, we are guaranteed to find the true maximum diameter without redundantly revisiting nodes.

## Complexity
- **Time:** O(n) — we visit each node exactly once.
- **Space:** O(h) — recursion stack based on the height of the tree.

## Java Solution
```java
package com.leetcode.phase8_recursion;

import com.leetcode.common.TreeNode;

public class DiameterOfBinaryTree {
    private int maxDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        depth(root);
        return maxDiameter;
    }
    private int depth(TreeNode node) {
        if (node == null) return 0;
        int left = depth(node.left);
        int right = depth(node.right);
        maxDiameter = Math.max(maxDiameter, left + right);
        return 1 + Math.max(left, right);
    }
}
```
