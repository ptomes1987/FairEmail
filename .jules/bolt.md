## 2025-07-16 - ThreadLocal vs String.format for Decimal Formatting
**Learning:** `String.format` is significantly slower (~30-50% slower) than `DecimalFormat` for simple formatting tasks, even when `DecimalFormat` is wrapped in `ThreadLocal` for thread safety.
**Action:** Use `ThreadLocal<DecimalFormat>` in performance-critical paths where localization or complex formatting is needed but thread safety is required, instead of creating new formatters or using `String.format`.
