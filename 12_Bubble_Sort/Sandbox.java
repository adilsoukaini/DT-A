/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Bubble Sort              ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Bubble Sort repeatedly swaps adjacent elements
 * that are out of order. Large elements "bubble up"
 * to their correct position.
 *
 * Time: O(n^2) -- simple but slow for large arrays.
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Bubble Sort Sandbox ===\n");

        int[] arr = {64, 25, 12, 22, 11};
        System.out.print("Before: "); printArray(arr);

        bubbleSort(arr);

        System.out.print("After:  "); printArray(arr);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Try with your own array
        // int[] myArr = {5, 3, 8, 1, 2};
        // bubbleSort(myArr);
        // printArray(myArr);

        // TODO 2: Count how many swaps are made
        // Hint: add a counter inside the swap block

        // TODO 3: Add optimization: if no swaps in a pass, array is already sorted
        // (makes best case O(n) instead of O(n^2))
    }

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            // Each pass bubbles the largest unsorted element to position (n-1-i)
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap adjacent elements
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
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
