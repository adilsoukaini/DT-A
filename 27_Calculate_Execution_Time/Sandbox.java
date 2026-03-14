/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Calculate Execution Time ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Measuring execution time helps you VERIFY Big-O claims
 * and compare different algorithm implementations.
 *
 * Java provides:
 *   System.nanoTime()       -- high-precision timer in nanoseconds
 *   System.currentTimeMillis() -- wall clock in milliseconds
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Execution Time Sandbox ===\n");

        int n = 100_000;

        // Time a simple O(n) operation
        long start = System.nanoTime();
        long sum = 0;
        for (int i = 0; i < n; i++) sum += i;
        long end = System.nanoTime();
        System.out.printf("O(n)  sum(0..%,d)  = %,d | Time: %,d ns%n", n, sum, (end - start));

        // Time an O(n^2) operation
        start = System.nanoTime();
        long count = 0;
        int m = 1_000; // smaller n to avoid waiting too long
        for (int i = 0; i < m; i++)
            for (int j = 0; j < m; j++) count++;
        end = System.nanoTime();
        System.out.printf("O(n^2) nested loops n=%,d | Time: %,d ns%n", m, (end - start));

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Time a sort operation
        // int[] arr = generateRandom(10000);
        // start = System.nanoTime();
        // Arrays.sort(arr);
        // end = System.nanoTime();
        // System.out.println("Sort 10,000 elements: " + (end-start) + " ns");

        // TODO 2: Compare linear search vs binary search on large array
        // See how much faster binary search is in practice!
    }

    static int[] generateRandom(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = (int)(Math.random() * 1000000);
        return arr;
    }
}
