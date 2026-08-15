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
