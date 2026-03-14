/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Linear Search          ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Linear Search Exercises ===\n");

        System.out.println("Exercise 1: Find max and its index");
        int[] arr = {3, 9, 1, 7, 5, 8, 2};
        int[] result = findMaxWithIndex(arr);
        System.out.println("Max = " + result[0] + " at index " + result[1] + " (expected: 9 at index 1)\n");

        System.out.println("Exercise 2: Count occurrences");
        int[] arr2 = {1, 2, 1, 3, 1, 4, 1};
        System.out.println("Count of 1: " + countOccurrences(arr2, 1) + " (expected: 4)\n");

        System.out.println("Exercise 3: Find using custom condition");
        int[] arr3 = {10, 23, 5, 17, 8, 42, 3};
        System.out.println("First even number: " + findFirstEven(arr3) + " (expected: 10)");
        System.out.println("First > 20:        " + findFirstGreaterThan(arr3, 20) + " (expected: 23)");
    }

    /** TODO: Return [maxValue, maxIndex] */
    static int[] findMaxWithIndex(int[] arr) {
        // TODO: track both the max value and its index
        return new int[]{-1, -1};
    }

    /** TODO: Count how many times target appears */
    static int countOccurrences(int[] arr, int target) {
        // TODO: linear scan, count matches
        return 0;
    }

    /** TODO: Return the first even number, or -1 if none */
    static int findFirstEven(int[] arr) {
        // TODO: linear scan, return first where arr[i] % 2 == 0
        return -1;
    }

    /** TODO: Return first element greater than threshold, or -1 */
    static int findFirstGreaterThan(int[] arr, int threshold) {
        // TODO: linear scan, return first where arr[i] > threshold
        return -1;
    }
}
