import java.util.Random;

public class HexTest {
    private static final char[] HEX_ARRAY = "0123456789abcdef".toCharArray();
    private static final char[] HEX_ARRAY_UPPER = "0123456789ABCDEF".toCharArray();

    static String hexOld(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes)
            sb.append(String.format("%02x", b));
        return sb.toString();
    }

    static String hexNew(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int v = bytes[i] & 0xFF;
            hexChars[i * 2] = HEX_ARRAY[v >>> 4];
            hexChars[i * 2 + 1] = HEX_ARRAY[v & 0x0F];
        }
        return new String(hexChars);
    }

    static String hexNewUpper(byte[] bytes) {
        char[] hexChars = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; i++) {
            int v = bytes[i] & 0xFF;
            hexChars[i * 2] = HEX_ARRAY_UPPER[v >>> 4];
            hexChars[i * 2 + 1] = HEX_ARRAY_UPPER[v & 0x0F];
        }
        return new String(hexChars);
    }

    public static void main(String[] args) {
        testCorrectness();
        benchmark();
    }

    private static void testCorrectness() {
        System.out.println("Verifying correctness...");
        byte[] bytes = new byte[256];
        for (int i = 0; i < 256; i++) {
            bytes[i] = (byte) i;
        }

        String oldResult = hexOld(bytes);
        String newResult = hexNew(bytes);

        if (!oldResult.equals(newResult)) {
            System.err.println("Verification failed!");
            System.err.println("Old: " + oldResult);
            System.err.println("New: " + newResult);
            System.exit(1);
        } else {
             System.out.println("Verification passed (lowercase).");
        }

        // Basic uppercase check
        String upperResult = hexNewUpper(bytes);
        if (!upperResult.equals(oldResult.toUpperCase())) {
             System.err.println("Verification failed (uppercase)!");
             System.exit(1);
        } else {
             System.out.println("Verification passed (uppercase).");
        }
    }

    private static void benchmark() {
        System.out.println("Benchmarking...");
        byte[] bytes = new byte[1024]; // 1KB of data
        new Random().nextBytes(bytes);

        int iterations = 10000;

        // Warmup
        for (int i = 0; i < 1000; i++) {
            hexOld(bytes);
            hexNew(bytes);
        }

        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            hexOld(bytes);
        }
        long endTime = System.nanoTime();
        double oldTimeMs = (endTime - startTime) / 1_000_000.0;

        startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            hexNew(bytes);
        }
        endTime = System.nanoTime();
        double newTimeMs = (endTime - startTime) / 1_000_000.0;

        System.out.printf("Old implementation: %.2f ms%n", oldTimeMs);
        System.out.printf("New implementation: %.2f ms%n", newTimeMs);
        System.out.printf("Speedup: %.2fx%n", oldTimeMs / newTimeMs);
    }
}
