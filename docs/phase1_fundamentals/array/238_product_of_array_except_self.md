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

## Pattern

[Prefix / Suffix Scan](../../patterns/prefix_product.md) — two-pass left and right accumulation without division.

## Recognition

The problem asks for `answer[i]` = product of all elements *except* `nums[i]`. The straightforward approach (divide the total product by `nums[i]`) is prohibited. The key observation: `answer[i] = product of everything to the left of i × product of everything to the right of i`. These two independent aggregates can each be computed in one linear pass.

The signal: each output element depends on all other input elements — specifically, everything before and after it. This symmetric dependency, when the aggregation is associative, is solved with two passes.

## Mental Model

> "Two passes: one left-to-right to accumulate prefix products into the output; one right-to-left to multiply in suffix products using a single running variable."

The output array serves double duty: it stores left products after the first pass, then has right products folded in during the second pass.

## Invariant

After the first pass: `result[i]` = product of `nums[0..i-1]` (exclusive). After the second pass: `result[i]` = product of `nums[0..i-1]` × product of `nums[i+1..n-1]` — i.e., the complete answer excluding `nums[i]`.

## Why Not Other Approaches?

- **Division approach**: O(n) and O(1) space, but prohibited by the problem, and fails when `nums` contains a zero (division by zero).
- **O(n²) brute force**: compute the product for each index by scanning all other elements. Correct but unnecessarily slow.
- **Separate prefix and suffix arrays**: correct and clear, but uses O(n) extra space. The solution compresses this to O(1) by reusing the output array and a single running variable.

## Production Translation

- **Per-service contribution excluding self**: compute each service's share of total latency excluding its own contribution (for normalization).
- **Rolling product with exclusion**: precompute prefix products for a time series so any range product can be computed in O(1).

## Java Translation

- `int[] res = new int[n]; res[0] = 1` — output array doubles as left-product accumulator
- First pass: `res[i] = res[i-1] * nums[i-1]`
- Second pass: `int right = 1; res[i] *= right; right *= nums[i]` (right to left)
- No division operator used; O(1) extra space excluding the output

## Recall Questions

1. What two quantities does `answer[i]` decompose into?
2. Why is the output array initialized with `res[0] = 1` (not `nums[0]`)?
3. What does `right` track during the second pass, and why does it update *after* applying to `res[i]`?
4. Why can't you use division to solve this problem in general?
5. What is the space complexity? Does the output array count toward it?
