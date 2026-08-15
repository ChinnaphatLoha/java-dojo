# Valid Parentheses

## Problem
Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid. Open brackets must be closed by the same type of brackets, and in the correct order.

## Approach
We use a Stack. When we encounter an opening bracket, we push the corresponding closing bracket onto the stack. When we encounter a closing bracket, we check if it matches the top of the stack. 

## Why It Works
A stack enforces the Last-In-First-Out (LIFO) property, which perfectly maps to the nested structure of valid brackets. The most recently opened bracket must be the first one to close.

## Complexity
- **Time:** O(n) — we iterate through the string exactly once.
- **Space:** O(n) — in the worst case (e.g., all opening brackets), the stack will store all n elements.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.string;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '{') stack.push('}');
            else if (c == '[') stack.push(']');
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }
}
```
