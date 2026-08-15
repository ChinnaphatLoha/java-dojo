# K Closest Points to Origin

## Problem
Given an array of `points` where `points[i] = [xi, yi]` represents a point on the X-Y plane and an integer `k`, return the `k` closest points to the origin (0, 0).

## Approach
We use a Max-Heap of size `k`, ordered by the squared Euclidean distance to the origin. We iterate through the points, adding them to the heap. If the heap size exceeds `k`, we remove the root, which represents the point with the maximum distance among those currently in the heap.

## Why It Works
A Max-Heap inherently bubbles the largest distances to the top. By ejecting the largest distances, we progressively distill the collection down to the `k` smallest distances. Avoiding the square root computation prevents floating-point inaccuracies and speeds up execution.

## Complexity
- **Time:** O(n log k) — iterating over n points and maintaining a heap of size k.
- **Space:** O(k) — the heap stores exactly k points.

## Java Solution
```java
package com.leetcode.phase6_heap;

import java.util.PriorityQueue;

public class KClosestPointsToOrigin {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> (b[0] * b[0] + b[1] * b[1]) - (a[0] * a[0] + a[1] * a[1])
        );
        for (int[] point : points) {
            pq.offer(point);
            if (pq.size() > k) pq.poll();
        }
        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = pq.poll();
        }
        return res;
    }
}
```
