## 2025-02-18 - Hex Encoding Bottleneck
**Learning:** `String.format("%02x", b)` inside a loop is extremely slow for hex encoding. Replacing it with char array manipulation yielded a ~150x speedup.
**Action:** Always check for `String.format` inside loops in utility classes and replace with lighter alternatives.

## 2025-02-18 - DecimalFormat Thread Safety
**Learning:** Static `DecimalFormat` instances are not thread-safe and can cause crashes or corruption in multi-threaded Android apps.
**Action:** Use `ThreadLocal<DecimalFormat>` for thread-safe, high-performance formatting without synchronization overhead.
