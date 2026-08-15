# Evaluate Reverse Polish Notation

## Problem
Evaluate the value of an arithmetic expression in Reverse Polish Notation (RPN). Valid operators are `+`, `-`, `*`, and `/`. Each operand may be an integer or another expression.

## Approach
We use a Stack. When a number is encountered, we push it onto the stack. When an operator is encountered, we pop the top two numbers, apply the operator, and push the result back onto the stack.

## Why It Works
RPN natively models the evaluation of syntax trees from the leaves upward. Operands are guaranteed to be prepared on the stack exactly when an operator is parsed, enforcing correct order of operations without parentheses.

## Complexity
- **Time:** O(n) — exactly one pass over the array of tokens.
- **Space:** O(n) — the stack stores up to n/2 + 1 numbers concurrently.

## Java Solution
```java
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
```
