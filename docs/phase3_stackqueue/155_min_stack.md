# Min Stack

## Problem
Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.

## Approach
We use a standard stack implementation, but instead of storing just the elements, we store pairs of `[value, current_minimum]`. When pushing a new value, the current minimum is the minimum of the new value and the current minimum at the top of the stack.

## Why It Works
By embedding the historical minimum state directly into the pushed elements, we avoid needing to recalculate or search the stack for the new minimum when a small value is popped. The stack nature naturally unwinds the minimum state back to what it was before the item was pushed.

## Complexity
- **Time:** O(1) — all operations (`push`, `pop`, `top`, `getMin`) complete in constant time.
- **Space:** O(n) — we store up to n elements with their corresponding minimums.

## Java Solution
```java
package com.leetcode.phase3_stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class MinStack {
    private Deque<int[]> stack;
    public MinStack() { stack = new ArrayDeque<>(); }
    public void push(int val) {
        if (stack.isEmpty()) stack.push(new int[]{val, val});
        else stack.push(new int[]{val, Math.min(val, stack.peek()[1])});
    }
    public void pop() { stack.pop(); }
    public int top() { return stack.peek()[0]; }
    public int getMin() { return stack.peek()[1]; }
}
```
