# Longest Repeating Character Replacement

## Problem
You are given a string `s` and an integer `k`. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most `k` times. Return the length of the longest substring containing the same letter you can get.

## Approach
We maintain a sliding window and an array of character counts within that window. As we expand the window (`right`), we track the count of the most frequent character (`maxFreq`). If the length of the window minus `maxFreq` exceeds `k`, the window is invalid (requires too many replacements). We then shrink the window from the `left`.

## Why It Works
The replacements needed for a window to become homogeneous is exactly `window_length - maxFreq`. If this difference exceeds `k`, moving the `left` pointer is sufficient to restore validity. We don't even need to accurately decrement `maxFreq` when shrinking, as we only care about finding a window larger than our current max.

## Complexity
- **Time:** O(n) — the `right` pointer iterates through the string once, and `left` follows at most n times.
- **Space:** O(1) — a fixed size array of 26 integers is used.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.slidingwindow;

public class LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        int[] counts = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            counts[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, counts[s.charAt(right) - 'A']);
            if (right - left + 1 - maxFreq > k) {
                counts[s.charAt(left) - 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
```
