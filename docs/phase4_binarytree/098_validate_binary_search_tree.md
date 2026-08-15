# Validate Binary Search Tree

## Problem
Given the `root` of a binary tree, determine if it is a valid binary search tree (BST).

## Approach
A valid BST requires not just the left child to be smaller and the right to be larger than the root, but the entire left subtree to be strictly smaller than the root, and the entire right subtree to be strictly larger. We recursively pass a `min` and `max` boundary to each node to validate this constraint.

## Why It Works
Passing down constraints enforces global validity. When stepping left, the maximum allowed value becomes the parent's value. When stepping right, the minimum allowed value becomes the parent's value. This guarantees no descendant violates the ancestral constraints.

## Complexity
- **Time:** O(n) — visits every node exactly once.
- **Space:** O(h) — recursive call stack based on tree height.

## Java Solution
```java
package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;

public class ValidateBinarySearchTree {
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, null, null);
    }
    private boolean isValidBST(TreeNode node, Integer min, Integer max) {
        if (node == null) return true;
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) return false;
        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }
}
```
