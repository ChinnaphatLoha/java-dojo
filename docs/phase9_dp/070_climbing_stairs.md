# Climbing Stairs

## Problem
You are climbing a staircase. It takes `n` steps to reach the top. Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

## Approach
This is a classic Fibonacci sequence problem. To reach step `i`, you must have come from either step `i-1` or step `i-2`. Therefore, the number of ways to reach step `i` is the sum of ways to reach `i-1` and `i-2`. We can optimize the space to O(1) by only keeping track of the last two calculated steps instead of a full DP array.

## Why It Works
Dynamic programming relies on overlapping subproblems. The ways to reach the current step strictly depend on the results of the immediate two preceding steps, eliminating the need to re-evaluate entire recursive sub-trees.

## Complexity
- **Time:** O(n) — a single pass loop computes the values up to n.
- **Space:** O(1) — we only store two integers representing the previous two states.

## Java Solution
```java
package com.leetcode.phase9_dp;

public class ClimbingStairs {
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
```
