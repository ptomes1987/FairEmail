## 2024-05-23 - Helper.humanReadableByteCount Optimization
**Learning:** `Math.log` and `Math.pow` are relatively expensive operations. For calculating file size units (KB, MB, GB, etc.), an iterative division approach is significantly faster (approx 40-50%) and cleaner than using logarithms, especially when the exponent range is small (0-6).
**Action:** When converting linear scales to logarithmic scales (like byte units) where the range is known and small, prefer simple loops over expensive math functions.
