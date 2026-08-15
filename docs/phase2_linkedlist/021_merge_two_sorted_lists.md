# Merge Two Sorted Lists

## Problem
You are given the heads of two sorted linked lists `list1` and `list2`. Merge the two lists into one sorted list. The list should be made by splicing together the nodes of the first two lists. Return the head of the merged linked list.

## Approach
We create a `dummy` node to act as the preceding node of our newly merged list, making edge cases trivial. Using a `curr` pointer, we traverse both lists, repeatedly linking `curr.next` to the node with the smaller value and advancing the respective list pointer. Once one list is exhausted, we append the remaining elements of the other list.

## Why It Works
Since both input lists are already sorted, we only ever need to compare their heads to determine the absolute smallest remaining element. Appending the remainder handles lists of different lengths perfectly since the remainder is also strictly sorted.

## Complexity
- **Time:** O(n + m) — we traverse each node of both lists at most once.
- **Space:** O(1) — the lists are merged in-place by rewiring existing nodes.

## Java Solution
```java
package com.leetcode.phase2_linkedlist;

import com.leetcode.common.ListNode;

public class MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        curr.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }
}
```
