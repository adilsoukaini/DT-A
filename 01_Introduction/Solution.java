/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Introduction to DSA     ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     INTRODUCTION TO DSA              ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // === PART 1: Why Data Structures Matter ===
        System.out.println("-- PART 1: What is a Data Structure? --\n");

        // The same data can be stored in different ways, each with tradeoffs.
        // Example: a list of student scores

        // Option A: Array -- fast access by index, fixed size
        int[] scores = {85, 92, 78, 95, 88};
        System.out.println("Array of scores:");
        printArray(scores);
        System.out.println("  Access score[2] = " + scores[2] + "  (instant! O(1))");

        // Option B: Conceptually a linked list -- flexible size, slower access
        System.out.println("\nLinked List: [85] -> [92] -> [78] -> [95] -> [88] -> null");
        System.out.println("  Access index 2 requires traversal from head... O(n)");

        // === PART 2: What is an Algorithm? ===
        System.out.println("\n-- PART 2: What is an Algorithm? --\n");

        // An algorithm is a step-by-step procedure. Same problem, different algorithms:
        int[] nums = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.println("Array: "); printArray(nums);

        System.out.println("\nFind max -- O(n): scan every element");
        System.out.println("  Max = " + findMax(nums) + " (checked all " + nums.length + " elements)");

        System.out.println("\nSort then find max -- O(n log n): overkill just for max!");
        System.out.println("  Would sort first, then take last element -- wasteful here");

        // === PART 3: Why Big-O Matters ===
        System.out.println("\n-- PART 3: Algorithm Efficiency Preview --\n");

        int[] sizes = {10, 100, 1000, 1000000};
        System.out.printf("%-12s %-10s %-15s %-10s%n", "Input Size", "O(1)", "O(n)", "O(n^2)");
        System.out.println("--------------------------------------------------");
        for (int n : sizes) {
            System.out.printf("%-12d %-10d %-15d %-10s%n",
                n, 1, n, n <= 1000 ? String.valueOf((long)n*n) : "1 trillion+");
        }

        System.out.println("\nChoosing the RIGHT data structure and algorithm");
        System.out.println("can be the difference between 1 second and 1 hour!");
    }

    static int findMax(int[] arr) {
        int max = arr[0];
        for (int n : arr) if (n > max) max = n;
        return max;
    }

    static void printArray(int[] arr) {
        System.out.print("  [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
