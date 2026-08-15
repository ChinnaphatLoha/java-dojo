# Rotting Oranges

## Problem
You are given an `m x n` grid where each cell can have one of three values: 0 (empty), 1 (fresh orange), or 2 (rotten orange). Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten. Return the minimum number of minutes that must elapse until no cell has a fresh orange. If this is impossible, return `-1`.

## Approach
We use a multi-source Breadth-First Search (BFS). First, we scan the grid to enqueue all initially rotten oranges and count the fresh ones. Then, we process the queue level by level (minute by minute). At each minute, rotten oranges infect adjacent fresh oranges, which are then added to the queue for the next minute.

## Why It Works
BFS perfectly simulates time-based expansion (levels equal minutes). Enqueuing all rotten oranges initially ensures the infection spreads simultaneously from all sources, accurately yielding the absolute minimum time required.

## Complexity
- **Time:** O(m * n) — every cell is processed at most once.
- **Space:** O(m * n) — in the worst case, the queue stores all oranges.

## Java Solution
```java
package com.leetcode.phase7_dfs_bfs;

import java.util.ArrayDeque;
import java.util.Queue;

public class RottingOranges {
    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        Queue<int[]> q = new ArrayDeque<>();
        int freshCount = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) q.offer(new int[]{i, j});
                else if (grid[i][j] == 1) freshCount++;
            }
        }
        if (freshCount == 0) return 0;
        int count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] point = q.poll();
                for (int[] dir : dirs) {
                    int x = point[0] + dir[0];
                    int y = point[1] + dir[1];
                    if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] == 1) {
                        grid[x][y] = 2;
                        q.offer(new int[]{x, y});
                        freshCount--;
                    }
                }
            }
            count++;
        }
        return freshCount == 0 ? count - 1 : -1;
    }
}
```
