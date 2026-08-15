# Intersection of Two Arrays

## Problem
Given two integer arrays `nums1` and `nums2`, return an array of their intersection. Each element in the result must be unique and you may return the result in any order.

## Approach
We load all elements of the first array into a HashSet to remove duplicates and enable O(1) lookup. Then, we iterate through the second array and add any elements found in the first set into a second "intersection" set.

## Why It Works
Using a HashSet ensures elements are strictly unique. By storing the intersection results in a second set, we guarantee that multiple occurrences of an intersecting element in `nums2` are only outputted once.

## Complexity
- **Time:** O(n + m) — we iterate through both arrays once and set lookups take O(1) average time.
- **Space:** O(n + m) — in the worst case, all elements of `nums1` and the intersection are stored in memory.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.hashmap;

import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoArrays {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) set1.add(num);
        Set<Integer> intersect = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                intersect.add(num);
            }
        }
        int[] result = new int[intersect.size()];
        int i = 0;
        for (int num : intersect) {
            result[i++] = num;
        }
        return result;
    }
}
```
