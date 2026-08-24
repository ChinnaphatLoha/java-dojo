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

## Pattern

[Fast & Slow Pointer](../../patterns/fast_slow_pointer.md) — Floyd's cycle detection; fast pointer laps slow pointer if a cycle exists.

## Recognition

The problem involves a linked list and asks about cycles — a structural property that cannot be determined from a single linear scan without revisiting nodes. The signal: "detect a cycle" in a linked structure. A `HashSet` of visited nodes would work in O(n) space, but the fast/slow pointer achieves O(1) space.

The decisive clue: you need cycle detection in O(1) space, and the structure is a linked list (no random access to enable index tricks).

## Mental Model

> "Fast moves twice as fast as slow. If there's a cycle, fast laps slow and they meet. If there's no cycle, fast reaches null."

## Invariant

In each iteration: `slow` advances one node; `fast` advances two nodes. If `fast` or `fast.next` reaches null, the list is finite (no cycle). If `slow == fast` at any point after the start, they have met inside the cycle.

## Why Not Other Approaches?

- **HashSet of visited nodes**: O(n) space. Simpler to reason about but uses memory proportional to the list length. Valid when space is not a constraint.
- **Counting nodes**: if you know the expected length, you could detect anomalies — but you rarely know this in practice.
- **Modifying node values**: hack that mutates the structure and breaks with duplicate values.

## Production Translation

- **Dependency cycle detection**: detect circular references in a configuration or dependency chain where each node points to the next required resource.
- **State machine validation**: verify that a state transition graph for a workflow has no infinite loops.

## Java Translation

- `ListNode slow = head, fast = head` — both start at head
- Loop condition: `fast != null && fast.next != null` — check both before advancing
- `slow == fast` — reference equality (same object), not `.equals()` value equality

## Recall Questions

1. Why must `fast.next != null` be checked in addition to `fast != null`?
2. If the list has no cycle, where does `fast` end up, and why does the algorithm correctly return `false`?
3. Why do `slow` and `fast` necessarily meet inside the cycle (not just "near" each other)?
4. What is the space complexity, and why is it better than the `HashSet` approach?
5. What is the relationship between this problem and Middle of the Linked List?
