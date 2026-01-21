## 2026-01-21 - Thread safety and Iterative Division in Helper
**Learning:** Static `DecimalFormat` is not thread-safe and can cause concurrency issues. Also, `Math.log` and `Math.pow` are relatively expensive compared to simple iterative division for small ranges like byte units.
**Action:** Use `ThreadLocal<DecimalFormat>` for thread-safe formatting in utility classes. Prefer iterative division for magnitude calculation when the number of steps is small.
