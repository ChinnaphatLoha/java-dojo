# Fast & Slow Pointer

## Core Idea

Place two pointers at the same starting position and advance them at different speeds — typically one step versus two steps per iteration. Because the faster pointer laps the slower one if a cycle exists, this technique detects cycles, finds midpoints, and locates distance-from-end positions in a single pass without extra memory.

## Recognition Signals

- The problem involves a linked list and asks about a cycle, midpoint, or node at a specific distance from the end.
- You need a O(1)-space solution on a structure that cannot be indexed directly.
- The phrase "detect a cycle" or "find the meeting point" appears.
- You need the node that is `k` steps from the end without knowing the total length.

## Mental Model

> "The fast pointer is always ahead. If there is a cycle, it will lap the slow pointer. If there is no cycle, it will fall off the end. The gap between them encodes structural information about the list."

For midpoint finding: when `fast` reaches the end, `slow` is at the middle. This works because `fast` travels twice as far.

## Invariant

- `slow` always points to a valid node (never null) during iteration.
- `fast` is always ahead of or equal to `slow`.
- If a cycle exists, `fast - slow` (in steps) decreases by 1 per iteration; they must meet within `cycle_length` iterations of the slow pointer entering the cycle.

## Typical Data Structures

No auxiliary data structures — only two `ListNode` references. The technique is entirely pointer-based.

```java
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
```

## Complexity

| | Typical |
|-|---------|
| Time | O(n) — fast pointer traverses the list at most twice |
| Space | O(1) — two pointers only |

Contrast with a `HashSet`-based cycle detection: O(n) time but also O(n) space.

## Common Variations

- **Cycle detection**: if `slow == fast` at any point after initialization, a cycle exists (Linked List Cycle).
- **Midpoint finding**: when `fast` reaches null, `slow` is at the middle node. On even-length lists, `slow` lands on the second of the two middle nodes (Middle of the Linked List).
- **Distance from end**: use two pointers with a fixed gap of `k` between them; advance both; when the front pointer reaches null, the back pointer is at position `k` from the end (Remove Nth Node From End).
- **Cycle entry point**: after detecting the meeting point, reset one pointer to `head` and advance both one step at a time; they meet at the cycle's entry node (not represented in this repo but a direct extension).

## Common Mistakes

- **Checking `fast == null` before `fast.next`**: always guard both in the while condition — `fast != null && fast.next != null` — because advancing `fast.next.next` on a null `fast.next` throws a NullPointerException.
- **Comparing pointers after the loop without checking if a cycle was found**: for cycle detection, only a mid-loop `slow == fast` check (not after the loop) confirms a cycle.
- **Off-by-one in gap-based variant**: to remove the nth node from the end, the gap between front and back must be exactly `n` before you start advancing both. Verify by dry-running with a short list.

## Why This Works

If there is no cycle, the fast pointer reaches null in O(n/2) iterations. If there is a cycle, the fast pointer enters the cycle and begins to close the gap to the slow pointer by 1 node per iteration. Since the cycle is finite, they must meet. The mathematical relationship between travel distances (2 × slow = fast) gives the midpoint property directly.

## When NOT to Use It

- On structures that support O(1) random access (arrays) — just use index arithmetic.
- When you need to record the position of a cycle entry node in a single phase — you need a second phase (reset and advance) or a `HashSet`.
- When the list is doubly-linked and you can traverse backward — bidirectional traversal may be simpler.

## Java Implementation Notes

```java
// Cycle detection
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) return true;
}
return false;

// Midpoint finding
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
// slow is now the middle node

// Gap-of-n (remove nth from end)
ListNode dummy = new ListNode(0, head);
ListNode front = dummy, back = dummy;
for (int i = 0; i <= n; i++) front = front.next;  // advance front by n+1
while (front != null) {
    front = front.next;
    back = back.next;
}
back.next = back.next.next;  // remove the node
```

Using a `dummy` node before `head` simplifies edge cases where the node to remove is the head itself.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Cycle detection | Detect circular references in a dependency graph or configuration chain |
| Midpoint finding | Split a linked work queue into two halves for parallel processing |
| Nth from end | Retrieve the last-N events from an append-only log without knowing its total length |

## Related Problems

- [Linked List Cycle](../phase2_linkedlist/141_linked_list_cycle.md) — cycle detection
- [Middle of the Linked List](../phase2_linkedlist/876_middle_of_the_linked_list.md) — midpoint finding
- [Remove Nth Node From End of List](../phase2_linkedlist/019_remove_nth_node_from_end_of_list.md) — fixed-gap variant
