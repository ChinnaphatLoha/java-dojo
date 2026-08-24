# Contains Duplicate

## Problem
Given an integer array `nums`, return `true` if any value appears at least twice in the array, and return `false` if every element is distinct.

## Approach
We use a HashSet to keep track of the elements we have seen so far as we iterate through the array. If `set.add(num)` returns false, it means the element is already in the set, signaling a duplicate.

## Why It Works
HashSets provide constant-time average complexity for lookup and insertion. As soon as an element is observed a second time, the insertion failure immediately identifies the duplicate condition.

## Complexity
- **Time:** O(n) — iterating the array once, with O(1) expected time for HashSet operations.
- **Space:** O(n) — in the worst case (all unique elements), the HashSet will store n elements.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.hashmap;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) return true;
        }
        return false;
    }
}
```

## Pattern

[HashSet Membership](../../patterns/hashset_membership.md) — duplicate detection using `add()` return value.

## Recognition

The problem asks whether any value appears more than once. There is no need to remember *where* a value was seen — only *whether* it was seen. That eliminates the need for a `HashMap`. The question is purely "have I seen this element before?" which is exactly what a `HashSet` answers in O(1).

The decisive clue: the problem asks for a boolean answer about membership, not for an index or a count.

## Mental Model

> "Insert each element into a set. If insertion fails (element already present), a duplicate exists."

`Set.add()` in Java returns `false` when the element is already in the set — a single-operation check and insert.

## Invariant

At each step, the set contains exactly the elements seen before the current position. Checking `set.add(num)` simultaneously tests for existence and inserts if absent — the invariant is maintained atomically.

## Why Not Other Approaches?

- **Sorting first**: O(n log n) time, O(1) or O(n) space. After sorting, duplicates are adjacent and detectable in one scan. Valid but slower than the HashSet approach.
- **Nested loops (brute force)**: O(n²). Correct but unnecessary.
- **HashMap instead of HashSet**: works, but `HashSet` is the right abstraction when no associated value needs to be stored. Using a `HashMap` here would be over-engineering.

## Production Translation

- **Idempotency check**: before processing an incoming request, verify its request ID has not been seen before to prevent duplicate side effects.
- **Event deduplication**: filter repeated events from a message queue before writing to a database.
- **Import validation**: check whether any row key in an uploaded CSV file appears more than once.

## Java Translation

- `Set<Integer> set = new HashSet<>()` — O(1) average add/contains
- `!set.add(num)` — returns `false` if already present; detects duplicate in one operation
- For a bounded domain (e.g., 0–n), a `boolean[]` array is faster and avoids boxing overhead

## Recall Questions

1. Why is `HashSet` preferable to `HashMap` for this problem?
2. What does `Set.add()` return when the element is already present, and how does the solution exploit this?
3. What is the time and space complexity?
4. What would the solution look like with sorting instead? Why is that approach less efficient?
5. Name a real production scenario with the same shape as Contains Duplicate.
