# Linked List Cycle

## Problem
Given `head`, the head of a linked list, determine if the linked list has a cycle in it.

## Approach
We use Floyd's Cycle-Finding Algorithm (Fast and Slow Pointers). We initialize a `slow` pointer that moves one step at a time, and a `fast` pointer that moves two steps at a time. If there is a cycle, the fast pointer will eventually overlap with the slow pointer.

## Why It Works
If a cycle exists, the fast pointer will loop back and close the distance to the slow pointer by 1 node per step. They are guaranteed to meet. If there is no cycle, the fast pointer will reach the end (`null`).

## Complexity
- **Time:** O(n) — in the worst case, the pointers traverse the list proportional to its length before meeting.
- **Space:** O(1) — only two pointers are used.

## Java Solution
```java
package com.leetcode.phase2_linkedlist;

import com.leetcode.common.ListNode;

public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}
```
