/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Selection Sort         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Selection Sort Exercises ===\n");

        System.out.println("Exercise 1: Sort descending");
        int[] arr1 = {3, 1, 4, 1, 5, 9, 2, 6};
        selectionSortDescending(arr1);
        System.out.print("Result: "); printArray(arr1);
        System.out.println("Expected: [9, 6, 5, 4, 3, 2, 1, 1]\n");

        System.out.println("Exercise 2: Selection sort on strings by length");
        String[] words = {"banana", "fig", "apple", "kiwi", "date"};
        selectionSortByLength(words);
        System.out.print("By length: "); printStringArray(words);
        System.out.println("Expected: [fig, kiwi, date, apple, banana]\n");

        System.out.println("Exercise 3: Verify it's in-place (count swaps)");
        int[] arr3 = {5, 4, 3, 2, 1};
        int swaps = countSwaps(arr3);
        System.out.println("Swaps for [5,4,3,2,1]: " + swaps + " (max n-1 = 4 for n=5)");
    }

    /** TODO: Selection sort in descending order */
    static void selectionSortDescending(int[] arr) {
        // TODO: find MAX each pass (not min), place at front of unsorted part
    }

    /** TODO: Selection sort strings by length (shortest first) */
    static void selectionSortByLength(String[] arr) {
        // TODO: same selection sort, but compare arr[j].length() < arr[minIdx].length()
    }

    /** TODO: Return number of swaps performed */
    static int countSwaps(int[] arr) {
        // TODO: selection sort but count each swap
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

    static void printStringArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
