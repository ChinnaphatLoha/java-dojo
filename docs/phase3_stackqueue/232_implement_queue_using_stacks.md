# Implement Queue using Stacks

## Problem
Implement a first in first out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue (`push`, `peek`, `pop`, and `empty`).

## Approach
We maintain two stacks: an input stack (`s1`) and an output stack (`s2`). When enqueuing, we push directly to `s1`. When dequeuing or peeking, if `s2` is empty, we pop everything from `s1` and push it into `s2`. This strictly reverses the LIFO order to FIFO order.

## Why It Works
Stack operations reverse order once. Reversing the order twice (first when pushing to s1, second when transferring to s2) restores the original input sequence. Since elements stay in `s2` until consumed, the amortized cost per element is minimal.

## Complexity
- **Time:** Amortized O(1) for `pop` and `peek`, strictly O(1) for `push` and `empty`.
- **Space:** O(n) — to store all elements in the stacks.

## Java Solution
```java
package com.leetcode.phase3_stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class ImplementQueueUsingStacks {
    private Deque<Integer> s1, s2;
    public ImplementQueueUsingStacks() {
        s1 = new ArrayDeque<>();
        s2 = new ArrayDeque<>();
    }
    public void push(int x) { s1.push(x); }
    public int pop() {
        if (s2.isEmpty()) transfer();
        return s2.pop();
    }
    public int peek() {
        if (s2.isEmpty()) transfer();
        return s2.peek();
    }
    public boolean empty() { return s1.isEmpty() && s2.isEmpty(); }
    private void transfer() {
        while (!s1.isEmpty()) s2.push(s1.pop());
    }
}
```
