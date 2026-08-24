# Graph DFS / BFS

## Core Idea

**DFS** explores as deep as possible along a branch before backtracking. It is appropriate when you need to exhaust a connected component, reach every reachable node, or check a path condition.

**BFS** explores all neighbours at the current depth before moving deeper. It is appropriate when you need the shortest path (in an unweighted graph), level-by-level processing, or minimum-steps-to-reach problems.

Both traverse every reachable node exactly once, giving O(V + E) time.

## Recognition Signals

**Use DFS when:**
- You need to visit all nodes in a connected component and mark them as seen.
- You are looking for *any* path (not necessarily the shortest).
- The problem involves tree traversal by depth (in-order, pre-order, post-order, recursion depth).
- You need to compute something that depends on the entire subtree before returning to the parent.

**Use BFS when:**
- You need the *minimum* number of steps to reach a target.
- Processing must happen level-by-level (binary tree level order).
- The graph is unweighted and shortest path matters.
- The problem involves "spread" from multiple sources simultaneously (Rotting Oranges).

## Mental Model

**DFS**: "Go as far as I can in one direction. Mark what I've visited. Come back and try the next direction."

**BFS**: "Visit everything at distance 1. Then everything at distance 2. Then distance 3. Never visit a node twice."

## Invariant

**DFS**: Every node reachable from the starting node will be visited exactly once. The recursive call stack implicitly tracks the path being explored.

**BFS**: Every node at distance d from the source is enqueued and processed before any node at distance d+1. The queue always contains nodes at at most two consecutive depth levels.

## Typical Data Structures

| Structure | Purpose |
|-----------|---------|
| Recursive call stack | DFS — Java's call stack serves as the implicit stack |
| `ArrayDeque<Integer>` as stack | Iterative DFS — explicit stack when recursion depth is a concern |
| `ArrayDeque<int[]>` or `ArrayDeque<TreeNode>` as queue | BFS — FIFO processing by level |
| `boolean[][]` or in-place mutation | Visited tracking — mutate the grid in-place (safer for grids without undo) or use a separate visited array |

## Complexity

| | Typical |
|-|---------|
| Time | O(V + E) — each vertex and edge visited once |
| Space | O(V) — call stack (DFS) or queue (BFS) in the worst case |

For an m×n grid: V = m×n, E ≈ 4×m×n (4 neighbours per cell), so O(m×n).

## Common Variations

- **Connected component counting** (Number of Islands): iterate the grid; each unvisited '1' triggers a DFS that floods the entire island.
- **Component area/size** (Max Area of Island, Flood Fill): DFS returns a count or modifies values within the component.
- **Multi-source BFS** (Rotting Oranges): enqueue all source nodes simultaneously before starting BFS; this gives the minimum time from *any* source.
- **Level-order traversal** (Binary Tree Level Order Traversal): BFS on a tree, capturing `queue.size()` before each level to know how many nodes belong to the current level.
- **Recursive DFS on a tree** (Path Sum, Diameter of Binary Tree, Same Tree): no visited tracking needed because trees have no cycles.

## Common Mistakes

- **Forgetting to mark a node as visited before recursing**: if you mark it after returning, concurrent exploration of the same node causes exponential work.
- **Modifying the grid during BFS**: unlike DFS, BFS explores multiple paths in parallel. Modifying cells before all paths that could see them have been processed can corrupt results.
- **Stack overflow on large grids**: Java's default thread stack supports roughly 500–1000 recursion levels. On a 300×300 grid with a snaking island, recursive DFS will overflow. Convert to iterative with an explicit `ArrayDeque`.
- **Queue level boundary**: in BFS level-order, always freeze `int levelSize = queue.size()` before the inner loop — do not call `queue.size()` inside the loop as it changes with each `offer`.

## Why This Works

DFS works because it exhausts one connected component completely before discovering another. BFS works because a queue enforces FIFO order, which guarantees that nodes at shorter distances are dequeued and processed before nodes at longer distances.

## When NOT to Use It

- When edges have weights and you need shortest path — use Dijkstra (weighted BFS with a priority queue).
- When the graph is a DAG and you need topological ordering — use BFS-based Kahn's algorithm or DFS with a finishing-time stack.
- When the graph is effectively a sorted structure and you can use binary search instead.

## Java Implementation Notes

```java
// DFS on a grid (recursive)
private void dfs(char[][] grid, int i, int j) {
    if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == '0') return;
    grid[i][j] = '0';          // mark visited in-place
    dfs(grid, i + 1, j);
    dfs(grid, i - 1, j);
    dfs(grid, i, j + 1);
    dfs(grid, i, j - 1);
}

// BFS on a grid (multi-source)
Deque<int[]> queue = new ArrayDeque<>();
// enqueue all sources first
for (int i = 0; i < m; i++)
    for (int j = 0; j < n; j++)
        if (grid[i][j] == ROTTEN) queue.offer(new int[]{i, j});

int minutes = 0;
int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
while (!queue.isEmpty()) {
    int size = queue.size();
    for (int s = 0; s < size; s++) {
        int[] cell = queue.poll();
        for (int[] d : dirs) {
            int ni = cell[0] + d[0], nj = cell[1] + d[1];
            if (ni >= 0 && ni < m && nj >= 0 && nj < n && grid[ni][nj] == FRESH) {
                grid[ni][nj] = ROTTEN;
                queue.offer(new int[]{ni, nj});
            }
        }
    }
    if (!queue.isEmpty()) minutes++;
}
```

Store direction vectors as a `int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}}` constant to avoid repeating four symmetric `if` statements.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Connected component detection | Find all services affected by a cascading failure in a service dependency graph |
| Multi-source propagation | Simulate how a data corruption or cache invalidation spreads across a distributed system |
| Level-by-level processing | Process tasks in a dependency graph level-by-level (topological BFS) |
| Shortest path | Find the minimum number of hops between two nodes in a network topology |

## Related Problems

- [Number of Islands](../phase7_dfs_bfs/200_number_of_islands.md) — DFS connected component counting
- [Flood Fill](../phase7_dfs_bfs/733_flood_fill.md) — DFS component modification
- [Rotting Oranges](../phase7_dfs_bfs/994_rotting_oranges.md) — multi-source BFS
- [Max Area of Island](../phase7_dfs_bfs/695_max_area_of_island.md) — DFS returning component size
- [Binary Tree Level Order Traversal](../phase4_binarytree/102_binary_tree_level_order_traversal.md) — BFS on a tree
