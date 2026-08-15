# Longest Consecutive Sequence

## Problem
Given an unsorted array of integers `nums`, return the length of the longest consecutive elements sequence. You must write an algorithm that runs in O(n) time.

## Approach
We store all elements in a HashSet for O(1) lookups. To ensure O(n) total time, we only start building a sequence when we identify a "start" element. An element is a start if `num - 1` is not in the set. For each start element, we increment and count to find the full sequence length.

## Why It Works
By only starting the inner loop on numbers that do not have a left neighbor, we guarantee each number in a contiguous block is visited by the inner loop exactly once. This prevents redundant work and strictly bounds the time complexity to O(n).

## Complexity
- **Time:** O(n) — each element is inserted into the set once, and the inner loop processes each element at most once across the entire algorithm execution.
- **Space:** O(n) — the HashSet stores the entire array.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.hashmap;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);
        int longest = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 1;
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }
}
```
