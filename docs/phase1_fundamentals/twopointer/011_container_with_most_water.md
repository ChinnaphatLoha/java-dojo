# Container With Most Water

## Problem
You are given an integer array `height` of length `n`. There are `n` vertical lines drawn such that the two endpoints of the `i`th line are `(i, 0)` and `(i, height[i])`. Find two lines that together with the x-axis form a container, such that the container contains the most water.

## Approach
We start with two pointers at the widest possible container (`left` at 0, `right` at n-1). The area is constrained by the shorter line. To potentially find a larger area, we must keep the taller line and move the pointer of the shorter line inwards.

## Why It Works
The area is `min(height[left], height[right]) * width`. Moving the taller line inwards would strictly decrease the area (since width decreases and the height cannot exceed the shorter line). Moving the shorter line is the only way to possibly encounter a taller line that offsets the loss in width.

## Complexity
- **Time:** O(n) — we check each line at most once as the pointers converge.
- **Space:** O(1) — constant auxiliary space.

## Java Solution
```java
package com.leetcode.phase1_fundamentals.twopointer;

public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int max = 0, left = 0, right = height.length - 1;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            max = Math.max(max, area);
            if (height[left] < height[right]) left++;
            else right--;
        }
        return max;
    }
}
```
