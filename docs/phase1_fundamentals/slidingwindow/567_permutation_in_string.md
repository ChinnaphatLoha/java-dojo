# Permutation in String

## Problem
Given two strings `s1` and `s2`, return `true` if `s2` contains a permutation of `s1`, or `false` otherwise.

## Approach
A permutation of `s1` must have the exact same character frequencies and the same length. We maintain a frequency count of `s1` and a sliding window of length `s1.length()` on `s2`. Instead of checking substrings explicitly, we dynamically update a rolling frequency map and check if it matches the target frequency map.

## Why It Works
By mapping this to a frequency comparison, we eliminate the need to generate permutations. The sliding window naturally maintains the exact size of `s1`, making it O(1) to transition the window state by removing the old character and adding the new character.

## Complexity
- **Time:** O(n) — where n is the length of `s2`. Checking if the arrays match takes O(26) = O(1).
- **Space:** O(1) — storing character frequencies requires fixed array sizes (26).

## Java Solution
```java
package com.leetcode.phase1_fundamentals.slidingwindow;

public class PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        int[] counts = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            counts[s1.charAt(i) - 'a']++;
            counts[s2.charAt(i) - 'a']--;
        }
        if (isZero(counts)) return true;
        for (int i = s1.length(); i < s2.length(); i++) {
            counts[s2.charAt(i) - 'a']--;
            counts[s2.charAt(i - s1.length()) - 'a']++;
            if (isZero(counts)) return true;
        }
        return false;
    }
    private boolean isZero(int[] counts) {
        for (int count : counts) if (count != 0) return false;
        return true;
    }
}
```
