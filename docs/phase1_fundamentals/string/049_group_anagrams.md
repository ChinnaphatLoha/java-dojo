# Group Anagrams

## Problem
Given an array of strings `strs`, group the anagrams together. You can return the answer in any order.

## Approach
We categorize strings by treating the sorted version of the string as a key. We iterate over the input array, sort each string's characters, and use this sorted string as a key in a HashMap. The map values are lists of the original strings.

## Why It Works
By definition, anagrams contain the exact same characters in different orders. Sorting the characters normalizes them into an identical representation, allowing us to seamlessly group them using the map.

## Complexity
- **Time:** O(N * K log K) — where N is the number of strings and K is the maximum length of a string. We sort each string to form the map key.
- **Space:** O(N * K) — for storing the string groups in the HashMap and building the answer.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.string;

import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
```
