# Majority Element

## Problem
Given an array `nums` of size `n`, return the majority element. The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

## Approach
We use the Boyer-Moore Voting Algorithm. We maintain a `candidate` and a `count`. When the count drops to zero, we pick the current number as the new candidate. If the current number matches the candidate, we increment the count; otherwise, we decrement it.

## Why It Works
Since the majority element appears more than `n/2` times, it will always survive the cancellation process. Every time we encounter two different elements, we pair them up and discard them. Eventually, only the majority element will have a net positive count.

## Complexity
- **Time:** O(n) — we pass through the array exactly once.
- **Space:** O(1) — we only use two variables for the state.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.array;

public class MajorityElement {
    public int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;
        for (int num : nums) {
            if (count == 0) candidate = num;
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
```
