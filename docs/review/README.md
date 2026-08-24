# Review System

This is a lightweight progress tracker. Update it as you work through problems and patterns.

---

## Status Levels

| Status | Meaning |
|--------|---------|
| `Not Started` | Haven't attempted this yet |
| `Learning` | Read the solution; understand the approach |
| `Recall Needed` | Can read the solution but cannot reconstruct it without looking |
| `Can Solve` | Can reconstruct the solution from memory for this exact problem |
| `Can Explain` | Can explain *why* the algorithm works, including the invariant |
| `Can Apply` | Can recognize the pattern in an unfamiliar problem and derive the approach |
| `Mastered` | Can apply the pattern under time pressure, discuss trade-offs, and connect to production scenarios |

---

## Two Dimensions

Track **Solve** and **Apply** separately. They are distinct skills:

- **Solve**: "I can reproduce this specific implementation from memory."
- **Apply**: "I can recognize the pattern in a problem I've never seen and derive the approach."

A problem moves from `Can Solve` to `Can Apply` when you can look at a completely new problem and identify the same pattern without being told what it is.

---

## Review Workflow

**Daily review (15 min):**
1. Pick one problem at `Recall Needed`.
2. Without opening the solution, reconstruct the algorithm on paper or in an IDE.
3. Open the solution and compare.
4. If correct: advance the status. If not: stay at `Recall Needed`.

**Weekly review (30 min):**
1. Pick one pattern.
2. Open the pattern document and read only the Mental Model and Invariant.
3. For each linked problem at `Can Solve`, attempt to reconstruct without reading the problem doc.
4. Open one linked scenario and attempt the Recognition Challenge.

**Adding a new problem:**
1. Set Solve = `Learning` after reading the solution.
2. Set Apply = `Not Started` until you can identify the pattern independently.
3. Update the progress table in `progress.md`.

---

## Progress Table

See [progress.md](progress.md) for the full problem tracking table.
