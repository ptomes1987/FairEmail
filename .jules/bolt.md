## 2024-05-23 - String.format in loops
**Learning:** String.format in loops is a massive performance bottleneck (100x+ slower) compared to char array manipulation for hex conversion.
**Action:** Always verify hex conversion utilities and replace String.format with char array lookups.
