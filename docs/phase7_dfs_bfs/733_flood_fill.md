# Flood Fill

## Problem
An image is represented by an `m x n` integer grid `image` where `image[i][j]` represents the pixel value of the image. You are also given three integers `sr`, `sc`, and `color`. You should perform a flood fill on the image starting from the pixel `image[sr][sc]`.

## Approach
We use Depth-First Search (DFS). We first record the original color at the start pixel. Then, we recursively visit all adjacent pixels. If an adjacent pixel matches the original color, we update it to the new color and recurse from that pixel. We immediately terminate if the new color is the same as the old color to avoid an infinite loop.

## Why It Works
DFS exhaustively explores connected paths. Checking the `oldColor` guarantees we only fill the contiguous region bounded by other colors, precisely mimicking the bucket fill operation in image editors.

## Complexity
- **Time:** O(m * n) — we process each pixel in the grid at most once.
- **Space:** O(m * n) — recursion stack memory in the worst case (e.g. an entirely solid color image).

## Java Solution
```java
package com.leetcode.phase7_dfs_bfs;

public class FloodFill {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image[sr][sc] == color) return image;
        dfs(image, sr, sc, image[sr][sc], color);
        return image;
    }
    private void dfs(int[][] image, int r, int c, int oldColor, int newColor) {
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != oldColor) return;
        image[r][c] = newColor;
        dfs(image, r + 1, c, oldColor, newColor);
        dfs(image, r - 1, c, oldColor, newColor);
        dfs(image, r, c + 1, oldColor, newColor);
        dfs(image, r, c - 1, oldColor, newColor);
    }
}
```
