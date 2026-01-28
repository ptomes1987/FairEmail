## 2025-10-21 - Hex String Conversion Optimization
**Learning:** `String.format("%02x", b)` inside a loop is extremely slow due to parsing overhead and string allocation.
**Action:** Replace with `char[]` lookup table and bitwise operations. In this codebase, it resulted in ~170x performance improvement (1178ms -> 6.8ms for 10000 iterations of SHA-256 size buffer). Ensure to handle both lowercase (standard) and uppercase (fingerprints) requirements.
