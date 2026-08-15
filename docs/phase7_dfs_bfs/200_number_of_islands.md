# Number of Islands

## Problem
Given an `m x n` 2D binary grid `grid` which represents a map of '1's (land) and '0's (water), return the number of islands. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically.

## Approach
We iterate through the grid. When we find an unvisited piece of land ('1'), we increment our island count and launch a Depth-First Search (DFS) to traverse the entire connected landmass, changing '1's to '0's to mark them as visited.

## Why It Works
DFS completely covers a connected component in a graph. By overwriting the grid cells to '0', we effectively erase the island, guaranteeing that the outer loop's future discovery of a '1' strictly represents a completely new and uncounted island.

## Complexity
- **Time:** O(m * n) — every cell is visited a constant number of times.
- **Space:** O(m * n) — the recursive call stack could go as deep as the total number of cells in the worst-case (a single snaking island).

## Java Solution
```java
package com.leetcode.phase7_dfs_bfs;

public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }
    private void dfs(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == '0') return;
        grid[i][j] = '0';
        dfs(grid, i + 1, j);
        dfs(grid, i - 1, j);
        dfs(grid, i, j + 1);
        dfs(grid, i, j - 1);
    }
}
```
