# HashSet Membership

## Core Idea

Load elements into a `HashSet` to convert O(n) linear scans into O(1) membership checks. Use when the question is purely "have I seen this before?" or "does this element belong to a group?" — not when you need to retrieve paired data alongside the key.

## Recognition Signals

- The problem asks whether a value has been seen before with no additional data needed.
- You need to find the intersection, union, or difference of two collections.
- You need to identify sequence boundaries (e.g., "start of a consecutive run") by checking whether a neighbor exists.
- Eliminating duplicates is the primary requirement.

## Mental Model

> "Can I answer this question with a yes/no against a set of previously seen values?"

If yes, you only need membership — store in a `HashSet`. If you need to recall *something about* the previously seen value (its index, count, etc.), use a `HashMap` instead.

## Invariant

Every element that has been processed is present in the set. Checking a new element against the set is equivalent to asking "is this element in any prefix of the input processed so far?"

## Typical Data Structures

| Java Type | Notes |
|-----------|-------|
| `HashSet<E>` | General-purpose membership; `add()` returns `false` on duplicate — use this to detect duplicates in a single operation |
| `int[]` array | When the value domain is small and bounded (e.g., 0–255); faster and avoids boxing overhead |
| `boolean[]` | Same as above when you only need present/absent, not frequency |

Key methods:
- `set.add(e)` — inserts and returns `false` if already present (duplicate detection in one step)
- `set.contains(e)` — O(1) membership check
- `set.retainAll(other)` — set intersection in-place
- `new HashSet<>(Arrays.asList(arr))` — bulk construction from an array

## Complexity

| | Typical |
|-|---------|
| Time | O(n) for a single pass with O(1) per operation |
| Space | O(n) for the set |

## Common Variations

- **Duplicate detection**: add elements one by one; if `add()` returns `false`, a duplicate exists.
- **Sequence start detection**: element `x` is the start of a consecutive run if `x - 1` is not in the set — used in Longest Consecutive Sequence.
- **Set intersection**: load one collection into a `HashSet`, then filter the second collection to elements present in the set.
- **Visited marking**: in graph traversal, mark nodes as visited by adding them to a `HashSet` when first encountered.

## Common Mistakes

- **Forgetting that `HashSet` is unordered**: if output order matters, use a `LinkedHashSet` or sort the result separately.
- **Using a `HashSet` when frequency matters**: a set cannot count occurrences. Use a `HashMap<E, Integer>` for frequency counting.
- **Modifying the set while iterating over it**: use an iterator or collect elements to remove separately.

## Why This Works

`HashSet` is backed by a `HashMap` with a constant dummy value. The hash of each element determines its bucket. Membership checks require only computing the hash and examining one bucket — O(1) on average. This eliminates the O(n) cost of a linear scan for each new element, reducing nested-loop patterns to a single pass.

## When NOT to Use It

- When you need to retain order and still check membership — consider `LinkedHashSet` or a sorted structure.
- When the value domain is small and bounded — a plain `boolean[]` is faster and avoids boxing.
- When frequency or count matters — use a `HashMap<E, Integer>`.
- When membership must be range-based ("is this value between X and Y?") — use a sorted structure like `TreeSet`.

## Java Implementation Notes

```java
// Duplicate detection using add() return value
Set<Integer> seen = new HashSet<>();
for (int num : nums) {
    if (!seen.add(num)) return true;  // add() returns false on duplicate
}

// Sequence start detection
Set<Integer> set = new HashSet<>();
for (int num : nums) set.add(num);  // bulk load
for (int num : set) {
    if (!set.contains(num - 1)) {  // only start a count from sequence heads
        // ... count consecutive elements forward
    }
}

// Set intersection
Set<Integer> setA = new HashSet<>(Arrays.asList(a));
List<Integer> result = new ArrayList<>();
for (int num : b) {
    if (setA.contains(num)) result.add(num);
}
```

Avoid `new HashSet<>(Arrays.asList(primitiveArray))` — it won't compile for `int[]`. Convert with a loop or use `Arrays.stream(arr).boxed().collect(Collectors.toSet())`.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Duplicate detection | Detect whether an event has already been published to a message queue (idempotency) |
| Membership check | Feature flags: check whether a user ID is in an allowlist |
| Set intersection | Find users active in both the old system and the new system during a migration |
| Visited marking | Web crawler: track already-visited URLs to avoid loops |
| Deduplication | Remove duplicate entries from an import batch before writing to the database |

## Related Problems

- [Contains Duplicate](../phase1_fundamentals/hashmap/217_contains_duplicate.md) — basic duplicate detection
- [Intersection of Two Arrays](../phase1_fundamentals/hashmap/349_intersection_of_two_arrays.md) — set intersection
- [Longest Consecutive Sequence](../phase1_fundamentals/hashmap/128_longest_consecutive_sequence.md) — sequence start detection
