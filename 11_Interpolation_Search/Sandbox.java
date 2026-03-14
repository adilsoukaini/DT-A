/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Interpolation Search     ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Interpolation Search is an IMPROVED binary search for
 * UNIFORMLY DISTRIBUTED sorted arrays.
 *
 * Instead of always checking the middle, it ESTIMATES where
 * the target likely is, like looking for "Smith" in a phone book:
 * you'd open near the end, not the middle!
 *
 * Formula: pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Interpolation Search Sandbox ===\n");

        // Works best on uniformly distributed sorted arrays
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        System.out.println("Uniform array (evenly spaced):");
        printArray(arr);

        int target = 70;
        int result = interpolationSearch(arr, target);
        System.out.println("\nSearching for " + target + ": found at index " + result);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Search for values at different positions
        // System.out.println("Search 10: " + interpolationSearch(arr, 10));
        // System.out.println("Search 100: " + interpolationSearch(arr, 100));
        // System.out.println("Search 55: " + interpolationSearch(arr, 55)); // not in array

        // TODO 2: Compare with binary search on this uniform array
        // (Interpolation should find it in fewer steps!)
    }

    static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) {
                if (arr[low] == target) return low;
                return -1;
            }
            // Estimate position using linear interpolation
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            if (arr[pos] == target) return pos;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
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
