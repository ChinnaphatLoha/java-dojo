# Binary Tree Level Order Traversal

## Problem
Given the `root` of a binary tree, return the level order traversal of its nodes' values. (i.e., from left to right, level by level).

## Approach
We use Breadth-First Search (BFS) powered by a Queue. To separate elements by levels, we measure the size of the queue at the start of each level iteration. We then dequeue exactly that many elements, appending their values to a level list, and pushing their children to the queue.

## Why It Works
A queue inherently guarantees a first-in-first-out structure, which enforces processing nodes strictly by their depth. Freezing the queue size before popping prevents the current iteration from consuming child nodes that belong to the next depth tier.

## Complexity
- **Time:** O(n) — every node is queued and dequeued exactly once.
- **Space:** O(n) — the queue can hold up to n/2 nodes at the lowest level of a dense tree.

## Java Solution
```java
package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            res.add(level);
        }
        return res;
    }
}
```
