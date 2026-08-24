# Scenarios: User Management

---

## Scenario 3 — Users Active in Both Systems During Migration

### Context

A company is migrating its user authentication system from a legacy platform to a new one. During the migration window, users can log in to either system. The product team needs a report of all users who have been active in *both* systems during the migration window — users who have authenticated in both, not just one.

### Requirements

- Given the set of user IDs that authenticated in the old system during the migration window, and the set of user IDs that authenticated in the new system, produce the list of user IDs present in both sets.
- The result should contain each user ID at most once.
- Order of the result does not matter.

### Constraints

- Each system can have hundreds of thousands of user IDs in the window.
- The operation runs as a batch job, not in real-time.
- Memory is not a limiting factor for this job.

### Problem

Design an algorithm to compute the intersection of the two user ID sets.

---

### Recognition Challenge

Before reading further, answer:

1. Is this a lookup problem (checking membership) or a retrieval problem (fetching data paired with the ID)?
2. Which system's data should you load into a data structure first, and which should you iterate over?
3. What data structure gives you the best time complexity for this operation?
4. What is the expected time and space complexity?

---

### Possible Trade-offs

**In-memory set intersection**: load the smaller set into a `HashSet`; iterate over the larger set and collect matches. O(n + m) time, O(min(n, m)) space. Best when both sets fit in memory.

**Database JOIN**: if both sets are in a database, a `INNER JOIN` or `INTERSECT` query is simpler and offloads the computation to the database engine. Appropriate when the sets are too large for in-memory processing.

**Sort + merge**: sort both lists and use a merge-scan. O(n log n + m log m) time, O(1) extra space. Appropriate when memory is constrained and the data is on disk.

---

### Related Patterns

→ [HashSet Membership](../patterns/hashset_membership.md)
→ [Intersection of Two Arrays](../phase1_fundamentals/hashmap/349_intersection_of_two_arrays.md)

---

## Scenario 4 — Session-Based User Lookup

### Context

An API gateway handles incoming HTTP requests. Each request carries a session token in a header. For each request, the gateway must look up the user associated with that session token and determine their permissions before forwarding the request to downstream services.

### Requirements

- When a session is created, the gateway stores the mapping from token → user ID and permission set.
- For each incoming request, the gateway retrieves the user ID and permissions for the given token in constant time.
- Sessions expire after 30 minutes of inactivity, at which point the mapping is removed.

### Constraints

- The gateway handles tens of thousands of requests per second.
- Lookup latency must be in the sub-millisecond range.
- The working set of active sessions fits in memory.

### Problem

Design the in-memory data structure for the token-to-user mapping, and describe the operations needed to support session creation, lookup, and expiry.

---

### Recognition Challenge

Before reading further, answer:

1. This is a lookup problem: given a key (token), retrieve a value (user + permissions). Which data structure is designed exactly for this?
2. Is sorted order of tokens relevant to any operation?
3. What is the expected time complexity for lookup?
4. How would you handle expiry? What auxiliary structure might you add?

---

### Possible Trade-offs

**`HashMap<String, Session>` in memory**: O(1) lookup. Simplest solution. Does not survive restarts.

**Redis `HSET` / `GET` with TTL**: O(1) lookup with network overhead (~0.1–1 ms). Durable, shared across multiple gateway instances, and handles expiry natively via TTL. Appropriate for stateless, horizontally-scaled gateways.

**Sorted expiry management**: to efficiently remove expired sessions without scanning all entries, maintain a `TreeMap<Long, String>` (expiry timestamp → token) in parallel. Periodic cleanup can efficiently evict all sessions with `timestamp <= System.currentTimeMillis()` using `headMap`.

---

### Related Patterns

→ [HashMap Lookup](../patterns/hashmap_lookup.md)
→ [Two Sum](../phase1_fundamentals/array/001_two_sum.md) (same key→value retrieval shape, simpler)
