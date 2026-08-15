# Binary Search

## Problem
Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

## Approach
We use two pointers, `left` and `right`, to define a search space. We find the middle element. If it is the target, we return its index. If it is less than the target, we discard the left half. If it is greater, we discard the right half.

## Why It Works
Since the array is sorted, comparing the target to the middle element allows us to definitively eliminate half of the remaining search space at every step, making it extremely efficient for large inputs.

## Complexity
- **Time:** O(log n) — the search space is halved at each step.
- **Space:** O(1) — only a few pointers are tracked.

## Java Solution
```java
package com.leetcode.phase5_binarysearch;

public class BinarySearch {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}
```
