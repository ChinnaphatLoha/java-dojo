# Scenarios: Logging & Monitoring

---

## Scenario 7 — API Rate Limiting with a Sliding Time Window

### Context

An API gateway enforces rate limits on a per-client basis. Each client is allowed at most `k` requests within any rolling window of `t` seconds. When a new request arrives, the gateway must decide in real time whether to allow or reject it based on the client's recent request history.

### Requirements

- Track the timestamps of recent requests for each client.
- For each incoming request, determine whether the client has made fewer than `k` requests in the last `t` seconds (relative to the current timestamp).
- If under the limit, allow the request and record its timestamp.
- If at or over the limit, reject the request.

### Constraints

- The decision must be made in O(1) amortized time per request.
- Memory per client should scale with k, not with all historical timestamps.
- The gateway is single-threaded per client (concurrency is handled at the shard level).

### Problem

Design the per-client in-memory data structure and the allow/reject algorithm.

---

### Recognition Challenge

Before reading further, answer:

1. You need a contiguous range of timestamps — "all requests within the last t seconds." What kind of structure models a moving range over a sequence?
2. Old timestamps (those outside the window) are never needed again once they fall outside. How do you efficiently remove them?
3. Is the "window" fixed-size (k elements) or time-bounded (t seconds)? How does that affect your data structure choice?
4. What FIFO data structure in Java lets you efficiently add at the back and remove from the front?

---

### Possible Trade-offs

**Queue of timestamps (deque)**: maintain a `Deque<Long>` of request timestamps per client. On each request, first remove all timestamps from the front that are older than `current - t`. If the remaining size is less than `k`, allow and add the current timestamp. O(1) amortized per request.

**Fixed sliding window over request count**: if timestamps are not available (only request counts per second), use an array of `int[t]` where each slot holds the count for that second. When the second rolls over, subtract the oldest slot's count and update the current slot. Simpler but less precise — assumes all requests in a given second are equivalent.

**Token bucket**: rather than tracking exact timestamps, maintain a token count that refills at a fixed rate. Simpler to implement; approximate — allows small bursts differently than a sliding window. Common in practice (e.g., Guava `RateLimiter`).

**Distributed rate limiting**: for a horizontally-scaled gateway, Redis sorted sets (with timestamps as scores) enable atomic sliding-window rate limiting across instances. The `ZRANGEBYSCORE`, `ZREMRANGEBYSCORE`, and `ZCARD` operations give the same semantics as the in-memory deque.

---

### Related Patterns

→ [Sliding Window](../patterns/sliding_window.md)
→ [Longest Substring Without Repeating Characters](../phase1_fundamentals/slidingwindow/003_longest_substring_without_repeating_characters.md) (same contiguous-window shape)

---

## Scenario 8 — Next Alert Escalation in a Metric Time Series

### Context

A monitoring system collects metric readings (e.g., CPU utilization percentages) at regular one-minute intervals. For each minute where a metric is in a "warning" state (below a critical threshold), the operations team wants to know: how many minutes until the metric next exceeds the critical threshold?

This is needed to prioritize which warning conditions are likely to escalate soon.

### Requirements

- Given an array of metric readings for a time period, produce an output array where each element is the number of minutes until the next reading that exceeds a configured critical threshold.
- If no future reading exceeds the threshold, the element is 0.

### Constraints

- The array can contain thousands of readings.
- The algorithm must run in O(n) time — a brute-force O(n²) nested scan is unacceptable.
- The threshold is fixed per run.

### Problem

Design an O(n) algorithm to compute, for each position, how many steps forward until a value exceeding the threshold is found.

---

### Recognition Challenge

Before reading further, answer:

1. For each reading, you are waiting for a *future* reading that satisfies a condition. What type of elements are "waiting" in this scenario?
2. When a new reading arrives that satisfies the condition, it resolves some waiting elements. Which ones does it resolve, and in what order?
3. A data structure that resolves elements in last-in-first-out order (most recently added first) — which structure is that?
4. What property must the readings stored in this structure maintain relative to each other?

---

### Possible Trade-offs

**Brute-force nested scan**: O(n²). For each reading, scan forward to find the next exceeding value. Simple, but infeasible for large time series.

**Monotonic stack**: O(n). Maintain a stack of unresolved indices. When a new reading exceeds the threshold, pop and resolve all indices on the stack that the current reading satisfies. Each index is pushed and popped at most once. This is the direct extension of the Daily Temperatures pattern.

**Precomputed next-exceeding array**: if queries are frequent and the input is static, precompute the result array once in O(n) and answer each query in O(1). Monotonic stack is the mechanism for the O(n) precomputation.

---

### Related Patterns

→ [Monotonic Stack](../patterns/monotonic_stack.md)
→ [Daily Temperatures](../phase3_stackqueue/739_daily_temperatures.md) (identical problem shape)
