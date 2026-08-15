# Search Insert Position

## Problem
Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

## Approach
We use standard binary search. The `left` pointer starts at 0 and the `right` pointer starts at `nums.length - 1`. When `nums[mid]` is less than `target`, we know the insertion point must be strictly after `mid`, so we move `left` to `mid + 1`. If `target` is not found, `left` will eventually cross `right` and point exactly to the correct insertion index.

## Why It Works
The binary search invariant guarantees that when the loop finishes (i.e., `left > right`), `left` will indicate the first element that is greater than the target. This makes it the exact index where the target should be inserted to maintain sorted order.

## Complexity
- **Time:** O(log n) — the search space is divided in half repeatedly.
- **Space:** O(1) — operates entirely in-place.

## Java Solution
```java
package com.leetcode.phase5_binarysearch;

public class SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return left;
    }
}
```
