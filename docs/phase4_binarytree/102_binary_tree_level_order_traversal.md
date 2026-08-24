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

## Pattern

[Graph DFS / BFS](../../patterns/graph_dfs_bfs.md) — BFS on a tree; freeze queue size at each level to separate nodes by depth.

## Recognition

The problem asks for nodes grouped by level (depth). BFS inherently processes nodes in order of their distance from the root, making it the natural fit. The "freeze queue size" technique is the key: by capturing `queue.size()` at the start of each level iteration, you know exactly how many nodes belong to the current depth tier before any children are enqueued.

The signal: "return values level by level" or "process nodes by depth."

## Mental Model

> "BFS processes level by level naturally. At the start of each round, freeze the queue size — that's how many nodes are at the current depth. Dequeue exactly that many, then move to the next level."

## Invariant

At the start of each iteration of the outer `while` loop, the queue contains exactly all nodes at one specific depth level, and no nodes from the next level. `levelSize = queue.size()` is frozen before any children are enqueued.

## Why Not Other Approaches?

- **DFS with depth tracking**: also works. Pass the current depth as a parameter and index into a `List<List<Integer>>`. O(n) time and space. Valid alternative, but less intuitive than BFS for a level-order requirement.
- **Unfrozen queue size**: iterating `for (int i = 0; i < queue.size(); i++)` is incorrect because `queue.size()` changes as children are enqueued during the loop.

## Production Translation

- **Dependency tier processing**: process tasks in a DAG tier by tier — all tasks at depth 0 first, then depth 1, etc.
- **Breadth-first event propagation**: propagate events through a system graph and collect all nodes affected at each propagation step.

## Java Translation

- `Queue<TreeNode> queue = new ArrayDeque<>()` — FIFO processing
- `int levelSize = queue.size()` — freeze before inner loop
- `queue.offer(root)` / `queue.poll()` — standard BFS operations

## Recall Questions

1. Why does the queue naturally contain exactly one depth level's nodes at the start of each outer iteration?
2. What goes wrong if you use `queue.size()` inside the inner loop condition instead of freezing it first?
3. What is the time and space complexity?
4. How would you modify this to return the right-most node at each level instead of all nodes?
5. When would you prefer DFS over BFS for this problem?
