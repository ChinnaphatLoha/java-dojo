# Longest Increasing Subsequence

## Problem
Given an integer array `nums`, return the length of the longest strictly increasing subsequence.

## Approach
Instead of standard O(n²) DP, we use Patience Sorting combined with Binary Search to achieve O(n log n). We maintain an array `tails` where `tails[i]` stores the smallest tail of all increasing subsequences of length `i+1`. We iterate through `nums`: for each number, we use binary search to find its correct insertion point in `tails`. If it's larger than all elements, it extends the longest subsequence.

## Why It Works
The `tails` array remains strictly increasing. Keeping the smallest possible tail for each length ensures we have the highest possible chance of appending future numbers. Using binary search to find the replacement index guarantees we overwrite obsolete tails while preserving the valid increasing chain length.

## Complexity
- **Time:** O(n log n) — iterating n times and running binary search (log n) each time.
- **Space:** O(n) — for storing the tails array.

## Java Solution
```java
package com.leetcode.phase9_dp;

public class LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int x : nums) {
            int i = 0, j = size;
            while (i != j) {
                int m = (i + j) / 2;
                if (tails[m] < x) i = m + 1;
                else j = m;
            }
            tails[i] = x;
            if (i == size) size++;
        }
        return size;
    }
}
```
