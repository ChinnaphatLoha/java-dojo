# Scenarios: Data Processing

---

## Scenario 9 — Affected Services in a Dependency Graph Failure

### Context

A platform team maintains a service dependency graph. Services are nodes; a directed edge from A to B means "A depends on B." When a service fails, all services that depend on it (directly or transitively) are affected.

The team needs a tool that, given the name of a failed service, computes the complete set of affected services — those that cannot function because of the failure.

### Requirements

- Given a directed graph of service dependencies and the name of a failed service, return all service names that are (directly or transitively) affected.
- A service is affected if it depends on the failed service through any path of dependencies.
- The failed service itself should be included in the result.

### Constraints

- The dependency graph contains up to 10,000 services.
- The graph is a DAG (no circular dependencies — by design).
- The query runs infrequently (on-demand during incidents).

### Problem

Design an algorithm to find all services transitively affected by a single service failure.

---

### Recognition Challenge

Before reading further, answer:

1. This is a graph reachability problem. You need to visit all nodes reachable from a starting node through a defined edge direction. Which traversal strategy does this describe?
2. The edges represent "depends on" relationships. If A depends on B (edge A→B), which direction do you traverse to find all services that depend on the failed service B?
3. Do you care about the *order* of traversal, or just that all reachable nodes are visited?
4. How do you prevent visiting the same service more than once?

---

### Possible Trade-offs

**DFS (recursive or iterative)**: visit each reachable node exactly once. O(V + E) time. The direction of traversal depends on edge representation — if the graph stores "who depends on me" (reverse edges), DFS from the failed node finds all affected services naturally.

**BFS**: produces the same result as DFS for reachability. BFS gives level-by-level information (which services are directly affected vs. transitively affected at distance 2, 3, etc.) — useful if the team wants to know how many "hops" each affected service is from the failure.

**Reverse edge precomputation**: if the graph stores "A depends on B" (forward edges), you need to traverse *reverse* edges from the failed node. Precompute a reverse adjacency list at load time so queries use DFS/BFS on the reversed graph. This costs O(V + E) to build once and O(V + E) per query.

**Topological sort + forward pass**: for a DAG, topological sort + a forward marking pass can mark all affected services in O(V + E). More complex, but useful if you need to compute additional information (e.g., blast radius at each level).

---

### Related Patterns

→ [Graph DFS / BFS](../patterns/graph_dfs_bfs.md)
→ [Number of Islands](../phase7_dfs_bfs/200_number_of_islands.md) (same connected-component traversal shape)
→ [Rotting Oranges](../phase7_dfs_bfs/994_rotting_oranges.md) (BFS level-by-level propagation)

---

## Scenario 10 — Optimal Sequence of Operations Under a Constraint

### Context

A data pipeline scheduler manages a set of processing jobs. Each job has a known processing cost (in CPU-seconds). The scheduler can run jobs in any order, but due to resource constraints, it cannot run two adjacent jobs simultaneously — if job `i` runs, job `i+1` must be skipped.

The infrastructure team wants to schedule jobs to maximize total CPU utilization without violating the adjacency constraint.

### Requirements

- Given a list of job processing costs, select a subset of non-adjacent jobs that maximizes the total cost (equivalent to maximizing work done).
- The jobs are ordered in a fixed sequence (a pipeline); you cannot reorder them.

### Constraints

- The pipeline can contain up to 100,000 jobs.
- The algorithm must run in O(n) time and O(1) space.

### Problem

Design an algorithm to select non-adjacent jobs with maximum total cost.

---

### Recognition Challenge

Before reading further, answer:

1. This is an optimization problem over a sequence. For each position, you are making a binary decision: include or exclude this job. Does the decision at position `i` depend on earlier decisions?
2. If the decision at `i` depends on the decision at `i-1` and `i-2`, but not on decisions farther back, what class of algorithm is appropriate?
3. Can a greedy approach (always pick the highest-cost non-adjacent job) solve this correctly? Think of a counterexample.
4. What is the recurrence relation that expresses the optimal total cost at position `i`?

---

### Possible Trade-offs

**Greedy (pick highest non-adjacent)**: incorrect. A greedy choice can block two higher-value adjacent jobs that together exceed the greedy pick. Counterexample: `[3, 10, 3, 1, 2]` — greedy picks 10, then 2 = 12, but optimal is `3 + 3 + 2 = 8`... actually here `10 + 3 = 13`. Think carefully — greedy fails on cases like `[1, 3, 1, 3, 1]`.

**Dynamic programming**: `dp[i] = max(dp[i-1], dp[i-2] + cost[i])`. O(n) time. Correct by construction: at each position, the optimal is either to exclude job `i` (keeping `dp[i-1]`) or include job `i` (adding its cost to the best non-adjacent solution `dp[i-2]`).

**Space-optimized DP**: only `dp[i-1]` and `dp[i-2]` are needed. Replace the array with two variables. O(1) space.

---

### Related Patterns

→ [Dynamic Programming](../patterns/dynamic_programming.md)
→ [House Robber](../phase9_dp/198_house_robber.md) (identical problem, different framing)
