package com.leetcode.phase3_stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class EvaluateReversePolishNotation {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            if (token.equals("+")) stack.push(stack.pop() + stack.pop());
            else if (token.equals("-")) {
                int a = stack.pop();
                stack.push(stack.pop() - a);
            } else if (token.equals("*")) stack.push(stack.pop() * stack.pop());
            else if (token.equals("/")) {
                int a = stack.pop();
                stack.push(stack.pop() / a);
            } else stack.push(Integer.parseInt(token));
        }
        return stack.pop();
    }
}