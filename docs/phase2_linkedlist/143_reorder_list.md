# Reorder List

## Problem
You are given the head of a singly linked-list. The list can be represented as:
`L0 → L1 → … → Ln-1 → Ln`
Reorder the list to be on the following form:
`L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → …`

## Approach
This problem can be decomposed into three standard subproblems:
1. Find the middle of the linked list (using fast and slow pointers).
2. Reverse the second half of the list.
3. Merge the two halves by alternating their nodes.

## Why It Works
The problem implicitly asks us to pick elements alternately from the start and the end. Since finding elements from the end iteratively is O(n²), reversing the back half in-place grants us forward iterators from both ends, allowing O(n) interweaving.

## Complexity
- **Time:** O(n) — traversing, reversing, and merging are all linear operations.
- **Space:** O(1) — the restructuring occurs strictly in-place.

## Java Solution
```java
package com.leetcode.phase2_linkedlist;

import com.leetcode.common.ListNode;

public class ReorderList {
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode prev = null, curr = slow.next;
        slow.next = null;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        ListNode p1 = head, p2 = prev;
        while (p2 != null) {
            ListNode next1 = p1.next;
            ListNode next2 = p2.next;
            p1.next = p2;
            p2.next = next1;
            p1 = next1;
            p2 = next2;
        }
    }
}
```
