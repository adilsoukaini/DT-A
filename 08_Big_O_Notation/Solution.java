/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Big-O Notation          ║
 * ║   Full explanation with examples    ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           BIG-O NOTATION             ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        demonstrateO1();
        demonstrateON();
        demonstrateON2();
        demonstrateOLogN();
        demonstrateRules();
        growthTable();
    }

    // O(1) - Constant time: doesn't depend on input size
    static void demonstrateO1() {
        System.out.println("-- O(1) Constant Time --");
        // Access by index is ALWAYS 1 step, no matter array size
        int[] bigArray = new int[1_000_000];
        bigArray[500_000] = 42;
        int val = bigArray[500_000];
        System.out.println("  arr[0] for n=5:       1 step");
        System.out.println("  arr[500000] for n=1M: still 1 step! Got: " + val);
        System.out.println("  Examples: array access, HashMap.get(), Stack.push()\n");
    }

    // O(n) - Linear: grows proportionally with input
    static void demonstrateON() {
        System.out.println("-- O(n) Linear Time --");
        System.out.println("  Single loop: touches each element once");
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        int sum = 0;
        int steps = 0;
        for (int x : arr) { sum += x; steps++; }
        System.out.println("  Sum of " + arr.length + " elements: " + sum + " | steps: " + steps);
        System.out.println("  n=8 -> 8 steps.  n=1M -> 1M steps.\n");
    }

    // O(n^2) - Quadratic: nested loops
    static void demonstrateON2() {
        System.out.println("-- O(n^2) Quadratic Time --");
        System.out.println("  Nested loops: for each element, look at all others");
        int n = 5;
        int steps = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                steps++;
            }
        }
        System.out.println("  n=" + n + " -> " + steps + " steps (" + n + "^2)");
        System.out.println("  n=100 -> 10,000 steps.  n=1000 -> 1,000,000 steps.\n");
    }

    // O(log n) - Logarithmic: halves problem each step
    static void demonstrateOLogN() {
        System.out.println("-- O(log n) Logarithmic Time --");
        int n = 1024;
        int steps = 0;
        int temp = n;
        while (temp > 1) { temp /= 2; steps++; }
        System.out.println("  Binary search on n=" + n + ": " + steps + " steps");
        System.out.println("  n=1,000,000 -> only ~20 steps!");
        System.out.println("  Each step HALVES the remaining work.\n");
    }

    // Rules for simplifying Big-O
    static void demonstrateRules() {
        System.out.println("-- Big-O Simplification Rules --");
        System.out.println("  Rule 1: Drop constants");
        System.out.println("    O(2n)    -> O(n)");
        System.out.println("    O(n/2)   -> O(n)");
        System.out.println("    O(100)   -> O(1)");
        System.out.println("  Rule 2: Drop non-dominant terms");
        System.out.println("    O(n^2 + n)  -> O(n^2)  (n^2 dominates)");
        System.out.println("    O(n + log n) -> O(n)   (n dominates)");
        System.out.println("  Rule 3: Different inputs = different variables");
        System.out.println("    Two arrays a,b: nested loop = O(a*b), not O(n^2)");
        System.out.println();
    }

    // Growth rate comparison table
    static void growthTable() {
        System.out.println("-- Growth Rate Comparison --");
        System.out.printf("  %-10s %-6s %-10s %-10s %-14s %-12s%n",
            "n", "O(1)", "O(log n)", "O(n)", "O(n log n)", "O(n^2)");
        System.out.println("  " + "-".repeat(60));
        int[] ns = {1, 10, 100, 1000, 10000};
        for (int n : ns) {
            int logN = n > 1 ? (int)(Math.log(n)/Math.log(2)) : 0;
            System.out.printf("  %-10d %-6d %-10d %-10d %-14d %-12s%n",
                n, 1, logN, n, (long)n*logN,
                n <= 1000 ? String.valueOf((long)n*n) : ">1 billion");
        }
    }
}
