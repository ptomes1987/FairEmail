## 2024-05-22 - DecimalFormat Thread Safety and Optimization
**Learning:** Static `DecimalFormat` instances are not thread-safe and can cause race conditions or incorrect formatting when accessed concurrently. Additionally, `DecimalFormat` instantiation is expensive.
**Action:** Replace static `DecimalFormat` usage with `String.format` or thread-local instances. For "significant digits" formatting (e.g. "@@"), manual implementation using `String.format` and rounding logic is a performant and thread-safe alternative that avoids external synchronization.

## 2024-05-22 - Byte Count Formatting Performance
**Learning:** Using `Math.log` and `Math.pow` for human-readable byte count calculation is slower than iterative division.
**Action:** Use an iterative division loop for calculating file size units (KB, MB, etc.) to improve performance in frequently called utility methods.
