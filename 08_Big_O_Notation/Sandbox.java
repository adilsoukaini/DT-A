/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Big-O Notation           ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Big-O notation describes HOW FAST an algorithm grows
 * as the input size grows. It ignores constants and focuses
 * on the dominant term.
 *
 * Common complexities (best to worst):
 *   O(1)       - Constant
 *   O(log n)   - Logarithmic
 *   O(n)       - Linear
 *   O(n log n) - Linearithmic
 *   O(n^2)     - Quadratic
 *   O(2^n)     - Exponential
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Big-O Sandbox ===\n");

        int n = 8;
        System.out.println("For n = " + n + ":\n");

        // O(1) - same time regardless of n
        System.out.println("O(1)     - constant:       1 operation");

        // O(log n)
        int logSteps = 0;
        int temp = n;
        while (temp > 1) { temp /= 2; logSteps++; }
        System.out.println("O(log n) - logarithmic:    " + logSteps + " operations");

        // O(n)
        System.out.println("O(n)     - linear:         " + n + " operations");

        // O(n^2)
        System.out.println("O(n^2)   - quadratic:      " + (n*n) + " operations");

        // O(2^n)
        System.out.println("O(2^n)   - exponential:    " + (int)Math.pow(2,n) + " operations");

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: What is the Big-O of this code?
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < n; j++) {
        //         System.out.print(i + "," + j + " ");
        //     }
        // }
        // Answer: O(n^2) -- nested loops

        // TODO 2: What about this?
        // for (int i = 0; i < n; i++) System.out.println(i);
        // for (int j = 0; j < n; j++) System.out.println(j);
        // Answer: O(n) + O(n) = O(2n) = O(n) -- we drop constants!

        // TODO 3: Identify the Big-O of binarySearch vs linearSearch
        System.out.println("Binary search log(8)  = " + logSteps + " steps");
        System.out.println("Linear search max n   = " + n + " steps");
    }
}
