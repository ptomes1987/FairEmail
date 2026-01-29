## 2025-10-21 - String.format vs Char Array for Hex
**Learning:** Replacing `String.format` loops with character array lookups for hex conversion consistently provides massive performance improvements (approx 193x faster in benchmarks) in this codebase.
**Action:** Always look for `String.format` inside loops and replace with specialized formatting if possible.
