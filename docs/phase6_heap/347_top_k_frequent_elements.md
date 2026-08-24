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

## Pattern

[Heap / Top-K](../../patterns/heap_top_k.md) — frequency map + min-heap of size k to find the k most frequent elements.

## Recognition

The problem asks for the k most frequent elements from an unsorted input. This is a two-phase problem: first aggregate (count frequencies), then rank (find the top-k). Sorting all unique elements would work in O(n log n), but k << n typically — the heap achieves O(n log k).

The signal: "find the k [largest/most frequent/closest/best] elements from a set" where full sorting is wasteful because k is small.

## Mental Model

> "Count frequencies with a map. Maintain a min-heap of size k. When the heap exceeds k, evict the least-frequent element. At the end, the heap contains exactly the top-k."

The min-heap acts as a gate: only elements that beat the current k-th best can enter and stay.

## Invariant

After processing each element, the heap contains at most k elements, and every element in the heap has a frequency ≥ the frequency of every element not in the heap.

## Why Not Other Approaches?

- **Full sort by frequency**: O(n log n). Correct but wastes work sorting elements outside the top-k.
- **Bucket sort (by frequency)**: O(n) time but O(n) extra space for the bucket array. Viable if k is arbitrary and n is bounded.
- **Max-heap of all elements**: O(n log n) to build + O(k log n) to extract. Worse than min-heap of size k when k << n.

## Production Translation

- **API analytics**: find the k most-called API endpoints in a rolling window.
- **Product recommendations**: find the k most-purchased products from a sales event stream.
- **Error analysis**: find the k most-frequent error codes from a log file.

## Java Translation

- `map.getOrDefault(key, 0) + 1` or `map.merge(key, 1, Integer::sum)` — frequency counting
- `PriorityQueue<Integer>` with lambda `(a, b) -> map.get(a) - map.get(b)` — min-heap by frequency
- `pq.offer(key); if (pq.size() > k) pq.poll()` — maintain heap size

## Recall Questions

1. Why use a *min*-heap of size k to find the k *largest*? Explain the gate logic.
2. What is the time complexity for the frequency map phase? For the heap phase?
3. What would break if you used a max-heap instead?
4. If k equals the total number of unique elements, what does the algorithm reduce to?
5. What real-world analytics problem has the same "top-k from a large set" shape?
