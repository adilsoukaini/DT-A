/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Selection Sort           ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Selection Sort finds the MINIMUM element and places it at the front.
 * Then finds next minimum and places it second. And so on.
 *
 * Like sorting playing cards by repeatedly selecting the smallest.
 * Time: O(n^2) always (same comparisons regardless of input)
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Selection Sort Sandbox ===\n");

        int[] arr = {64, 25, 12, 22, 11};
        System.out.print("Before: "); printArray(arr);

        selectionSort(arr);

        System.out.print("After:  "); printArray(arr);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Trace it manually for [5, 3, 8, 1, 2]
        // Pass 1: min=1 at idx 3, swap with idx 0 -> [1, 3, 8, 5, 2]
        // Pass 2: min=2 at idx 4, swap with idx 1 -> [1, 2, 8, 5, 3]
        // etc.

        // TODO 2: Sort strings by length
        // String[] words = {"banana", "fig", "apple", "kiwi"};
        // (sort by word.length(), shortest first)
    }

    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            // Find the minimum element in the unsorted portion
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            // Swap minimum with the first unsorted position
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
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
