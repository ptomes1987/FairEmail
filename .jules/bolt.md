## 2025-10-21 - String.format vs Char Array for Hex
**Learning:** `String.format("%02x", b)` inside a loop is extremely slow (~200x slower) compared to direct character array manipulation for hex conversion.
**Action:** Always prefer character array manipulation or `Integer.toHexString` (with padding) for high-frequency hex conversion.
