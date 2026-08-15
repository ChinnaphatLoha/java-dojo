# Longest Substring Without Repeating Characters

## Problem
Given a string `s`, find the length of the longest substring without repeating characters.

## Approach
We use a dynamic sliding window bounded by `left` and `right` pointers. We iterate `right` through the string, adding characters to a HashSet. If a character is already in the set, we increment `left` and remove characters from the set until the duplicate is gone. We update the maximum length at each valid step.

## Why It Works
When we encounter a duplicate at `right`, any valid substring ending at `right` must start strictly after the previous occurrence of that character. Removing from the left naturally restores the unique property of the window without restarting the search.

## Complexity
- **Time:** O(n) — both `left` and `right` pointers traverse the string at most once.
- **Space:** O(min(n, m)) — where m is the alphabet size, as the HashSet stores unique characters within the window.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.slidingwindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeating {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, max = 0;
        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left++));
            }
            set.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}
```
