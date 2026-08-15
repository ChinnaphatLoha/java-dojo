# Valid Palindrome

## Problem
A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Given a string `s`, return `true` if it is a palindrome, or `false` otherwise.

## Approach
We use a two-pointer approach, with one pointer starting at the beginning (`left`) and one at the end (`right`). We advance `left` and decrement `right` until they point to alphanumeric characters. Then, we compare the characters (case-insensitively). If they match, we continue inwards; if not, it's not a palindrome.

## Why It Works
By comparing characters from the outside in, we avoid the overhead of building a new filtered string or reversing it. The two pointers ensure we only process the string once and stop exactly in the middle.

## Complexity
- **Time:** O(n) — each character is visited at most once by the pointers.
- **Space:** O(1) — no auxiliary space is used; the checks are done in-place.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.string;

public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
```
