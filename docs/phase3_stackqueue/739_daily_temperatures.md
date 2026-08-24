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

## Pattern

[Monotonic Stack](../../patterns/monotonic_stack.md) — decreasing stack of indices; each element waits for the next greater value.

## Recognition

The problem asks: for each position, how many steps forward until a larger value appears? This "next greater element" shape is the canonical monotonic stack signal. The brute-force approach scans forward from every position — O(n²). The insight is that elements are "waiting" for their answer. When a larger element arrives, it resolves all waiting elements it beats. A stack, processed in LIFO order, efficiently resolves them without any re-scanning.

## Mental Model

> "Push each index onto a stack. When a new temperature is warmer than the temperature at the top of the stack, the top's question is answered. Pop it and record the distance."

## Invariant

The stack always stores indices in decreasing order of their temperatures. Every index on the stack represents a day whose "days until warmer" has not yet been determined. When the stack is empty after the loop, any remaining indices have no future warmer day (answer = 0).

## Why Not Other Approaches?

- **Brute force nested loop**: O(n²). For each day, scan forward to find the next warmer day. Correct but unnecessary.
- **HashMap-based**: does not help here — the relationship is ordinal (next position satisfying a condition), not a value-based complement lookup.
- **Two passes**: possible in some "next greater" variants, but not necessary here; the single-pass stack achieves O(n).

## Production Translation

- **Alert escalation**: given a time series of metric values, find how many time steps until the next value exceeds the current alert threshold.
- **Deadline tracking**: for each task in a queue, find how many items must be processed before a higher-priority item arrives.
- **Price spike detection**: in a stock or commodity price series, find the number of days until the next price spike above the current day.

## Java Translation

- `Deque<Integer> stack = new ArrayDeque<>()` — use `push`/`pop`/`peek` for LIFO stack semantics
- Store **indices**, not values: `stack.push(i)`, then `temperatures[stack.peek()]` to get the value
- `i - idx` — the distance (number of days) from the resolved day to the current day

## Recall Questions

1. What is the problem shape that signals a monotonic stack?
2. What is stored on the stack — values or indices? Why?
3. What does it mean when you pop an index from the stack?
4. What property does the stack maintain throughout the algorithm (the monotonic invariant)?
5. Elements remaining in the stack after the loop — what is their answer, and why is it correct?
6. What is the time complexity, and why is it O(n) despite the nested while loop?
