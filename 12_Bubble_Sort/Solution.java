/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Bubble Sort             ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            BUBBLE SORT               ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] arr = {64, 25, 12, 22, 11};
        System.out.println("-- PART 1: Step-by-step visualization --");
        bubbleSortWithSteps(arr.clone());

        System.out.println("\n-- PART 2: Optimized Bubble Sort --");
        System.out.println("(stops early if no swaps in a pass)");
        int[] arr2 = {1, 2, 3, 5, 4}; // nearly sorted
        System.out.print("Nearly sorted before: "); printArray(arr2);
        int passes = bubbleSortOptimized(arr2);
        System.out.print("After: "); printArray(arr2);
        System.out.println("Passes needed: " + passes + " (vs 4 for basic version)");
    }

    static void bubbleSortWithSteps(int[] arr) {
        int n = arr.length;
        System.out.print("Start:  "); printArray(arr);
        for (int i = 0; i < n - 1; i++) {
            System.out.println("Pass " + (i + 1) + ":");
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    System.out.println("  Swap " + arr[j] + " and " + arr[j+1]);
                    int temp = arr[j]; arr[j] = arr[j+1]; arr[j+1] = temp;
                }
            }
            System.out.print("  After pass " + (i+1) + ": "); printArray(arr);
        }
    }

    // Optimized: early exit if already sorted
    static int bubbleSortOptimized(int[] arr) {
        int n = arr.length, passes = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j]; arr[j] = arr[j+1]; arr[j+1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted!
        }
        return passes;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
