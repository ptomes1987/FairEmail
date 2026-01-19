## 2024-05-22 - Correctness is part of Performance
**Learning:** Fixed a thread-safety bug (static `DecimalFormat`) while optimizing `humanReadableByteCount`. Replacing `Math.log`/`pow` with iterative division provided a speedup, which helped offset the cost of switching to the thread-safe (but slower) `String.format`.
**Action:** When fixing thread-safety issues in hot paths, look for algorithmic optimizations (like iterative division) to maintain or improve performance.
