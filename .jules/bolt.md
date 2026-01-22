## 2026-01-22 - DecimalFormat Pattern @@ Behavior
**Learning:** In the sandbox OpenJDK 21 environment, `DecimalFormat("@@")` treats '@' as a literal, whereas on Android (ICU), it represents significant digits. This discrepancy makes verifying Android-specific formatting logic difficult in standalone Java tests on the CI/sandbox.
**Action:** Be aware that local benchmarks using `@@` will produce incorrect output strings compared to the target device. Rely on Android documentation or separate logic verification from format verification.
