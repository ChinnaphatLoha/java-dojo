# House Robber

## Problem
You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed, but adjacent houses have security systems connected, and it will automatically contact the police if two adjacent houses were broken into on the same night. Given an integer array `nums` representing the amount of money of each house, return the maximum amount of money you can rob tonight without alerting the police.

## Approach
For every house, we have two choices: rob it (which means we must add its value to the maximum profit from two houses ago) or skip it (which means our profit remains the maximum profit from the previous house). The state transition is `dp[i] = max(dp[i-1], dp[i-2] + nums[i])`. We can optimize this to O(1) space using two variables.

## Why It Works
By dynamically building the optimal solution, we consider the best choice at each step given the constraints. We never need to retroactively alter our previous choices because the DP state inherently tracks the optimal non-adjacent subsets perfectly.

## Complexity
- **Time:** O(n) — single iteration over the array.
- **Space:** O(1) — two variables store the previous maximum profits.

## Java Solution
```java
package com.leetcode.phase9_dp;

public class HouseRobber {
    public int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int num : nums) {
            int temp = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = temp;
        }
        return prev1;
    }
}
```
