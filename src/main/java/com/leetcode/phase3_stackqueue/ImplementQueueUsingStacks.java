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