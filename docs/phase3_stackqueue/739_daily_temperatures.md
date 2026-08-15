# Daily Temperatures

## Problem
Given an array of integers `temperatures` represents the daily temperatures, return an array `answer` such that `answer[i]` is the number of days you have to wait after the `i`th day to get a warmer temperature. If there is no future day for which this is possible, keep `answer[i] == 0` instead.

## Approach
We use a monotonically decreasing stack that stores the indices of temperatures we've seen but haven't found a warmer day for yet. As we iterate, if the current temperature is warmer than the temperature at the index stored on top of the stack, we pop the stack and calculate the difference in days.

## Why It Works
A decreasing monotonic stack perfectly captures the concept of "unresolved elements". An unresolved day is only resolved when a larger element is finally encountered. The stack guarantees that smaller elements pushed recently get resolved efficiently.

## Complexity
- **Time:** O(n) — each element is pushed to and popped from the stack at most once.
- **Space:** O(n) — the stack stores up to n indices.

## Java Solution
```java
package com.leetcode.phase3_stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int idx = stack.pop();
                res[idx] = i - idx;
            }
            stack.push(i);
        }
        return res;
    }
}
```
