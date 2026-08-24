# Dynamic Programming

## Core Idea

Break a problem into overlapping subproblems, solve each subproblem once, and store its result so it is not recomputed. The final answer is built from the stored results of smaller subproblems. DP applies when the optimal solution to the whole problem can be composed from optimal solutions to its parts — the *optimal substructure* property.

## Recognition Signals

- The problem asks for a *count*, *maximum*, *minimum*, or *existence* over a large input where brute force is exponential.
- You are making a sequence of decisions where each decision depends on the outcomes of previous decisions.
- The problem can be expressed as: "What is the best I can do at position `i`, given the best I could do at positions before `i`?"
- Overlapping subproblems: a naive recursion would recompute the same sub-answers many times.
- Keywords: "number of ways", "minimum cost", "longest", "maximum profit", "can you reach".

## Mental Model

> "Define what `dp[i]` means precisely. Write the recurrence: how does `dp[i]` depend on earlier values? Identify the base cases. Build the table forward."

If you can state "`dp[i]` = the minimum cost to reach state `i`" cleanly and write a recurrence from that definition, DP will work.

## Invariant

After computing `dp[i]`, its value is optimal and will never be revised. All values `dp[0]` through `dp[i-1]` that `dp[i]` depends on are already finalized (bottom-up ordering guarantees this).

## Typical Data Structures

| Java Type | When to Use |
|-----------|-------------|
| `int[]` | 1D DP table for linear recurrences |
| `int[][]` | 2D DP table for two-parameter recurrences (e.g., two sequences, row+column) |
| Two scalar variables (`prev1`, `prev2`) | Space-optimized 1D DP when only the last 1–2 values are needed |

## Complexity

| | Typical |
|-|---------|
| Time | O(n) to O(n²) depending on the number of subproblems and the cost of each transition |
| Space | O(n) for a full table; O(1) when the recurrence only references a constant number of prior values |

## Common Variations

- **Linear 1D DP with two prior values** (Climbing Stairs, House Robber): `dp[i] = f(dp[i-1], dp[i-2])`. Space-optimize to two variables.
- **Unbounded knapsack / minimum cost** (Coin Change): `dp[amount] = min over all coins of 1 + dp[amount - coin]`. Recurrence references arbitrary prior indices.
- **Longest increasing subsequence** (LIS): `dp[i] = 1 + max(dp[j]) for all j < i where nums[j] < nums[i]`. O(n²) base; can be optimized to O(n log n) with binary search + patience sorting.
- **Path problems**: `dp[i][j]` depends on `dp[i-1][j]` and `dp[i][j-1]`. Not represented here but a direct extension.

## Common Mistakes

- **Incorrect base case**: for Coin Change, `dp[0] = 0` (zero coins needed to make zero). Setting it to `1` or leaving it at the dummy large value corrupts all other results.
- **Initializing with 0 when a sentinel is needed**: when searching for a minimum, initialize with a value larger than any possible answer (e.g., `amount + 1` for Coin Change) so that unreachable states are never mistaken for valid minimums.
- **Wrong recurrence direction**: bottom-up DP *must* compute `dp[i]` after all subproblems it depends on. Verify the dependency direction before writing the loop.
- **Confusing "can I take this element?" with "have I already counted it?"**: in House Robber, `dp[i-2]` refers to the state before the previous element, not to the element itself — it represents the best solution that excludes the adjacent house.

## Why This Works

Dynamic programming works because DP problems have two key properties: (1) *optimal substructure* — an optimal solution to the whole problem contains optimal solutions to its subproblems, and (2) *overlapping subproblems* — the same subproblems recur. Memoizing subproblem results converts exponential recursion into polynomial iteration. The bottom-up approach eliminates recursion overhead and stack depth concerns entirely.

## When NOT to Use It

- When subproblems do not overlap (each subproblem is unique) — divide and conquer (e.g., merge sort) is more appropriate.
- When the optimal choice at each step can be made greedily without considering future subproblems — a greedy algorithm is simpler and faster.
- When the state space is too large to store (e.g., exponential number of subproblems) — DP is not feasible without further insight.

## Java Implementation Notes

```java
// 1D DP with two-variable space optimization (House Robber / Climbing Stairs)
int prev2 = 0, prev1 = 0;
for (int num : nums) {
    int current = Math.max(prev1, prev2 + num);
    prev2 = prev1;
    prev1 = current;
}
return prev1;

// Unbounded DP with sentinel initialization (Coin Change)
int[] dp = new int[amount + 1];
Arrays.fill(dp, amount + 1);  // sentinel: "unreachable"
dp[0] = 0;
for (int a = 1; a <= amount; a++) {
    for (int coin : coins) {
        if (a - coin >= 0) dp[a] = Math.min(dp[a], 1 + dp[a - coin]);
    }
}
return dp[amount] > amount ? -1 : dp[amount];

// LIS — O(n²) base version
int[] dp = new int[nums.length];
Arrays.fill(dp, 1);  // each element is a sequence of length 1
int maxLen = 1;
for (int i = 1; i < nums.length; i++) {
    for (int j = 0; j < i; j++) {
        if (nums[j] < nums[i]) dp[i] = Math.max(dp[i], dp[j] + 1);
    }
    maxLen = Math.max(maxLen, dp[i]);
}
```

For problems where only `dp[i-1]` and `dp[i-2]` are needed, two variables are always sufficient. This is worth applying eagerly — it reduces O(n) space to O(1) with no code complexity cost.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Minimum cost path | Cheapest sequence of operations to migrate data between storage tiers |
| Counting valid configurations | Number of valid payment installment schedules satisfying constraints |
| Longest valid sequence | Longest chain of dependent tasks that can be executed in order |
| Optimal scheduling | Maximize revenue from a set of non-overlapping time-slotted jobs (weighted job scheduling) |

## Related Problems

- [Climbing Stairs](../phase9_dp/070_climbing_stairs.md) — linear 1D DP, two-variable optimization
- [House Robber](../phase9_dp/198_house_robber.md) — linear 1D DP with adjacency constraint
- [Coin Change](../phase9_dp/322_coin_change.md) — unbounded knapsack / minimum cost
- [Longest Increasing Subsequence](../phase9_dp/300_longest_increasing_subsequence.md) — O(n²) 1D DP with inner scan
