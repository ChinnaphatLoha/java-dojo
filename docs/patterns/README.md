# Pattern Index

This index maps each pattern to the problems in this repository that demonstrate it, the real-world scenarios that share the same shape, and the primary Java data structures involved.

Use this index to study one pattern end-to-end: read the pattern document, work through each linked problem, then challenge yourself with the corresponding scenario before looking at the answer.

---

## Patterns

| Pattern | Problems | Scenarios | Primary Java API |
|---------|----------|-----------|------------------|
| [HashMap Lookup](hashmap_lookup.md) | Two Sum, Contains Duplicate II, Group Anagrams | Payments, User Management | `HashMap` |
| [HashSet Membership](hashset_membership.md) | Contains Duplicate, Intersection of Two Arrays, Longest Consecutive Sequence | Payments, User Management | `HashSet` |
| [Two Pointer](two_pointer.md) | Two Sum II, 3Sum, Container With Most Water, Valid Palindrome, Remove Duplicates, Remove Element, Merge Sorted Array | — | primitive indices |
| [Sliding Window](sliding_window.md) | Longest Substring Without Repeating, Longest Repeating Character Replacement, Permutation in String | Logging (rate limiting) | `HashSet`, `int[]` |
| [Fast & Slow Pointer](fast_slow_pointer.md) | Linked List Cycle, Middle of Linked List, Remove Nth Node | — | `ListNode` |
| [Prefix / Suffix Scan](prefix_product.md) | Product of Array Except Self | — | `int[]` |
| [Monotonic Stack](monotonic_stack.md) | Daily Temperatures | Logging (alert escalation) | `ArrayDeque` |
| [Binary Search](binary_search.md) | Binary Search, Search Insert Position, Search in Rotated Sorted Array, Find Minimum in Rotated Sorted Array | E-Commerce (catalog search) | primitive indices |
| [Heap / Top-K](heap_top_k.md) | Kth Largest (array), Kth Largest (stream), Top K Frequent Elements, K Closest Points | E-Commerce (top products) | `PriorityQueue` |
| [Graph DFS / BFS](graph_dfs_bfs.md) | Number of Islands, Flood Fill, Rotting Oranges, Max Area of Island, Binary Tree Level Order Traversal | Data Processing (connected components) | `ArrayDeque`, recursion |
| [Dynamic Programming](dynamic_programming.md) | Climbing Stairs, House Robber, Coin Change, Longest Increasing Subsequence | Data Processing (optimal scheduling) | `int[]` |

---

## How to Use This Index

**Learning a new pattern:**
1. Open the pattern document and read the Core Idea, Recognition Signals, and Mental Model.
2. Work through the linked problems in order — easiest first.
3. After each problem, close the solution and reconstruct it from memory.
4. Open the linked scenario and work through the Recognition Challenge without looking at the Related Patterns section.

**Reviewing a pattern you've studied before:**
1. Open the pattern document and read only the Invariant and Mental Model.
2. Without reading the full solution, open the first linked problem and reconstruct the implementation from the Recall Questions alone.
3. If you can do that, move to the scenario.

**Adding a new pattern:**
See [How to Add a Pattern](../../README.md#how-to-add-a-new-pattern) in the root README.

---

## Pattern Relationships

Some problems combine two patterns. Where this happens, the problem document lists both and explains which is primary.

| Primary Pattern | Secondary Pattern | Example Problem |
|-----------------|-------------------|-----------------|
| Two Pointer | Sorting | 3Sum |
| Sliding Window | HashSet | Longest Substring Without Repeating |
| Graph DFS/BFS | Recursion | Number of Islands |
| Heap / Top-K | HashMap | Top K Frequent Elements |
| Monotonic Stack | Stack | Daily Temperatures |
