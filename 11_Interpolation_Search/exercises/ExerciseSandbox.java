/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Interpolation Search   ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Interpolation Search Exercises ===\n");

        int[] uniform = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50};

        System.out.println("Exercise 1: Implement interpolation search");
        System.out.println("Search for 25: index " + interpolationSearch(uniform, 25) + " (expected: 4)");
        System.out.println("Search for 50: index " + interpolationSearch(uniform, 50) + " (expected: 9)");
        System.out.println("Search for 7:  index " + interpolationSearch(uniform, 7) + " (expected: -1)\n");

        System.out.println("Exercise 2: Count comparisons");
        System.out.println("Comparisons to find 35: " + countComparisons(uniform, 35));
        System.out.println("(For uniform data, interpolation often finds it in 1-2 steps)\n");

        System.out.println("Exercise 3: When does it perform worst?");
        int[] exponential = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512};
        System.out.println("Exponential array search for 64: " + interpolationSearch(exponential, 64));
        System.out.println("(Non-uniform data causes more mis-estimations)");
    }

    /**
     * TODO Exercise 1: Implement interpolation search.
     * Formula: pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
     */
    static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            // TODO: calculate pos using the formula
            // if arr[pos] == target: return pos
            // if arr[pos] < target:  low = pos + 1
            // else: high = pos - 1
        }
        return -1;
    }

    /** TODO Exercise 2: Same as above, but return number of comparisons made */
    static int countComparisons(int[] arr, int target) {
        // TODO: same as interpolationSearch but increment a counter each iteration
        return 0;
    }
}
