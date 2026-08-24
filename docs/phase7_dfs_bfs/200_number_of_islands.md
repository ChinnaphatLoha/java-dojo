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

## Pattern

[Graph DFS / BFS](../../patterns/graph_dfs_bfs.md) — DFS connected component counting with in-place visited marking.

## Recognition

The problem gives a grid where cells are connected to their neighbors and asks you to count distinct connected groups. A grid with adjacency relationships is an implicit graph: cells are nodes, and horizontal/vertical adjacency is an edge. Counting distinct components in a graph is the connected-component DFS/BFS pattern.

The signal: "count the number of connected groups/regions" in a grid or graph.

## Mental Model

> "Every time I find an unvisited '1', I've found a new island. DFS floods the entire island, marking every cell visited, so the outer loop never counts the same island twice."

## Invariant

After each DFS call, every cell belonging to the current island has been marked '0'. The outer loop's count of '1' cells is therefore a count of distinct islands — each '1' encountered in the outer loop is guaranteed to belong to an island not yet counted.

## Why Not Other Approaches?

- **BFS instead of DFS**: equally valid. BFS floods the island level-by-level instead of depth-first. Same complexity. Choose BFS if recursion depth is a concern on large grids.
- **Union-Find**: a more general approach that also counts connected components in O(n α(n)) time. More complex to implement; prefer DFS/BFS for a grid problem.
- **Revisiting cells**: without the in-place marking (overwriting '1' to '0'), the DFS would revisit cells, causing infinite recursion or exponential work.

## Production Translation

- **Service dependency analysis**: count the number of isolated service clusters in a dependency graph.
- **Network segmentation**: count the number of disconnected subnets in a network topology.
- **Region grouping**: group geographically adjacent tiles or zones into regions for spatial analytics.

## Java Translation

- Direct recursive DFS on a `char[][]` grid
- No auxiliary visited array needed — mutate the grid in-place (`grid[i][j] = '0'`)
- Boundary check before recursion: `i < 0 || i >= grid.length || j < 0 || j >= grid[0].length`

## Recall Questions

1. What problem shape (in terms of graph structure) does Number of Islands represent?
2. Why is it safe to overwrite grid cells ('1' → '0') instead of using a separate visited array?
3. Why does each outer-loop '1' encounter represent a *new* island?
4. What is the time complexity, and why is each cell only visited a constant number of times?
5. When would you prefer BFS over DFS for this problem?
6. What real-world backend problem has the same connected-component shape?
