## 2024-05-22 - Helper.hex optimization
**Learning:** `String.format` inside a loop for byte-to-hex conversion is a major bottleneck (found ~150x slowdown).
**Action:** Replace with `char[]` lookup table and bitwise operations for critical paths.
