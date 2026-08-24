# Prefix / Suffix Scan

## Core Idea

Compute a running aggregate (product, sum, count) from the left and separately from the right, then combine the two at each position. Each position's answer depends on what came before it and what came after it — decomposing this into two independent passes avoids nested loops.

## Recognition Signals

- Each output element depends on all input elements *except itself*.
- The problem involves a symmetric relationship: "everything to my left" and "everything to my right".
- Division would give the answer trivially, but the problem explicitly prohibits it (or zeroes make division undefined).
- You need to avoid O(n²) recomputation of aggregates for each index.

## Mental Model

> "Compute what every element needs from its left in one pass, and what it needs from its right in another pass. The answer at each position is the combination of both."

The first pass fills the output array with left-side aggregates. The second pass applies right-side aggregates on top, using only a single running variable — no extra array needed.

## Invariant

After the first pass: `result[i]` contains the aggregate of all elements strictly to the left of index `i`. After the second pass: `result[i]` contains the aggregate of all elements to the left *and* to the right of `i` — i.e., the complete answer.

## Typical Data Structures

| Java Type | When to Use |
|-----------|-------------|
| `int[]` output array | Used as both the left-aggregate accumulator and the final result |
| Single primitive variable | The running right-side aggregate during the second pass |

No auxiliary arrays are needed beyond the output array itself, keeping space complexity to O(1) exclusive of output.

## Complexity

| | Typical |
|-|---------|
| Time | O(n) — two linear passes |
| Space | O(1) excluding the output array |

## Common Variations

- **Prefix product** (Product of Array Except Self): product of all elements to the left and right.
- **Prefix sum**: sum of all elements before position `i`. Common for range sum queries.
- **Prefix maximum/minimum**: track the running max or min to the left (Best Time to Buy and Sell Stock uses this implicitly).

## Common Mistakes

- **Forgetting to initialize the running variable**: the left-product array starts with `result[0] = 1` (the identity for multiplication). Starting with `nums[0]` is wrong — it would include the element itself.
- **Wrong traversal direction in the second pass**: the right-to-left pass must go from `n-1` down to `0`, not left to right.
- **Confusing "exclusive" vs "inclusive" prefix**: the problem asks for the product of all elements *except* self, so both passes are exclusive — do not include `nums[i]` in either aggregate.

## Why This Works

Any function of the form `f(left) ⊗ f(right)` — where `⊗` is associative and you can compute it cumulatively — can be factored into two sweeps. The first sweep computes `f(left)` incrementally; the second sweep computes `f(right)` incrementally and combines it with the stored left result. This avoids recomputing the aggregate for each position from scratch, reducing O(n²) to O(n).

## When NOT to Use It

- When elements are not independent (e.g., a constraint requires adjacent elements to be considered together) — use dynamic programming.
- When `f` is not easily decomposable into left and right components.
- When the array is very large and even two passes are too slow — stream-based online algorithms may be needed.

## Java Implementation Notes

```java
// Product of Array Except Self
int n = nums.length;
int[] result = new int[n];

// First pass: result[i] = product of all elements to the LEFT of i
result[0] = 1;
for (int i = 1; i < n; i++) {
    result[i] = result[i - 1] * nums[i - 1];
}

// Second pass: multiply in the product of all elements to the RIGHT of i
int right = 1;
for (int i = n - 1; i >= 0; i--) {
    result[i] *= right;
    right *= nums[i];
}
return result;
```

The key insight: reuse the output array as the left-aggregate accumulator. This avoids allocating a separate `prefix` array and keeps extra space at O(1).

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Contribution without self | Compute each service's share of total latency excluding its own baseline |
| Running total with exclusion | Report cumulative revenue per period excluding the current period's contribution |
| Range queries | Precompute prefix sums to answer "sum of events in range [l, r]" in O(1) after O(n) setup |

## Related Problems

- [Product of Array Except Self](../phase1_fundamentals/array/238_product_of_array_except_self.md) — prefix/suffix product
- [Best Time to Buy and Sell Stock](../phase1_fundamentals/array/121_best_time_to_buy_and_sell_stock.md) — uses a running minimum from the left implicitly
