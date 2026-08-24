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

## Pattern

[Dynamic Programming](../../patterns/dynamic_programming.md) — unbounded knapsack / minimum cost bottom-up DP.

## Recognition

The problem asks for the *minimum number* of items (coins) to reach a target (amount), where items can be reused (unbounded). This is a classic optimization problem with a target you need to "reach" using available "steps." The key recognition signal: the answer at any amount `a` depends on the answers at smaller amounts — specifically, `a - coin` for each available coin. Overlapping subproblems are obvious: to solve amount 10, you need amount 7, which needs amount 4, etc., and these are shared across many combinations.

## Mental Model

> "Build the minimum-coins solution for every amount from 0 to target. At each amount, try every coin and take the minimum."

`dp[a] = min over all coins c of (1 + dp[a - c])` where `a - c >= 0`.

## Invariant

When computing `dp[a]`, all values `dp[0]` through `dp[a-1]` are already finalized and optimal. The sentinel value `amount + 1` acts as "infinity" for unreachable amounts — never mistaken for a valid minimum.

## Why Not Other Approaches?

- **Greedy (always take the largest coin)**: fails in general. Counterexample: coins = [1, 3, 4], amount = 6. Greedy: 4+1+1 = 3 coins. Optimal: 3+3 = 2 coins.
- **Recursive without memoization**: exponential time — the same subproblem is solved repeatedly.
- **BFS on the amount graph**: valid and equivalent to DP. Each amount is a node; a coin is an edge of cost 1. BFS finds shortest path in O(amount × coins). Equivalent complexity to DP.

## Production Translation

- **Minimum operations**: find the minimum number of API calls or database queries needed to reach a target state.
- **Denomination breakdown**: given a set of available transaction denominations, find the minimum number of transactions to reach a required payment amount.
- **Resource allocation**: minimize the number of service instances of given sizes needed to satisfy a resource requirement.

## Java Translation

- `int[] dp = new int[amount + 1]` — DP table indexed by amount
- `Arrays.fill(dp, amount + 1)` — sentinel initialization representing "unreachable"
- `dp[0] = 0` — base case: zero coins to make zero
- `dp[a] = Math.min(dp[a], 1 + dp[a - coin])` — transition

## Recall Questions

1. What is `dp[i]` defined to represent? State it precisely.
2. Why is the DP table initialized with `amount + 1` rather than 0 or `Integer.MAX_VALUE`?
3. What are the base cases, and why?
4. Why doesn't a greedy approach work for this problem?
5. If a coin denomination equals the amount, what does `dp[amount]` equal after that transition?
6. What real production scenario has the same minimum-operations-to-reach-target shape?
