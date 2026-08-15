# Middle of the Linked List

## Problem
Given the `head` of a singly linked list, return the middle node of the linked list. If there are two middle nodes, return the second middle node.

## Approach
We use a slow and fast pointer approach. The `slow` pointer advances by one node, while the `fast` pointer advances by two nodes. When the `fast` pointer reaches the end of the list, the `slow` pointer will be exactly at the middle.

## Why It Works
Because the fast pointer travels exactly twice as fast as the slow pointer, the slow pointer covers exactly half the distance by the time the fast pointer completes the journey.

## Complexity
- **Time:** O(n) — a single pass through the list.
- **Space:** O(1) — only two pointer variables are used.

## Java Solution
```java
package com.leetcode.phase2_linkedlist;

import com.leetcode.common.ListNode;

public class MiddleOfTheLinkedList {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
```
