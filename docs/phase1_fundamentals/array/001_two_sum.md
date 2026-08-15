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
