/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Binary Search            ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Binary search finds a value in a SORTED array.
 * It halves the search space each step -> O(log n)
 *
 * Like guessing a number 1-100:
 *   Guess 50 -> "too high" -> search 1-49
 *   Guess 25 -> "too low"  -> search 26-49
 *   Guess 37 -> "correct!" -> found in 3 steps!
 */
public class Sandbox {

    public static void main(String[] args) {
        // IMPORTANT: Array must be SORTED for binary search!
        int[] sortedArray = {2, 5, 8, 12, 16, 23, 38, 45, 57, 72, 91};

        System.out.println("=== Binary Search Sandbox ===\n");
        System.out.println("Array: ");
        printArray(sortedArray);

        // Pre-loaded demo: search for 23
        int target = 23;
        int result = binarySearch(sortedArray, target);
        System.out.println("\nSearching for " + target + "...");
        System.out.println("Found at index: " + result);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Search for a value you know is in the array
        // int myTarget = 45;
        // System.out.println("Searching for " + myTarget + ": index " + binarySearch(sortedArray, myTarget));

        // TODO 2: Search for a value NOT in the array (should return -1)
        // int missing = 100;
        // System.out.println("Searching for " + missing + ": index " + binarySearch(sortedArray, missing));

        // TODO 3: Try implementing binary search yourself below!
        // Fill in the myBinarySearch method at the bottom.
    }

    // Binary search implementation (see Solution.java for the full walkthrough!)
    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // TODO: Implement your own version here!
    static int myBinarySearch(int[] arr, int target) {
        // Your code here...
        return -1;
    }

    static void printArray(int[] arr) {
        System.out.print("Indices: ");
        for (int i = 0; i < arr.length; i++) System.out.printf("[%2d]", i);
        System.out.println();
        System.out.print("Values:  ");
        for (int val : arr) System.out.printf("[%2d]", val);
        System.out.println();
    }
}
