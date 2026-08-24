# Scenarios: E-Commerce

---

## Scenario 5 — Top-K Most-Purchased Products

### Context

An e-commerce analytics service processes purchase events from an order stream. Each event contains a product ID and a quantity. At the end of each hour, a reporting job must produce the k most-purchased products by total quantity sold during that hour.

The analytics team wants this report to run efficiently even when the product catalog contains hundreds of thousands of SKUs, and k is small (typically 10–50).

### Requirements

- Given a stream of purchase events for one hour, compute the k products with the highest total quantity sold.
- Products with fewer than k total sales should not appear in the report.
- The result does not need to be returned in sorted order, but the k correct products must be identified.

### Constraints

- The number of distinct product IDs can be up to 500,000.
- k is always much smaller than the number of distinct products.
- The job runs once per hour and has access to all events for that hour.

### Problem

Design an algorithm to identify the top-k products by total quantity from the hourly event stream.

---

### Recognition Challenge

Before reading further, answer:

1. The problem has two phases. What are they?
2. In the second phase, you need the k largest values from a collection. What data structure gives you the best time complexity when k is much smaller than n?
3. Would sorting the entire collection be better or worse than the data structure you chose? Why?
4. What is the expected total time complexity?

---

### Possible Trade-offs

**Sort all products by frequency**: O(n log n) time. Simple. Wasteful when k << n — you compute a complete ranking but only need the top fraction.

**Min-heap of size k**: O(n log k) time. Better when k << n. Maintains the top-k elements without sorting the full set.

**QuickSelect / partial sort**: O(n) average time to find the k-th largest, but requires an additional O(k log k) sort of the result. More complex to implement correctly; suitable when k is known in advance and the implementation is available.

**Database GROUP BY + ORDER BY LIMIT k**: if events are in a database, a SQL aggregation query may be more appropriate than an in-memory algorithm. The trade-off is the overhead of a database round-trip versus in-memory speed.

---

### Related Patterns

→ [Heap / Top-K](../patterns/heap_top_k.md)
→ [Top K Frequent Elements](../phase6_heap/347_top_k_frequent_elements.md)
→ [Kth Largest Element in an Array](../phase6_heap/215_kth_largest_element_in_an_array.md)

---

## Scenario 6 — Price Range Search in a Sorted Product Catalog

### Context

A product catalog service maintains a list of product prices sorted in ascending order. A search feature allows customers to filter products within a price range: "Show me all products priced between $X and $Y." The service receives thousands of such queries per second.

### Requirements

- Given a sorted list of product prices and a price range `[low, high]`, return the count of products whose price falls within the range (inclusive).
- The query must be answered as fast as possible.
- The product list is read-only during the query window (updated in a separate batch job).

### Constraints

- The catalog contains up to 1,000,000 products.
- Queries arrive at high frequency and must complete in microseconds.
- The catalog is sorted and fits in memory.

### Problem

Design an algorithm that answers a price range count query in sub-linear time.

---

### Recognition Challenge

Before reading further, answer:

1. The input is sorted. What class of algorithm benefits most from sorted order?
2. You need to find a boundary position in the sorted array. What operation finds the first index where `price >= low` and the first index where `price > high`?
3. What is the expected time complexity per query?
4. Would a `HashSet` or `HashMap` be appropriate here? Why not?

---

### Possible Trade-offs

**Linear scan**: O(n) per query. Simple. Unacceptable at high query volume on large catalogs.

**Binary search for boundaries**: O(log n) per query. Find the left boundary (first price ≥ low) and right boundary (first price > high); the count is `rightIndex - leftIndex`. Appropriate for a sorted, in-memory array.

**Database index range scan**: a B-tree index on the price column gives O(log n) range scans without in-memory maintenance. The right choice when data lives in a database and you need durability and concurrent writes.

**Segment tree or binary indexed tree**: if the catalog is updated frequently and you need range count queries without full re-sorts, these structures give O(log n) query and O(log n) update. Overkill for a read-mostly catalog.

---

### Related Patterns

→ [Binary Search](../patterns/binary_search.md)
→ [Search Insert Position](../phase5_binarysearch/035_search_insert_position.md) (finding insertion boundaries)
