/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Binary Search          ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Binary Search Exercises ===\n");

        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};

        System.out.println("Exercise 1: Find First Occurrence");
        int[] dupes = {1, 2, 2, 2, 3, 4, 5};
        System.out.println("Array: {1,2,2,2,3,4,5}");
        System.out.println("First occurrence of 2: " + findFirst(dupes, 2) + " (expected: 1)\n");

        System.out.println("Exercise 2: Search in Rotated Sorted Array");
        int[] rotated = {7, 9, 11, 13, 1, 3, 5};
        System.out.println("Rotated array: {7,9,11,13,1,3,5}");
        System.out.println("Search for 1: index " + searchRotated(rotated, 1) + " (expected: 4)");
        System.out.println("Search for 11: index " + searchRotated(rotated, 11) + " (expected: 2)\n");

        System.out.println("Exercise 3: Count occurrences of target");
        int[] arr3 = {1, 2, 2, 2, 3, 4, 4, 5};
        System.out.println("Array: {1,2,2,2,3,4,4,5}");
        System.out.println("Count of 2: " + countOccurrences(arr3, 2) + " (expected: 3)");
        System.out.println("Count of 4: " + countOccurrences(arr3, 4) + " (expected: 2)");
    }

    /**
     * TODO Exercise 1: Find the FIRST occurrence of target in a sorted array with duplicates.
     * Normal binary search returns any match. This must return the leftmost index.
     * Hint: when you find the target, don't return immediately — keep searching LEFT.
     */
    static int findFirst(int[] arr, int target) {
        // TODO: modify binary search to continue searching left when target is found
        return -1; // replace this
    }

    /**
     * TODO Exercise 2: Search in a rotated sorted array.
     * The array was sorted then rotated at some pivot.
     * Example: [1,2,3,4,5] rotated to [4,5,1,2,3]
     * Hint: one half is always normally sorted. Figure out which half, then decide.
     */
    static int searchRotated(int[] arr, int target) {
        // TODO: implement binary search for rotated array
        // At each step, one half is always sorted normally.
        // Check if target is in the sorted half -> search there
        // Otherwise search the other half
        return -1; // replace this
    }

    /**
     * TODO Exercise 3: Count occurrences of target using binary search.
     * Use binary search to find the first and last occurrence.
     * Count = lastIndex - firstIndex + 1
     */
    static int countOccurrences(int[] arr, int target) {
        // TODO: find first index, find last index, return difference + 1
        return 0; // replace this
    }
}
