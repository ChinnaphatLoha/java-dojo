# Max Area of Island

## Problem
You are given an `m x n` binary matrix `grid`. An island is a group of `1`s (representing land) connected 4-directionally. Return the maximum area of an island in `grid`. If there is no island, return `0`.

## Approach
Similar to "Number of Islands", we iterate through the grid to find land (`1`). When found, we trigger a Depth-First Search (DFS) that accumulates the area of the island by counting the number of cells visited, marking them as `0` to prevent infinite loops. We track the maximum area seen so far.

## Why It Works
DFS reliably explores an entire connected component. Returning `1 + DFS(neighbors)` elegantly sums up the size of the island on the unwinding phase of the recursion. Sinking the island ensures we never count the same area twice.

## Complexity
- **Time:** O(m * n) — we visit each cell exactly once.
- **Space:** O(m * n) — the recursive call stack for DFS in a grid fully covered in land.

## Java Solution
```java
package com.leetcode.phase7_dfs_bfs;

public class MaxAreaOfIsland {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    max = Math.max(max, dfs(grid, i, j));
                }
            }
        }
        return max;
    }
    private int dfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) return 0;
        grid[r][c] = 0;
        return 1 + dfs(grid, r + 1, c) + dfs(grid, r - 1, c) + dfs(grid, r, c + 1) + dfs(grid, r, c - 1);
    }
}
```
