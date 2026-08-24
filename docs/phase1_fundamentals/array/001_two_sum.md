# Two Sum

## Problem
Given an array of integers `nums` and an integer `target`, return the indices of the two numbers such that they add up to `target`. You may assume each input has exactly one solution, and you cannot use the same element twice.

## Approach
Instead of checking every pair (which takes O(n²)), we iterate through the array once. We use a HashMap to map each number to its index. For each element, we check if its complement (`target - nums[i]`) exists in the map.

## Why It Works
The HashMap allows for O(1) average time lookups. Since we check the map before adding the current element, we never use the same element twice, and we guarantee finding the pair as soon as the second element of the pair is processed.

## Complexity
- **Time:** O(n) — each element is processed at most once.
- **Space:** O(n) — the HashMap can store up to n elements in the worst case.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int comp = target - nums[i];
            if (map.containsKey(comp)) {
                return new int[]{map.get(comp), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}
```

## Pattern

[HashMap Lookup](../../patterns/hashmap_lookup.md) — complement lookup, store index alongside key.

## Recognition

The problem asks you to find two values that sum to a target. A brute-force solution checks all pairs in O(n²). The key observation: when you are at element `nums[i]`, you already know exactly what value you need — `target - nums[i]`. If that value exists somewhere to the left of `i`, the pair is found. This is a "previously seen value satisfying a relationship with the current value" signal — the HashMap pattern.

The reason a `HashSet` is insufficient here: you don't just need to know *whether* the complement exists, you need its **index**. That paired data (value → index) is what a `HashMap` provides.

## Mental Model

> "Before adding the current element, ask: has its complement already been seen? Store value → index so you can answer in O(1)."

## Invariant

At iteration `i`, the map contains `{nums[j] → j}` for all `j < i`. The current element has not yet been inserted, which guarantees that if `nums[i] == nums[j]` for some `j < i`, they are treated as distinct elements and the correct indices are returned.

## Why Not Other Approaches?

- **Brute force (two nested loops)**: O(n²) time. Correct, but the problem constraint of returning indices in O(n) rules it out.
- **Sorting + two pointers**: O(n log n) and achieves O(1) space, but sorting destroys the original indices. You'd need to track original positions separately, adding complexity without a gain over the HashMap approach.
- **HashSet instead of HashMap**: loses the index information needed for the result.

## Production Translation

- **Transaction reconciliation**: given a list of financial amounts, find two that sum to an expected total — e.g., a split payment that should equal a recorded transfer.
- **Event correlation**: find two log events whose durations or IDs sum to a known value.
- **Inventory matching**: find two SKUs whose quantities together fill an order exactly.

## Java Translation

- `Map<Integer, Integer>` — `HashMap<Integer, Integer>` maps value to index
- `map.containsKey(comp)` — O(1) average lookup
- `map.get(comp)` — O(1) retrieval of the paired index
- `map.put(nums[i], i)` — always insert *after* the lookup to avoid self-matching

## Recall Questions

1. What pattern does Two Sum use, and what is the clue in the problem statement that reveals it?
2. Why is the element inserted into the map *after* the lookup, not before?
3. What does the map store as its key, and what does it store as its value? Why not the other way around?
4. Why can't you use a `HashSet` instead of a `HashMap` here?
5. What is the time complexity, and what operation gives you the O(1) at the heart of it?
6. What real-world backend problem has the same shape as Two Sum?
