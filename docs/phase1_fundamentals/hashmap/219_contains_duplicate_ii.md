# Contains Duplicate II

## Problem
Given an integer array `nums` and an integer `k`, return `true` if there are two distinct indices `i` and `j` in the array such that `nums[i] == nums[j]` and `abs(i - j) <= k`.

## Approach
We use a HashMap to map each value to its most recent index. As we iterate, if we find a value already in the map and the difference between the current index and the stored index is less than or equal to `k`, we return true.

## Why It Works
Since we process the array left-to-right, storing the most recent index of a value guarantees that if the distance condition `abs(i - j) <= k` can be met, it will be met by comparing with the immediate prior occurrence.

## Complexity
- **Time:** O(n) — we traverse the array once, with O(1) map lookups.
- **Space:** O(n) — the HashMap can store up to n elements.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.hashmap;

import java.util.HashMap;
import java.util.Map;

public class ContainsDuplicateII {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) {
                return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }
}
```
