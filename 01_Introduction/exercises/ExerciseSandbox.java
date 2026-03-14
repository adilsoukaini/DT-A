/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Introduction           ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Introduction Exercises ===\n");

        int[] arr = {64, 25, 12, 22, 11};

        System.out.println("Exercise 1: Find Min and Max");
        System.out.println("Array: "); printArray(arr);
        System.out.println("Min: " + findMin(arr) + "  (expected: 11)");
        System.out.println("Max: " + findMax(arr) + "  (expected: 64)\n");

        System.out.println("Exercise 2: Count occurrences");
        int[] arr2 = {1, 3, 2, 1, 4, 1, 2, 3};
        System.out.println("Array: "); printArray(arr2);
        System.out.println("Count of 1: " + countOccurrences(arr2, 1) + "  (expected: 3)");
        System.out.println("Count of 2: " + countOccurrences(arr2, 2) + "  (expected: 2)\n");

        System.out.println("Exercise 3: Reverse array in-place");
        int[] arr3 = {1, 2, 3, 4, 5};
        System.out.print("Before: "); printArray(arr3);
        reverseInPlace(arr3);
        System.out.print("After:  "); printArray(arr3);
        System.out.println("Expected: [5, 4, 3, 2, 1]");
    }

    /** TODO: Return the minimum value in the array */
    static int findMin(int[] arr) {
        // TODO: loop through all elements, track smallest seen
        return Integer.MAX_VALUE; // replace
    }

    /** TODO: Return the maximum value in the array */
    static int findMax(int[] arr) {
        // TODO: loop through all elements, track largest seen
        return Integer.MIN_VALUE; // replace
    }

    /** TODO: Count how many times target appears in arr */
    static int countOccurrences(int[] arr, int target) {
        // TODO: loop through arr, increment counter when arr[i] == target
        return 0; // replace
    }

    /** TODO: Reverse the array in place (no new array allowed) */
    static void reverseInPlace(int[] arr) {
        // TODO: use two pointers (left and right), swap and move toward center
        // while (left < right) { swap arr[left] and arr[right]; left++; right--; }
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
