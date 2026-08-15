# Product of Array Except Self

## Problem
Given an integer array `nums`, return an array `answer` such that `answer[i]` is equal to the product of all the elements of `nums` except `nums[i]`. You must write an algorithm that runs in O(n) time and without using the division operation.

## Approach
We can break the problem down into computing the product of all elements to the left of `i` and the product of all elements to the right of `i`. The final answer for `i` is the multiplication of these two values. We compute the left products directly into the result array, and then we do a second pass from right to left, accumulating the right product on the fly.

## Why It Works
By keeping a running product from the left and a running product from the right, we avoid recomputing prefix and suffix products. Computing this dynamically on the array saves auxiliary space while satisfying the O(n) time constraint.

## Complexity
- **Time:** O(n) — two linear passes over the array.
- **Space:** O(1) — excluding the output array, we only use a single variable to track the running right product.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        res[0] = 1;
        for (int i = 1; i < n; i++) {
            res[i] = res[i - 1] * nums[i - 1];
        }
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= right;
            right *= nums[i];
        }
        return res;
    }
}
```
