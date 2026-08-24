# Binary Search

## Core Idea

On a sorted (or partially ordered) input, repeatedly halve the search space by comparing the middle element to the target. Because each step eliminates exactly half the remaining candidates, the total number of steps is O(log n) — regardless of input size.

## Recognition Signals

- The input array is sorted, or has a structure where one half can always be definitively eliminated.
- The problem asks to find a specific value, the insertion point, a boundary, or a minimum/maximum satisfying a property.
- The answer exists on a monotone domain: "all values below X satisfy condition, all values above X do not" (or the reverse).
- A linear scan would work but O(log n) is achievable.

## Mental Model

> "I can always determine which half contains the answer. Discard the other half. Repeat."

The invariant is that the answer, if it exists, is always within `[left, right]`. Each step narrows this range by at least half. When `left > right`, the range is empty and the answer does not exist.

## Invariant

At every iteration, the answer (if it exists) lies in `[left, right]` inclusive. Both pointers close inward: `left` only increases, `right` only decreases, and `mid` is always strictly between them.

## Typical Data Structures

No auxiliary data structures — only three integer index variables: `left`, `right`, `mid`.

```java
int left = 0, right = nums.length - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;  // avoids integer overflow
    // ...
}
```

## Complexity

| | Typical |
|-|---------|
| Time | O(log n) — search space halves each iteration |
| Space | O(1) — iterative implementation; O(log n) for recursive due to call stack |

## Common Variations

- **Exact match**: find the index of a target value (Binary Search).
- **Lower/upper bound**: find the leftmost or rightmost position where a target could be inserted (Search Insert Position).
- **Rotated sorted array**: one half is always fully sorted; identify which half and check if target falls within its bounds (Search in Rotated Sorted Array, Find Minimum in Rotated Sorted Array).
- **Answer-space binary search**: the search is over an answer range, not an index; check if a candidate answer is feasible using a predicate function.

## Common Mistakes

- **Integer overflow in `mid`**: never compute `(left + right) / 2` when `left` and `right` are large ints. Always use `left + (right - left) / 2`.
- **Wrong loop termination**: use `left <= right` for exact-match search. Use `left < right` for boundary/minimum finding where you narrow to a single element.
- **Moving the wrong pointer**: if `nums[mid] < target`, move `left = mid + 1` (target is to the right). If `nums[mid] > target`, move `right = mid - 1`.
- **Rotated array confusion**: in a rotated array, compare `nums[left]` to `nums[mid]` to determine which half is sorted — not whether the target is in the left or right half directly.
- **Forgetting the exact-match check**: in rotated array variants, check `if (nums[mid] == target) return mid` before the half-determination logic.

## Why This Works

Binary search exploits the fact that sorted order creates a monotone structure: every element to the left of a target is smaller, every element to the right is larger. This monotonicity guarantees that the "discard half" step is always safe — the discarded half cannot contain the target. A rotated sorted array preserves monotonicity *within each half*, which is sufficient to apply the same reasoning.

## When NOT to Use It

- On unsorted input where you cannot sort first (and a linear scan is unavoidable).
- When the domain is not monotone (no property that cleanly splits the search space into "valid" and "invalid" halves).
- When n is very small (fewer than ~16 elements) — linear scan is simpler and the constant factor of binary search adds overhead.

## Java Implementation Notes

```java
// Standard binary search
int left = 0, right = nums.length - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    if (nums[mid] == target) return mid;
    else if (nums[mid] < target) left = mid + 1;
    else right = mid - 1;
}
return -1;

// Rotated sorted array: identify the sorted half, then check bounds
if (nums[left] <= nums[mid]) {              // left half is sorted
    if (target >= nums[left] && target < nums[mid]) right = mid - 1;
    else left = mid + 1;
} else {                                    // right half is sorted
    if (target > nums[mid] && target <= nums[right]) left = mid + 1;
    else right = mid - 1;
}

// Note: Arrays.binarySearch(arr, target) exists in Java but returns
// a negative insertion point on miss — understand its contract before using it.
```

Avoid `Arrays.binarySearch` in algorithm problems — its return value for misses (`-(insertionPoint) - 1`) is easy to misuse. Implement explicitly.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Sorted index lookup | Find a record by a sorted key in a B-tree or ordered index |
| Insertion point | Determine where to insert a new event into a sorted time-ordered log |
| Feasibility check | Binary search over a configuration parameter (e.g., thread count, cache size) to find the minimum value satisfying a performance threshold |
| Range boundary | Find the first and last element in a sorted event log within a given timestamp range |

## Related Problems

- [Binary Search](../phase5_binarysearch/704_binary_search.md) — exact match
- [Search Insert Position](../phase5_binarysearch/035_search_insert_position.md) — lower bound / insertion point
- [Search in Rotated Sorted Array](../phase5_binarysearch/033_search_in_rotated_sorted_array.md) — rotated sorted array
- [Find Minimum in Rotated Sorted Array](../phase5_binarysearch/153_find_minimum_in_rotated_sorted_array.md) — boundary finding in rotated array
