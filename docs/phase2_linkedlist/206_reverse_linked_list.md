# Reverse Linked List

## Problem
Given the `head` of a singly linked list, reverse the list, and return the reversed list.

## Approach
We use three pointers: `prev` (initially null), `curr` (initially head), and `next` (used to temporarily store the rest of the list). In each step, we detach the `curr` node from the rest of the list and point it backwards to `prev`, then advance both pointers.

## Why It Works
Since singly linked lists only have forward pointers, we must manually reassign each node's `next` pointer to the node before it. Temporarily saving the original `next` node ensures we don't lose access to the remaining unreversed list.

## Complexity
- **Time:** O(n) — we traverse the linked list exactly once.
- **Space:** O(1) — only a few pointers are used for in-place reversal.

## Java Solution
```java
package com.leetcode.phase2_linkedlist;

import com.leetcode.common.ListNode;

public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
```
