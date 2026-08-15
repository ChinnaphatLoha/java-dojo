# Coin Change

## Problem
You are given an integer array `coins` representing coins of different denominations and an integer `amount` representing a total amount of money. Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return `-1`.

## Approach
We use a 1D DP array where `dp[i]` represents the minimum number of coins needed to make amount `i`. We initialize the array with a dummy large value (like `amount + 1`). For each amount from 1 to `amount`, we iterate through the available coins. If a coin fits (`i - coin >= 0`), we update `dp[i] = min(dp[i], 1 + dp[i - coin])`.

## Why It Works
The problem asks for an optimal substructure (minimum coins). By building the array from 1 up to `amount`, we guarantee that when we look back at `dp[i - coin]`, it already holds the optimal answer for that smaller sub-amount.

## Complexity
- **Time:** O(amount * len(coins)) — we have a nested loop iterating over every amount and every coin.
- **Space:** O(amount) — DP array storing the results up to the given amount.

## Java Solution
```java
package com.leetcode.phase9_dp;

import java.util.Arrays;

public class CoinChange {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (a - coin >= 0) {
                    dp[a] = Math.min(dp[a], 1 + dp[a - coin]);
                }
            }
        }
        return dp[amount] != amount + 1 ? dp[amount] : -1;
    }
}
```
