# Scenarios: Payments

---

## Scenario 1 — Duplicate Transaction Detection

### Context

A payment processing service receives a high volume of transaction events from multiple upstream systems. Each event carries a globally unique transaction ID (a UUID string). Due to network retries and at-least-once delivery guarantees, the same event can be delivered more than once.

### Requirements

- For each incoming event, the service must determine whether it has already been processed.
- If the transaction ID has been seen before, the event is a duplicate and must be dropped.
- If the transaction ID is new, it is processed and recorded.
- The system processes events sequentially in a single thread.

### Constraints

- The service handles millions of events per day.
- Lookup and recording must be as fast as possible — response latency is critical.
- Memory is available, and the working set of "recently processed" IDs fits in memory for the processing window.
- Order of arrival does not matter for this check.

### Problem

Design the in-memory data structure and algorithm that determines whether an incoming transaction ID has already been processed.

---

### Recognition Challenge

Before reading further, answer:

1. What is the core question being asked for each incoming event?
2. Does the answer require retrieving any data *associated with* the transaction ID, or is yes/no sufficient?
3. What data structure gives you the best expected-case lookup time for this type of query?
4. What is the expected time complexity per event?

---

### Possible Trade-offs

**In-memory set vs. persistent store**: an in-memory set gives O(1) lookup but is not durable across restarts. A Redis set or a database column with a unique index is durable but adds network latency. The right choice depends on whether missed duplicate detection across restarts is acceptable.

**Bounded vs. unbounded memory**: if the service runs indefinitely, the set grows without bound. A real production system might use a time-bounded window (e.g., "within the last 24 hours") backed by a TTL cache, rather than accumulating IDs forever.

**Exact deduplication vs. approximate**: a `HashSet` gives exact results but requires O(n) memory. A Bloom filter gives approximate results (no false negatives, small false positive rate) with much lower memory usage — acceptable in some financial systems where downstream idempotency checks are also in place.

---

### Related Patterns

→ [HashSet Membership](../patterns/hashset_membership.md)
→ [Contains Duplicate](../phase1_fundamentals/hashmap/217_contains_duplicate.md) (same shape at small scale)

---

## Scenario 2 — Transaction Pair Reconciliation

### Context

A financial platform records two types of events: debits and credits. For each completed transfer, one debit event and one credit event should exist with the same amount. At the end of each batch processing window, the reconciliation service must verify that every debit has a matching credit of the same amount.

### Requirements

- Given a list of debit amounts and a list of credit amounts, find all pairs where a debit and credit match exactly.
- A debit can be matched to at most one credit, and vice versa.
- Report unmatched debits and unmatched credits separately.

### Constraints

- Both lists can contain thousands of entries.
- Amounts are represented as `long` (cents, to avoid floating-point issues).
- The lists are not sorted and may not be the same length.

### Problem

Design an algorithm to match debits to credits by amount, identifying matched pairs and all unmatched entries.

---

### Recognition Challenge

Before reading further, answer:

1. What information do you need to store about each credit amount so that, when you process a debit, you can determine whether a matching credit exists?
2. If multiple credits of the same amount exist, do you need to track how many?
3. What data structure lets you perform this lookup in O(1) per debit?
4. What is the total time complexity if there are n debits and m credits?

---

### Possible Trade-offs

**Sorting + two pointers**: sort both lists and use a two-pointer merge. O(n log n + m log m) time, O(1) extra space. Appropriate when memory is very constrained and the input is already nearly sorted.

**HashMap with frequency count**: load credits into a `HashMap<Long, Integer>` (amount → count). For each debit, check if a matching credit exists and decrement its count. O(n + m) time, O(m) space. Faster than sorting, handles duplicates correctly.

The choice depends on memory availability and whether the input data tends to be pre-sorted (e.g., from a database with ORDER BY).

---

### Related Patterns

→ [HashMap Lookup](../patterns/hashmap_lookup.md)
→ [Two Sum](../phase1_fundamentals/array/001_two_sum.md) (same complement-lookup shape)
