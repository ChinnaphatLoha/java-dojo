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

## Pattern

[Graph DFS / BFS](../../patterns/graph_dfs_bfs.md) — post-order DFS; compute subtree depth, then update global answer at each node.

## Recognition

The problem asks for the longest path between any two nodes. The path passes through some node as its "highest point." This suggests: compute something at each node that depends on its subtree, update a global answer during the computation. When the answer can be computed locally at each node from its children's results, recursive DFS with a global accumulator is the pattern.

The signal: "find the global maximum over all nodes where the maximum is a function of the node's left and right subtree depths."

## Mental Model

> "At each node, the diameter through that node = left depth + right depth. DFS computes depth bottom-up; update the global maximum at each node before returning."

## Invariant

When `depth(node)` is called, it returns the maximum depth of the subtree rooted at `node`. Before returning, it updates `maxDiameter` with `left + right` — the diameter through this specific node. The global `maxDiameter` accumulates the maximum seen across all nodes.

## Why Not Other Approaches?

- **Separate DFS for each node**: compute the depth of both subtrees for every node. O(n²) time — each depth computation is O(n) and it runs for each of the n nodes.
- **BFS**: BFS gives level-by-level structure but does not naturally compute subtree depths in a bottom-up fashion.

## Production Translation

- **Maximum data propagation path**: find the longest chain of dependent events or services through which data flows.
- **Critical path length**: in a task dependency graph, find the longest path from any source to any sink.

## Java Translation

- `private int maxDiameter = 0` — instance variable for the global accumulator
- `depth(node)` returns `1 + Math.max(left, right)` — used by the parent
- `maxDiameter = Math.max(maxDiameter, left + right)` — updated locally before the return

## Recall Questions

1. What does the recursive function `depth()` return, and what side effect does it produce?
2. Why is the diameter not necessarily rooted at the tree's overall root?
3. What is the time complexity, and how many times is each node visited?
4. Why is the global `maxDiameter` an instance variable rather than a return value?
5. If the tree had only one node, what would `depth()` return and what would the diameter be?
