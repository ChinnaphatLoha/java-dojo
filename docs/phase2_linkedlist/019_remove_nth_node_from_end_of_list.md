# Remove Nth Node From End of List

## Problem
Given the `head` of a linked list, remove the `n`th node from the end of the list and return its head.

## Approach
We use a dummy node pointing to the head, and two pointers (`slow` and `fast`). We advance the `fast` pointer by `n + 1` steps. Then, we advance both pointers uniformly until the `fast` pointer reaches the end. At this point, the `slow` pointer is exactly one node before the target node to be removed.

## Why It Works
By giving the fast pointer an `n + 1` head start, we ensure the gap between `slow` and `fast` is strictly `n + 1` nodes. When `fast` falls off the end of the list, `slow` is perfectly positioned at the node immediately preceding the target, enabling straightforward removal.

## Complexity
- **Time:** O(n) — single pass through the list.
- **Space:** O(1) — strictly in-place with a few pointers.

## Java Solution
```java
package com.leetcode.phase2_linkedlist;

import com.leetcode.common.ListNode;

public class RemoveNthNodeFromEndOfList {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy;
        ListNode fast = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
```
