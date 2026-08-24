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

## Pattern

[Sliding Window](../../patterns/sliding_window.md) — dynamic shrinking window with a set tracking unique characters.

## Recognition

The problem asks for the longest *contiguous* substring satisfying a uniqueness constraint. "Longest contiguous subarray/substring with a property" is the primary signal for a sliding window. The constraint (no repeating characters) changes monotonically: as the window grows, it only becomes more likely to violate uniqueness. Shrinking from the left restores validity. This monotonic property is what makes sliding window applicable.

## Mental Model

> "Expand the right boundary greedily. When the window becomes invalid (duplicate found), shrink from the left until it's valid again. Each element is added and removed at most once."

## Invariant

The window `[left, right]` always contains only distinct characters. The maximum length seen across all valid windows is tracked throughout.

## Why Not Other Approaches?

- **Brute force (all substrings)**: O(n²) or O(n³). Generates every substring and checks for duplicates. Correct but O(n) is achievable.
- **HashMap instead of HashSet**: a `HashMap<Character, Integer>` storing the last-seen index of each character allows jumping `left` directly to `lastSeen[c] + 1` rather than shrinking one step at a time. This is an optimization of the same pattern, not a different approach.

## Production Translation

- **Rate limiting**: find the longest sequence of time intervals within which no event type repeats.
- **Log deduplication window**: determine the maximum span of log lines where all log types are unique (for anomaly detection).
- **Token stream validation**: find the longest valid prefix of a token stream where no token type repeats.

## Java Translation

- `Set<Character> set = new HashSet<>()` — O(1) add/remove/contains for the window
- For ASCII input, `int[128]` or `int[26]` is faster: `freq[c - 'a']` avoids boxing
- `right - left + 1` — current window size

## Recall Questions

1. What property of the constraint makes sliding window applicable here?
2. What does the window invariant say? What must always be true about the characters in `[left, right]`?
3. Why are `left` and `right` each traversed at most once, giving O(n) total?
4. How would you modify this solution if you needed to track the starting index of the longest substring, not just its length?
5. What real-world problem has the same structure as this problem?
