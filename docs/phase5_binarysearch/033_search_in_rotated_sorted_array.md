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

## Pattern

[Binary Search](../../patterns/binary_search.md) — adapted for rotated sorted array by identifying the sorted half at each step.

## Recognition

The input array was originally sorted but has been rotated at an unknown pivot. It still retains sorted order within each half. The problem asks for a value lookup in O(log n). The classic binary search invariant ("one side is definitively wrong") still holds — you just need one extra step to identify *which* side is sorted before deciding which half to discard.

The signal: sorted (or partially sorted) input + O(log n) target lookup.

## Mental Model

> "One of the two halves [left..mid] or [mid..right] is always fully sorted. Identify which, check if the target falls in that sorted half, search it if yes, search the other half if no."

## Invariant

At every step, the target, if present, is within `[left, right]`. One of the two halves defined by `mid` is always fully sorted — this is guaranteed by the rotated sorted array structure. Comparing `nums[left]` to `nums[mid]` determines which half is sorted.

## Why Not Other Approaches?

- **Linear scan**: O(n). Always correct, but the sorted structure allows O(log n).
- **Find pivot first, then binary search**: two-phase approach — find the rotation index, then binary search the correct segment. O(log n) total but more code. The single-pass approach here handles both in one loop.
- **HashSet**: O(n) space and O(n) time to build. Correct but ignores the sorted structure entirely.

## Production Translation

- **Versioned config lookup**: find a config key in a version history that has a "wraparound" due to version numbering resets.
- **Circular buffer search**: locate an element in a time-series circular buffer where the head may be in the middle of the underlying array.

## Java Translation

- `nums[left] <= nums[mid]` — determines the left half is sorted (use `<=` to handle duplicates correctly in variant problems)
- `target >= nums[left] && target < nums[mid]` — target is in the sorted left half
- Standard `left = mid + 1` / `right = mid - 1` pointer adjustments

## Recall Questions

1. How do you determine which half of the array is fully sorted at each step?
2. Once you know which half is sorted, how do you decide which half to search?
3. Why do you check `nums[left] <= nums[mid]` rather than `nums[mid] <= nums[right]`?
4. What happens if the pivot is exactly at `mid`?
5. What is the time complexity, and does rotation affect it?
