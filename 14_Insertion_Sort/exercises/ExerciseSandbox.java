/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Insertion Sort         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Insertion Sort Exercises ===\n");

        System.out.println("Exercise 1: Sort descending");
        int[] arr1 = {3, 1, 4, 1, 5, 9};
        insertionSortDescending(arr1);
        System.out.print("Result: "); printArray(arr1);
        System.out.println("Expected: [9, 5, 4, 3, 1, 1]\n");

        System.out.println("Exercise 2: Insertion sort on strings (alphabetical)");
        String[] words = {"banana", "apple", "cherry", "date"};
        insertionSortStrings(words);
        System.out.print("Result: "); printStringArray(words);
        System.out.println("Expected: [apple, banana, cherry, date]\n");

        System.out.println("Exercise 3: Binary Insertion Sort");
        System.out.println("(Use binary search to find the insertion point)");
        int[] arr3 = {5, 2, 4, 6, 1, 3};
        binaryInsertionSort(arr3);
        System.out.print("Result: "); printArray(arr3);
        System.out.println("Expected: [1, 2, 3, 4, 5, 6]");
    }

    /** TODO: Sort in descending order */
    static void insertionSortDescending(int[] arr) {
        // TODO: change condition to arr[j] < key (instead of arr[j] > key)
    }

    /** TODO: Sort strings alphabetically using insertion sort */
    static void insertionSortStrings(String[] arr) {
        // TODO: use arr[j].compareTo(key) > 0 for comparison
    }

    /**
     * TODO: Binary Insertion Sort.
     * Use binary search to find where to insert (reduces comparisons to O(log n) per element).
     * Still O(n^2) overall due to shifting, but fewer comparisons.
     */
    static void binaryInsertionSort(int[] arr) {
        // TODO: for each i, binary search in arr[0..i-1] to find insertion position
        // then shift elements from that position right and insert
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
    static void printStringArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
