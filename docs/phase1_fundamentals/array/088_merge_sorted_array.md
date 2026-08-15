# Merge Sorted Array

## Problem
You are given two integer arrays `nums1` and `nums2`, sorted in non-decreasing order, and two integers `m` and `n`, representing the number of elements in `nums1` and `nums2` respectively. Merge `nums1` and `nums2` into a single array sorted in non-decreasing order in-place within `nums1`.

## Approach
We use three pointers starting from the end of the arrays. Since `nums1` has enough space at the end to hold all elements, we place the largest remaining elements at the back of `nums1`, moving backwards.

## Why It Works
Merging from the front would require shifting elements in `nums1`, leading to an O(n²) solution. By filling `nums1` from the back, we avoid overwriting any of the original `m` elements before they are evaluated.

## Complexity
- **Time:** O(m + n) — each element from both arrays is processed exactly once.
- **Space:** O(1) — all modifications are performed in-place.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

public class MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int p = m + n - 1;
        while (p2 >= 0) {
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[p--] = nums1[p1--];
            } else {
                nums1[p--] = nums2[p2--];
            }
        }
    }
}
```
