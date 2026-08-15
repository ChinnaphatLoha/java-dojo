# Kth Largest Element in an Array

## Problem
Given an integer array `nums` and an integer `k`, return the `k`th largest element in the array. Note that it is the `k`th largest element in the sorted order, not the `k`th distinct element.

## Approach
We maintain a Min-Heap (Priority Queue) of size `k`. As we iterate through the numbers, we add each to the heap. If the heap size exceeds `k`, we pop the minimum element. At the end, the root of the Min-Heap will be the `k`th largest element.

## Why It Works
A Min-Heap of size `k` naturally discards the smallest elements, ensuring that only the `k` largest elements seen so far remain in the heap. The smallest among these `k` elements is exactly the `k`th largest element overall, which sits conveniently at the root.

## Complexity
- **Time:** O(n log k) — iterating over n elements, and each insertion/deletion in a heap of size k takes O(log k).
- **Space:** O(k) — the heap stores at most k elements.

## Java Solution
```java
package com.leetcode.phase6_heap;

import java.util.PriorityQueue;

public class KthLargestElementInAnArray {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            pq.offer(num);
            if (pq.size() > k) {
                pq.poll();
            }
        }
        return pq.peek();
    }
}
```
