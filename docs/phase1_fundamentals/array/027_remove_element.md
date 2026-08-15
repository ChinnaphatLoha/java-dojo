# Remove Element

## Problem
Given an integer array `nums` and an integer `val`, remove all occurrences of `val` in-place. The relative order of the elements may be changed. Return the number of elements in `nums` which are not equal to `val`.

## Approach
We use a two-pointer approach where a `reader` pointer iterates through the array and a `writer` pointer keeps track of where the next non-`val` element should be placed.

## Why It Works
By maintaining a separate index for valid elements, we can overwrite the array in-place. Elements equal to `val` are effectively skipped by the `writer` pointer, while the `reader` pointer continues to scan.

## Complexity
- **Time:** O(n) — the array is traversed exactly once.
- **Space:** O(1) — modifications are done in-place without auxiliary structures.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[index++] = nums[i];
            }
        }
        return index;
    }
}
```
