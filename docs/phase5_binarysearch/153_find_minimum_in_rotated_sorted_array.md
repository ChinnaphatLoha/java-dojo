# Find Minimum in Rotated Sorted Array

## Problem
Suppose an array of length `n` sorted in ascending order is rotated between `1` and `n` times. Given the sorted rotated array `nums` of unique elements, return the minimum element of this array.

## Approach
We use binary search. We compare the middle element `nums[mid]` to the rightmost element `nums[right]`. If `nums[mid] > nums[right]`, it means the smallest value must lie to the right of `mid`. Otherwise, the right half is properly sorted, meaning the smallest value is at `mid` or to its left.

## Why It Works
In a non-rotated or properly sorted subarray, the values always increase. The only place where values decrease is the rotation pivot, which contains the absolute minimum. Checking against `right` isolates this "drop off" point efficiently.

## Complexity
- **Time:** O(log n) — search space halves each iteration.
- **Space:** O(1) — constant auxiliary space.

## Java Solution
```java
package com.leetcode.phase5_binarysearch;

public class FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left = mid + 1;
            else right = mid;
        }
        return nums[left];
    }
}
```
