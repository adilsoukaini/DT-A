/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Interpolation Search    ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       INTERPOLATION SEARCH           ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] uniform = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        System.out.println("Uniform array: [10,20,30,...,100]\n");

        System.out.println("-- PART 1: Search with steps (uniform array) --");
        searchWithSteps(uniform, 70);

        System.out.println("\n-- PART 2: Compare steps with Binary Search --");
        compareWithBinary(uniform, 70);
        compareWithBinary(uniform, 10); // at the very start

        System.out.println("\n-- PART 3: Non-uniform array (interpolation less optimal) --");
        int[] nonUniform = {1, 3, 7, 15, 31, 63, 127, 255, 511, 1023};
        System.out.println("Non-uniform: [1,3,7,15,31,63,127,255,511,1023]");
        System.out.println("Search for 63: index " + interpolationSearch(nonUniform, 63));
    }

    static int searchWithSteps(int[] arr, int target) {
        System.out.println("Searching for " + target + " with interpolation:");
        int low = 0, high = arr.length - 1, step = 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            System.out.printf("  Step %d: low=%d, high=%d, pos=%d, arr[pos]=%d%n",
                step++, low, high, pos, arr[pos]);
            if (arr[pos] == target) {
                System.out.println("  FOUND at index " + pos + " in " + (step-1) + " step(s)!");
                return pos;
            }
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        System.out.println("  Not found");
        return -1;
    }

    static void compareWithBinary(int[] arr, int target) {
        int interpSteps = 0, binarySteps = 0;

        // Count interpolation steps
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            interpSteps++;
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            if (arr[pos] == target) break;
            if (arr[pos] < target) low = pos + 1; else high = pos - 1;
        }

        // Count binary search steps
        low = 0; high = arr.length - 1;
        while (low <= high) {
            binarySteps++;
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) break;
            if (arr[mid] < target) low = mid + 1; else high = mid - 1;
        }

        System.out.printf("Search for %3d: Interpolation=%d steps, Binary=%d steps%n",
            target, interpSteps, binarySteps);
    }

    static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) { return arr[low] == target ? low : -1; }
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            if (arr[pos] == target) return pos;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }
}
