# Search in Rotated Sorted Array

## Problem
There is an integer array `nums` sorted in ascending order (with distinct values), which is possibly rotated at an unknown pivot. Given the array `nums` after the possible rotation and an integer `target`, return the index of `target` if it is in `nums`, or `-1` if it is not in `nums`.

## Approach
Even though the array is rotated, one half of the array (split by `mid`) will always be strictly sorted. We identify which half is sorted by comparing `nums[left]` and `nums[mid]`. Then, we check if the `target` falls within the numeric boundaries of that sorted half. If it does, we search that half; otherwise, we search the unsorted half.

## Why It Works
A rotated sorted array still provides enough structure to perform binary search. By leveraging the sorted half, we can definitively determine whether the target is inside it or not, allowing us to safely discard half of the array at each step just like normal binary search.

## Complexity
- **Time:** O(log n) — we discard half of the array at every step.
- **Space:** O(1) — constant space for pointers.

## Java Solution
```java
package com.leetcode.phase5_binarysearch;

public class SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }
}
```
