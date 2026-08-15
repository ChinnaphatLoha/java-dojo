# Best Time to Buy and Sell Stock

## Problem
You are given an array `prices` where `prices[i]` is the price of a given stock on the `i`th day. Return the maximum profit you can achieve from a single buy and sell transaction. If no profit can be achieved, return 0.

## Approach
We track the minimum price seen so far as we iterate through the array. For each day, we calculate the potential profit if we sold at the current price and bought at the tracked minimum price, updating the maximum profit accordingly.

## Why It Works
To maximize profit, we want to buy at the lowest possible price before selling at the current price. We never need to look ahead for buying; tracking the historical minimum as we progress guarantees we consider the optimal buy day for any given sell day.

## Complexity
- **Time:** O(n) — we process the array in a single pass.
- **Space:** O(1) — only integer variables are used for tracking state.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice;
            }
        }
        return maxProfit;
    }
}
```
