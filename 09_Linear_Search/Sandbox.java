/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Linear Search            ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Linear Search checks EVERY element from left to right
 * until it finds the target or reaches the end.
 *
 * Works on UNSORTED arrays!
 * Time: O(n) — in the worst case, checks all n elements.
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Linear Search Sandbox ===\n");

        int[] arr = {64, 25, 12, 22, 11, 90, 47};
        System.out.println("Array (unsorted): ");
        printArray(arr);

        int target = 22;
        int result = linearSearch(arr, target);
        System.out.println("\nSearching for " + target + "...");
        System.out.println("Found at index: " + result);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Search for something not in the array
        // System.out.println(linearSearch(arr, 999)); // should be -1

        // TODO 2: Search for the first and last elements
        // System.out.println("First element (64): index " + linearSearch(arr, 64));
        // System.out.println("Last element (47): index " + linearSearch(arr, 47));

        // TODO 3: Search in a String array
        // String[] names = {"Alice", "Bob", "Charlie"};
        // for (int i=0; i<names.length; i++)
        //     if (names[i].equals("Bob")) System.out.println("Bob at index " + i);
    }

    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i; // found!
        }
        return -1; // not found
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
