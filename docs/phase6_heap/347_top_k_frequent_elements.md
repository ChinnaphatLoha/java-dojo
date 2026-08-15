# Top K Frequent Elements

## Problem
Given an integer array `nums` and an integer `k`, return the `k` most frequent elements. You may return the answer in any order.

## Approach
We first count the frequencies of all elements using a HashMap. Then, we use a Min-Heap of size `k` to keep track of the elements with the highest frequencies. The heap is ordered by the frequency values stored in the map. When the heap exceeds size `k`, we poll the element with the lowest frequency.

## Why It Works
Using a Min-Heap of size `k` isolates the elements with the highest frequencies efficiently without sorting all unique elements. Elements with smaller frequencies are dropped, leaving exactly the top `k` most frequent items.

## Complexity
- **Time:** O(n log k) — n to build the frequency map, then n log k to push elements into the heap.
- **Space:** O(n) — for the HashMap storing up to n distinct elements.

## Java Solution
```java
package com.leetcode.phase6_heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) map.put(num, map.getOrDefault(num, 0) + 1);

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
        for (int key : map.keySet()) {
            pq.offer(key);
            if (pq.size() > k) pq.poll();
        }

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = pq.poll();
        }
        return res;
    }
}
```
