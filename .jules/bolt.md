## 2025-05-15 - Helper.humanReadableByteCount Optimization
**Learning:** `DecimalFormat` creation is expensive, but even with static reuse, `Math.log` and `Math.pow` add measurable overhead compared to iterative division for formatting byte counts. Also, `Math.abs(Long.MIN_VALUE)` returns a negative number, which can cause `Math.log` to return `NaN` and crash the application.
**Action:** When formatting byte counts or similar units, prefer iterative division over logarithmic approaches for better performance and robustness, especially when called frequently in list adapters.
