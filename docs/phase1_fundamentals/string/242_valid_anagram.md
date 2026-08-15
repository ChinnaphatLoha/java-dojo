# Valid Anagram

## Problem
Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

## Approach
Since the problem consists of lowercase English letters, we can use a frequency array of size 26. We iterate through both strings simultaneously (after verifying their lengths match), incrementing the count for the character in `s` and decrementing for `t`. Finally, we check if the entire array is filled with zeros.

## Why It Works
An anagram must have the exact same character frequencies. By incrementing and decrementing the same frequency array, any mismatch in character counts will leave non-zero values in the array.

## Complexity
- **Time:** O(n) — where n is the length of the string, as we do a single pass over the strings and a constant-time check over the array of size 26.
- **Space:** O(1) — the frequency array size is constant (26).

## Java Solution
```java
package com.leetcode.phase1_fundamentals.string;

public class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] counts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }
        for (int count : counts) {
            if (count != 0) return false;
        }
        return true;
    }
}
```
