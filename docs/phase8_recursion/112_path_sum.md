# Path Sum

## Problem
Given the `root` of a binary tree and an integer `targetSum`, return `true` if the tree has a root-to-leaf path such that adding up all the values along the path equals `targetSum`.

## Approach
We use Depth-First Search (DFS) recursively. We subtract the current node's value from `targetSum`. If we reach a leaf node (both children are null) and the remaining target sum exactly equals the leaf's value, we have found a valid path. If not, we recursively check the left and right subtrees with the new subtracted sum.

## Why It Works
Recursively reducing the target sum as we descend perfectly tracks the cumulative path sum without requiring auxiliary arrays. By checking the base case only at leaf nodes, we ensure the path goes all the way from root to leaf.

## Complexity
- **Time:** O(n) — we visit every node exactly once in the worst case.
- **Space:** O(h) — recursive call stack size depends on tree height.

## Java Solution
```java
package com.leetcode.phase8_recursion;

import com.leetcode.common.TreeNode;

public class PathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        if (root.left == null && root.right == null && targetSum == root.val) return true;
        return hasPathSum(root.left, targetSum - root.val) || hasPathSum(root.right, targetSum - root.val);
    }
}
```
