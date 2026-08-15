# Longest Common Prefix

## Problem
Write a function to find the longest common prefix string amongst an array of strings. If there is no common prefix, return an empty string `""`.

## Approach
We use horizontal scanning. We take the first string as our initial `prefix`. Then, we iterate through the remaining strings and repeatedly trim the `prefix` from the end until the current string starts with the `prefix`.

## Why It Works
The longest common prefix of a set of strings is the prefix of any one string. Trimming down the first string iteratively guarantees we shrink our candidate prefix to the largest valid prefix for all strings seen so far. 

## Complexity
- **Time:** O(S) — where S is the sum of all characters in all strings. In the worst case, all strings are identical.
- **Space:** O(1) — we only store a prefix string variable and don't require auxiliary data structures.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.string;

public class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }
}
```
