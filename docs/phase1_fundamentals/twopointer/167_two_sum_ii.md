# Two Sum II - Input Array Is Sorted

## Problem
Given a 1-indexed array of integers `numbers` that is already sorted in non-decreasing order, find two numbers such that they add up to a specific `target` number. Return the indices of the two numbers.

## Approach
Since the array is sorted, we can use two pointers: one at the start (`left`) and one at the end (`right`). We sum the elements at these pointers. If the sum is greater than the target, we must decrement the `right` pointer to get a smaller sum. If the sum is smaller, we increment the `left` pointer to get a larger sum.

## Why It Works
The sorted nature of the array guarantees that moving the `left` pointer strictly increases the sum and moving the `right` pointer strictly decreases the sum. This safely eliminates impossible pairs and finds the exact solution without brute-forcing.

## Complexity
- **Time:** O(n) — each element is visited at most once by the pointers.
- **Space:** O(1) — only two pointers are used.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.twopointer;

public class TwoSumII {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left + 1, right + 1};
            else if (sum < target) left++;
            else right--;
        }
        return new int[]{};
    }
}
```
