# Monotonic Stack

## Core Idea

Maintain a stack where elements are kept in strictly increasing or decreasing order. When a new element violates the monotonic property, pop elements until the property is restored. Each popped element is "resolved" — the current element is the answer to the question that popped element was waiting for.

## Recognition Signals

- The problem asks for the *next greater* or *next smaller* element for each position.
- You need to find how far you must look forward to find something larger or smaller.
- The problem involves "unresolved" elements — elements that cannot be answered until a future element arrives.
- A brute-force O(n²) approach looks like: for each element, scan forward to find the next that satisfies a condition.

## Mental Model

> "An element sits on the stack waiting for its answer. When a new element arrives and satisfies the condition, it resolves all waiting elements that it beats. Each element is pushed once and popped once."

For Daily Temperatures: each day's index sits on the stack waiting for a warmer day. When a warmer day arrives, it resolves all colder days below it.

## Invariant

The stack maintains a *monotonically decreasing* sequence of temperatures (for "next greater" problems). Any element at the top of the stack is greater than or equal to all elements added after it that have already been popped. At any moment, the elements on the stack represent the "unresolved" candidates — no future element that could resolve them has been seen yet.

## Typical Data Structures

| Java Type | Notes |
|-----------|-------|
| `ArrayDeque<Integer>` used as a stack | Store *indices* (not values) so you can compute distance and recover the value |
| `Deque<Integer>` as the declared type | Prefer the interface over `Stack` (legacy, synchronized) |

Always store the **index**, not the value, on the stack. The distance `i - stack.peek()` is the answer for the popped element.

## Complexity

| | Typical |
|-|---------|
| Time | O(n) — each element is pushed at most once and popped at most once |
| Space | O(n) — stack can hold up to n elements in the worst case (strictly decreasing input) |

## Common Variations

- **Next greater element** (decreasing stack): pop when current > top → current is the "next greater" for top.
- **Next smaller element** (increasing stack): pop when current < top → current is the "next smaller" for top.
- **Days until warmer** (Daily Temperatures): store index, answer is `current_index - popped_index`.
- **Largest rectangle in histogram**: not in this repo but uses the same pattern with a specific boundary calculation.

## Common Mistakes

- **Storing values instead of indices**: you lose the ability to compute distance or update the result array at the correct position.
- **Wrong monotonic direction**: for "next greater", use a decreasing stack (pop when current > top). For "next smaller", use an increasing stack. Mixing these up produces wrong answers.
- **Not handling elements left on the stack**: elements that remain after the loop have no valid answer. For Daily Temperatures, their result stays 0 (the initialized value), which is correct — but always verify the default case.

## Why This Works

A monotonic stack defers answering elements until their answer is known. When an element is popped, exactly one relationship is established: the popping element is the answer for the popped element. Since each element is pushed once and popped at most once, the total number of operations is O(2n) = O(n), regardless of input structure.

## When NOT to Use It

- When you need the next element satisfying a more complex relationship than simple greater/less comparison — the monotonic property may not hold.
- When the answer involves global structure rather than the nearest qualifying element — consider dynamic programming or prefix aggregates.
- When elements must be answered in relation to both the previous and next qualifying elements simultaneously — you may need two passes (forward and backward monotonic stacks).

## Java Implementation Notes

```java
// Next greater element pattern (decreasing stack of indices)
int[] result = new int[n];  // default 0 for "no answer"
Deque<Integer> stack = new ArrayDeque<>();
for (int i = 0; i < n; i++) {
    while (!stack.isEmpty() && values[i] > values[stack.peek()]) {
        int idx = stack.pop();
        result[idx] = i - idx;  // or values[i] if the answer is the value, not distance
    }
    stack.push(i);
}
```

`ArrayDeque` is preferred over `Stack` because:
- `Stack` is a subclass of `Vector`, which is synchronized and carries unnecessary overhead.
- `ArrayDeque` is faster, unsynchronized, and implements `Deque` (supports both stack and queue operations).
- Use `push`/`pop`/`peek` (LIFO) for stack semantics.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Next event that triggers escalation | Find the next alert in a time series that exceeds a threshold — how many intervals until the SLA is breached |
| Nearest qualifying neighbor | In a price history, find how many days until a stock price exceeds the current day's price |
| Boundary computation | Determine valid processing windows based on sequential constraint violations |

## Related Problems

- [Daily Temperatures](../phase3_stackqueue/739_daily_temperatures.md) — canonical "next greater" with distance
