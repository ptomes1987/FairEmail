## 2025-10-23 - [DecimalFormat and String.format]
**Learning:** Replacing String.format in loops with char array manipulation yielded ~75x speedup (1283ms -> 17ms) for hex conversion. ThreadLocal<DecimalFormat> provided thread safety without performance regression (actually appeared faster in single-threaded benchmark, likely due to JVM optimizations).
**Action:** Always scrutinize String.format inside loops and prefer char arrays for simple formatting. Use ThreadLocal for non-thread-safe formatters instead of synchronization.
