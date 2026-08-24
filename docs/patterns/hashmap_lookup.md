# HashMap Lookup

## Core Idea

Store previously seen values in a map so that for each new element, you can answer a question about its relationship to some prior element in O(1) time. The map turns a "find something I've seen before" query — which would otherwise require a second scan — into a single-pass algorithm.

## Recognition Signals

- The problem requires finding two (or more) elements that satisfy a relationship (sum, difference, complement).
- You need to check whether a previously seen value satisfies a condition relative to the current value.
- The problem involves grouping or categorizing elements by a derived key (e.g., sorted string, character frequency).
- Lookup of a previously stored value is the bottleneck that makes a naïve O(n²) solution slow.

## Mental Model

> "What information about an element, if stored while I first encountered it, would let me answer the question immediately when I see a later element?"

For Two Sum: store each number's index. When processing number `x`, check whether `target - x` is already in the map.

## Invariant

At every step `i`, the map contains exactly the elements processed before position `i`, with their associated data (index, frequency, etc.). The current element is checked *before* it is inserted, ensuring no element is matched against itself.

## Typical Data Structures

| Java Type | When to Prefer |
|-----------|----------------|
| `HashMap<K, V>` | Need to store a value alongside the key (e.g., index, count) |
| `HashSet<K>` | Only need to track existence, not a paired value → use [HashSet Membership](hashset_membership.md) |

Key methods:
- `map.containsKey(key)` — O(1) existence check
- `map.getOrDefault(key, default)` — safe read without null checks
- `map.put(key, value)` — insert or overwrite
- `map.computeIfAbsent(key, k -> new ArrayList<>())` — initialize on first access (useful for grouping)

## Complexity

| | Typical |
|-|---------|
| Time | O(n) — single pass; each map operation is O(1) average |
| Space | O(n) — map stores at most n entries |

Worst-case map performance degrades to O(n) per operation with pathological hash collisions, but this is extremely rare in practice with Java's `HashMap`.

## Common Variations

- **Complement lookup**: find two elements summing to a target (Two Sum).
- **Grouping by derived key**: collect elements sharing a canonical form (Group Anagrams).
- **Windowed lookup**: check whether a duplicate exists within a distance constraint (Contains Duplicate II).
- **Frequency counting**: count occurrences, then derive a result from the counts (Top K Frequent — though that also involves a heap).

## Common Mistakes

- **Inserting before checking**: if you add `nums[i]` to the map before looking up `target - nums[i]`, a single-element input can incorrectly match itself.
- **Using `==` for Integer keys**: Java caches `Integer` values from -128 to 127; outside that range, `==` compares references. Always use `.equals()` or rely on the `Map` API which handles this correctly.
- **Off-by-one in windowed variants**: in Contains Duplicate II, the distance check is `i - map.get(nums[i]) <= k`, not `< k`.

## Why This Works

A `HashMap` stores key-value pairs in an array indexed by the hash of the key. For well-distributed hash functions, each bucket holds at most a small constant number of entries, giving O(1) expected time per operation. The algorithm exploits this to replace an O(n) inner search loop with a single map lookup, reducing the overall complexity from O(n²) to O(n).

## When NOT to Use It

- When the input is already sorted and a two-pointer approach achieves O(1) space (e.g., Two Sum II).
- When elements only need existence checking and no paired value is needed — `HashSet` is simpler.
- When the key space is small and bounded (e.g., 26 lowercase letters) — a plain `int[26]` array is faster and uses less memory than a `HashMap`.

## Java Implementation Notes

```java
// Standard complement lookup pattern
Map<Integer, Integer> map = new HashMap<>();
for (int i = 0; i < nums.length; i++) {
    int complement = target - nums[i];
    if (map.containsKey(complement)) {
        return new int[]{map.get(complement), i};
    }
    map.put(nums[i], i);  // insert AFTER lookup to avoid self-match
}

// Grouping pattern
Map<String, List<String>> groups = new HashMap<>();
for (String s : words) {
    String key = canonicalize(s);  // e.g., sorted characters
    groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
}
```

Prefer `HashMap` over `Hashtable` (legacy, synchronized) and `LinkedHashMap` (only needed when insertion order matters for output).

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Complement lookup | Transaction reconciliation: match a debit event to a credit event for the same amount |
| Seen-before check | Idempotency keys: detect whether a request ID has already been processed |
| Grouping by key | Log aggregation: group log lines by correlation ID |
| Index storage | Cache lookup: map a resource ID to its cached representation |
| Frequency counting | Analytics: count events per user per time window |

## Related Problems

- [Two Sum](../phase1_fundamentals/array/001_two_sum.md) — complement lookup, store index
- [Contains Duplicate II](../phase1_fundamentals/hashmap/219_contains_duplicate_ii.md) — windowed lookup
- [Group Anagrams](../phase1_fundamentals/string/049_group_anagrams.md) — grouping by derived key
