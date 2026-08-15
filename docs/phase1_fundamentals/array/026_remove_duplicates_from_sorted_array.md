# Remove Duplicates from Sorted Array

## Problem
Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. Return the number of unique elements.

## Approach
Since the array is sorted, duplicates will be adjacent. We use two pointers: a fast pointer to scan through the array and a slow pointer to track the position of the last unique element placed.

## Why It Works
When the fast pointer finds an element different from the element just placed at the slow pointer, it means we have discovered a new unique value. We place it at the next available position and advance the slow pointer.

## Complexity
- **Time:** O(n) — we iterate over the array exactly once.
- **Space:** O(1) — we only use pointers to modify the array in-place.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

public class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int index = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[index++] = nums[i];
            }
        }
        return index;
    }
}
```
