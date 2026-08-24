# Heap / Top-K

## Core Idea

Use a priority queue (heap) to maintain a bounded collection of the k "most important" elements seen so far. For top-k *largest*, keep a **min-heap** of size k: when the heap exceeds k elements, evict the smallest — which is guaranteed to not be in the top-k. At the end, the heap contains exactly the k largest elements.

## Recognition Signals

- The problem asks for the k largest, k smallest, k most frequent, or k closest elements.
- You need to process a stream of elements where k is much smaller than the total count.
- A full sort would work but is O(n log n); you need O(n log k) because k << n.
- The word "stream" or "online" appears — you cannot hold the entire input in memory.

## Mental Model

> "I only care about the top-k. Use a min-heap of size k as a 'gate': if a new element beats the worst element in my current top-k, evict the worst and admit the new one."

The heap always represents the best k candidates seen so far. Adding the (k+1)th element and immediately evicting the minimum ensures the heap size never exceeds k.

## Invariant

After processing every element, the heap contains exactly k elements, and every element in the heap is greater than or equal to every element not in the heap. The minimum of the heap is the k-th largest element seen so far.

## Typical Data Structures

| Java Type | Configuration |
|-----------|---------------|
| `PriorityQueue<Integer>` | Default: min-heap (natural ordering). For top-k *largest*, use a min-heap of size k. |
| `PriorityQueue<Integer>` with `Comparator.reverseOrder()` | Max-heap. For top-k *smallest*, use a max-heap of size k. |
| `PriorityQueue<int[]>` with a custom lambda | When sorting by a derived value (e.g., distance, frequency) |

Key operations:
- `pq.offer(e)` — insert in O(log k)
- `pq.poll()` — remove and return the minimum (or maximum) in O(log k)
- `pq.peek()` — inspect the root in O(1)

## Complexity

| | Typical |
|-|---------|
| Time | O(n log k) — n elements, each with at most one O(log k) offer + poll |
| Space | O(k) — heap holds at most k + 1 elements at any time |

Compare with sorting: O(n log n) time, O(n) space. Use a heap when k << n.

## Common Variations

- **Top-k largest values** (Kth Largest in Array): min-heap of size k; `pq.poll()` at the end gives the k-th largest.
- **Top-k largest from a stream** (Kth Largest in Stream): maintain a persistent min-heap of size k; `pq.peek()` always returns the current k-th largest.
- **Top-k by frequency** (Top K Frequent Elements): first build a frequency map, then use a min-heap keyed by frequency.
- **Top-k by distance** (K Closest Points): use a max-heap of size k; evict the farthest point when the heap exceeds k.

## Common Mistakes

- **Using a max-heap when a min-heap is needed**: for top-k *largest*, use a *min*-heap. The min-heap acts as the gate that evicts the least competitive element.
- **Forgetting to handle the `pq.size() > k` eviction**: offer first, then check size and poll. Getting the order wrong breaks the invariant.
- **Comparator direction in multi-field sorting**: when using a lambda `(a, b) -> a - b`, confirm the subtraction direction for the specific min/max behaviour you need.
- **Using `pq.size() == k` as a condition to stop**: you should always offer every element and then conditionally poll — not skip elements.

## Why This Works

A binary heap is a complete binary tree stored in an array. Insert and remove-minimum each cost O(log k) because they involve at most log k swaps to restore the heap property. By capping the heap at size k, each operation is O(log k) rather than O(log n), giving O(n log k) total — significantly better than O(n log n) when k is small.

## When NOT to Use It

- When you need all n elements sorted — just use `Arrays.sort` (O(n log n), simpler).
- When k == n — a heap gives no advantage over sorting.
- When elements arrive with decreasing priority and you can process them greedily — a sort or scan suffices.
- When you need the result in sorted order — you still need to drain the heap (O(k log k)), which is fine but worth noting.

## Java Implementation Notes

```java
// Top-k largest (min-heap of size k)
PriorityQueue<Integer> minHeap = new PriorityQueue<>();  // natural order = min-heap
for (int num : nums) {
    minHeap.offer(num);
    if (minHeap.size() > k) minHeap.poll();  // evict smallest
}
return minHeap.peek();  // k-th largest

// Top-k by frequency
Map<Integer, Integer> freq = new HashMap<>();
for (int num : nums) freq.merge(num, 1, Integer::sum);

// min-heap ordered by frequency
PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> freq.get(a) - freq.get(b));
for (int key : freq.keySet()) {
    pq.offer(key);
    if (pq.size() > k) pq.poll();
}

// K closest points (max-heap of size k, compare by distance descending)
PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
    (a, b) -> (b[0]*b[0] + b[1]*b[1]) - (a[0]*a[0] + a[1]*a[1])
);
for (int[] point : points) {
    maxHeap.offer(point);
    if (maxHeap.size() > k) maxHeap.poll();
}
```

`map.merge(key, 1, Integer::sum)` is a concise way to increment a frequency counter — equivalent to `map.put(key, map.getOrDefault(key, 0) + 1)`.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Top-k from stream | Real-time leaderboard: maintain the top-k players by score as score updates arrive |
| Top-k most frequent | Most frequently accessed API endpoints from a rolling log window |
| K closest | Nearest service nodes by latency for load balancing |
| K-th value | Find the k-th percentile response time from a metrics stream |

## Related Problems

- [Kth Largest Element in an Array](../phase6_heap/215_kth_largest_element_in_an_array.md) — min-heap top-k
- [Kth Largest Element in a Stream](../phase6_heap/703_kth_largest_element_in_a_stream.md) — persistent heap for streaming
- [Top K Frequent Elements](../phase6_heap/347_top_k_frequent_elements.md) — frequency map + heap
- [K Closest Points to Origin](../phase6_heap/973_k_closest_points_to_origin.md) — max-heap by derived distance
