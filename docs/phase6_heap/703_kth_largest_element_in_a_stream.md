# Kth Largest Element in a Stream

## Problem
Design a class to find the `k`th largest element in a stream. Note that it is the `k`th largest element in the sorted order, not the `k`th distinct element.

## Approach
Similar to the array version, we maintain a Min-Heap of size `k` as the core data structure of the class. Upon initialization, we add all elements to the heap, maintaining the size constraint. When a new element is added via `add()`, we push it and pop the excess to ensure the heap never exceeds size `k`.

## Why It Works
Because data arrives as a stream, we can't sort the whole collection every time. By storing only the `k` largest elements persistently in a Min-Heap, we achieve extremely fast updates while immediately exposing the answer at the heap's root.

## Complexity
- **Time:** O(n log k) for initialization, O(log k) for each `add` operation.
- **Space:** O(k) — the heap strictly holds k items.

## Java Solution
```java
package com.leetcode.phase6_heap;

import java.util.PriorityQueue;

public class KthLargestElementInAStream {
    private PriorityQueue<Integer> pq;
    private int k;

    public KthLargestElementInAStream(int k, int[] nums) {
        this.k = k;
        pq = new PriorityQueue<>();
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        pq.offer(val);
        if (pq.size() > k) {
            pq.poll();
        }
        return pq.peek();
    }
}
```
