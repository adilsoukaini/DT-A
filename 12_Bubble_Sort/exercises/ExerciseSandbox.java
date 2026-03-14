/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Bubble Sort            ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Bubble Sort Exercises ===\n");

        System.out.println("Exercise 1: Sort descending (largest first)");
        int[] arr1 = {3, 1, 4, 1, 5, 9, 2, 6};
        bubbleSortDescending(arr1);
        System.out.print("Result: "); printArray(arr1);
        System.out.println("Expected: [9, 6, 5, 4, 3, 2, 1, 1]\n");

        System.out.println("Exercise 2: Count swaps");
        int[] arr2 = {5, 4, 3, 2, 1};
        int swaps = countSwaps(arr2);
        System.out.println("Swaps to sort [5,4,3,2,1]: " + swaps + " (expected: 10)\n");

        System.out.println("Exercise 3: Optimized bubble sort");
        int[] arr3 = {1, 2, 3, 4, 5};
        int passes = optimizedBubbleSort(arr3);
        System.out.println("Passes for already-sorted [1,2,3,4,5]: " + passes + " (expected: 1)");
    }

    /** TODO: Sort in descending order (largest first) */
    static void bubbleSortDescending(int[] arr) {
        // TODO: same as bubble sort but swap when arr[j] < arr[j+1]
    }

    /** TODO: Return total number of swaps performed */
    static int countSwaps(int[] arr) {
        // TODO: bubble sort with a swap counter
        return 0;
    }

    /** TODO: Return number of passes needed (stop early if no swaps) */
    static int optimizedBubbleSort(int[] arr) {
        // TODO: standard bubble sort with swapped flag
        // if no swaps in a pass, break early and return pass count
        return 0;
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
