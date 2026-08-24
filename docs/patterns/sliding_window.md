# Sliding Window

## Core Idea

Maintain a contiguous subrange of the input — the "window" — and slide it across the input by advancing the right boundary and retreating the left boundary. Rather than recomputing the window's property from scratch each time, you maintain it incrementally: add the new right element, subtract the old left element.

## Recognition Signals

- The problem asks for a maximum or minimum length, sum, or count of a *contiguous subarray* or *substring*.
- The constraint involves a property of the window that changes monotonically as the window grows or shrinks (e.g., number of distinct characters, character frequency, sum).
- Keywords: "longest subarray/substring", "at most K distinct", "no repeating characters", "permutation contained in".
- A brute-force O(n²) or O(n³) solution exists by considering every subarray, and you need to reduce it to O(n).

## Mental Model

> "Expand the right boundary to include new elements. Shrink the left boundary only when the window violates the constraint. The window is always valid."

The right pointer never moves backward. The left pointer only advances, never retreats. Together, each element is added and removed from the window at most once, giving O(n) total work.

## Invariant

At every point in the algorithm:
- The window `[left, right]` satisfies the problem constraint (for shrinking-window variants).
- The window contains all elements needed to compute the current candidate answer.
- `left <= right` always holds.

## Typical Data Structures

| Java Type | When to Use |
|-----------|-------------|
| `HashSet<Character>` | Track distinct elements; check for duplicates |
| `HashMap<Character, Integer>` | Track character frequencies within the window |
| `int[26]` or `int[128]` | Character frequency for bounded alphabets — faster than a map, no boxing |
| Single integer | Track window sum or count |

## Complexity

| | Typical |
|-|---------|
| Time | O(n) — right pointer visits each element once; left pointer advances at most n times total |
| Space | O(k) where k is the number of distinct elements tracked in the window |

## Common Variations

- **Fixed-size window**: window size is constant; slide by advancing both pointers together (Permutation in String).
- **Dynamic shrinking window**: expand right until constraint is violated, then shrink from left until valid again (Longest Substring Without Repeating Characters).
- **Dynamic window with replacement budget**: track the most frequent character and compare against a replacement budget (Longest Repeating Character Replacement).

## Common Mistakes

- **Moving `left` past `right`**: always verify the `left <= right` invariant before shrinking.
- **Not updating the window state when shrinking**: when you remove `s.charAt(left)`, you must decrement its count in the frequency structure before advancing `left`.
- **Recomputing the window property from scratch**: defeats the O(n) purpose. Maintain it incrementally — add on expand, subtract on shrink.
- **Off-by-one in fixed window**: the window size check should be `right - left + 1 == k`, not `right - left == k`.

## Why This Works

The sliding window avoids redundant computation by observing that adjacent windows differ by exactly two elements: one added on the right, one removed on the left. If the window property can be maintained incrementally in O(1), the total cost across all window positions is O(n) rather than O(n·k).

## When NOT to Use It

- When the subarray is not required to be contiguous — dynamic programming or other approaches apply.
- When the answer requires a non-contiguous selection.
- When the constraint is not monotone (shrinking the window doesn't reliably restore validity) — the two-pointer invariant breaks down.

## Java Implementation Notes

```java
// Dynamic window — Longest Substring Without Repeating
Set<Character> window = new HashSet<>();
int left = 0, max = 0;
for (int right = 0; right < s.length(); right++) {
    while (window.contains(s.charAt(right))) {
        window.remove(s.charAt(left++));  // shrink until valid
    }
    window.add(s.charAt(right));
    max = Math.max(max, right - left + 1);
}

// Fixed window — Permutation check
int[] need = new int[26], have = new int[26];
for (char c : p.toCharArray()) need[c - 'a']++;
int left = 0, matches = 0;
for (int right = 0; right < s.length(); right++) {
    int r = s.charAt(right) - 'a';
    have[r]++;
    if (have[r] == need[r]) matches++;
    if (right - left + 1 > p.length()) {           // window too big
        int l = s.charAt(left++) - 'a';
        if (have[l] == need[l]) matches--;
        have[l]--;
    }
    if (matches == 26) return true;
}
```

Prefer `int[]` over `HashMap<Character, Integer>` for character frequency — the bounded alphabet makes array access O(1) with no boxing overhead.

## Real-World Backend Applications

| Shape | Example |
|-------|---------|
| Contiguous constraint check | Rate limiting: count requests within a sliding time window and reject if over threshold |
| Longest valid range | Find the longest uninterrupted period of healthy service metrics |
| Fixed-window containment | Detect whether a known bad sequence of bytes appears within a streamed data block |
| Dynamic budget window | Allocate resources across a configurable time horizon without exceeding a budget |

## Related Problems

- [Longest Substring Without Repeating Characters](../phase1_fundamentals/slidingwindow/003_longest_substring_without_repeating_characters.md) — dynamic shrinking window
- [Longest Repeating Character Replacement](../phase1_fundamentals/slidingwindow/424_longest_repeating_character_replacement.md) — window with replacement budget
- [Permutation in String](../phase1_fundamentals/slidingwindow/567_permutation_in_string.md) — fixed-size window with frequency matching
