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