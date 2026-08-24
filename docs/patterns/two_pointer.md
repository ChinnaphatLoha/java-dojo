# Two Pointer

## Core Idea

Place two index variables at different positions in the same array or string and move them toward each other (or in the same direction at different speeds) based on a comparison at each step. Each comparison eliminates a portion of the search space, replacing a nested O(n²) loop with an O(n) scan.

## Recognition Signals

- The input array or string is sorted, or the problem allows sorting it first.
- You need to find a pair or triplet satisfying a sum, equality, or ordering condition.
- You need to read from both ends of the array simultaneously (valid palindrome, two sum on sorted array).
- You need to partition or compact an array in-place (remove duplicates, remove element).
- The word "without extra space" combined with a requirement to maintain relative structure.

## Mental Model

> "I can eliminate either the left candidate or the right candidate based on the comparison, so I never need to reconsider both at the same time."

On a sorted array: if the sum of `left` and `right` is too large, the right element is too big for any left element to the right of the current left — move right inward. If too small, the left element is too small — move left outward.

## Invariant

At every step, the answer, if it exists, lies within the subarray `[left, right]`. Elements outside this range have been definitively eliminated. This invariant is maintained by the directional move logic at each step.

## Typical Data Structures

No auxiliary data structures are needed — only two integer index variables. Sorting (via `Arrays.sort`) may be required as a prerequisite.

```java
int left = 0, right = array.length - 1;
while (left < right) {
    // compare array[left] and array[right]
    // move whichever pointer advances toward the answer
}
```

## Complexity

| | Typical |
|-|---------|
| Time | O(n) for the pointer traversal; O(n log n) if sorting is required first |
| Space | O(1) — only index variables |

## Common Variations

- **Opposite-end pointers**: left starts at 0, right at the last index; they move toward each other (Two Sum II, 3Sum, Container With Most Water, Valid Palindrome).
- **Same-direction pointers (fast/slow)**: both start at 0, but move at different rates based on a condition; used for in-place array compaction (Remove Duplicates, Remove Element).
- **Merge pointers**: start at the ends of two separate arrays and merge inward (Merge Sorted Array).
- **Fixed outer + inner two pointer**: outer loop fixes one element; inner two-pointer finds the remaining pair (3Sum).

## Common Mistakes

- **Forgetting to sort**: the technique only eliminates candidates correctly on a sorted (or sortable) input. Applying it to an unsorted array produces wrong results.
- **Off-by-one in the loop condition**: use `left < right` for opposite-end pointers to avoid index collision. `left <= right` is appropriate for binary search but not here.
- **Skipping duplicates in multi-element problems**: in 3Sum, after recording a valid triplet you must advance both pointers past all duplicate values to avoid duplicate results.
- **Modifying the wrong element**: in Remove Duplicates, the write pointer modifies the output; the read pointer scans. Mixing them up corrupts the array.

## Why This Works

On a sorted array, any two-element relationship creates a monotone structure: as you increase the left index, the minimum possible sum increases; as you decrease the right index, the maximum possible sum decreases. This monotonicity guarantees that each pointer move eliminates a row or column from the implicit comparison matrix — exactly what makes O(n) possible.

## When NOT to Use It

- On unsorted input when sorting is not permitted and the required order cannot be exploited — use a HashMap instead.
- When you need all pairs, not just one satisfying a condition — the two-pointer approach will miss pairs if both pointers must move independently.
- When the relationship being tested does not have the monotone property needed to guarantee safe elimination.

## Java Implementation Notes

```java
// Opposite-end pointers (sorted input required)
Arrays.sort(nums);
int left = 0, right = nums.length - 1;
while (left < right) {
    int sum = nums[left] + nums[right];
    if (sum == target) { /* found */ break; }
    else if (sum < target) left++;
    else right--;
}

// Same-direction (write/read) — in-place compaction
int write = 0;
for (int read = 1; read < nums.length; read++) {
    if (nums[read] != nums[write]) {
        nums[++write] = nums[read];
    }
}
return write + 1;

// Duplicate skipping in 3Sum
while (left < right && nums[left] == nums[left + 1]) left++;
while (left < right && nums[right] == nums[right - 1]) right--;
left++; right--;
```

Prefer index variables over Java iterators here — index arithmetic is clearer and avoids iterator invalidation concerns.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Opposite-end search on sorted data | Finding two account balances that sum to a reconciliation target |
| In-place deduplication | Compacting a deduplicated sorted event log before writing to storage |
| Merge | Merging two sorted paginated result sets from different data sources |
| Palindrome validation | Validating symmetric routing keys or token formats |

## Related Problems

- [Two Sum II](../phase1_fundamentals/twopointer/167_two_sum_ii.md) — canonical opposite-end pointer on sorted array
- [3Sum](../phase1_fundamentals/twopointer/015_3sum.md) — fixed outer + inner two pointer + deduplication
- [Container With Most Water](../phase1_fundamentals/twopointer/011_container_with_most_water.md) — greedy pointer elimination
- [Valid Palindrome](../phase1_fundamentals/string/125_valid_palindrome.md) — character-level opposite-end check
- [Remove Duplicates from Sorted Array](../phase1_fundamentals/array/026_remove_duplicates_from_sorted_array.md) — write/read pointer
- [Remove Element](../phase1_fundamentals/array/027_remove_element.md) — write/read pointer
- [Merge Sorted Array](../phase1_fundamentals/array/088_merge_sorted_array.md) — merge from end to avoid overwriting
