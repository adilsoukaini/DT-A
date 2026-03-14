/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISE SOLUTIONS: Big-O Notation ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Big-O Exercise Solutions ===\n");

        int[] arr = {1,2,3,4,5,6,7,8};
        int n = arr.length;

        System.out.println("Exercise 1: Big-O classifications");
        System.out.println("  constantTime:    O(1)       -- single operation, no loop");
        System.out.println("  linearTime:      O(n)       -- one loop over all elements");
        System.out.println("  quadraticTime:   O(n^2)     -- nested loops");
        System.out.println("  logarithmicTime: O(log n)   -- halves n each step");

        System.out.println("\nExercise 2: Two sequential loops");
        System.out.println("  O(n) + O(n) = O(2n) = O(n)  (drop the constant 2)");

        System.out.println("\nExercise 3: Search implementations");
        int[] sorted = {1,2,3,4,5,6,7,8,9,10};
        System.out.println("  linearSearch(7)  = index " + linearSearch(sorted, 7) + "  O(n)");
        System.out.println("  binarySearch(7)  = index " + binarySearch(sorted, 7) + "  O(log n)");
        System.out.println("  For n=1,000,000: linear might take 1M steps, binary takes ~20");
    }

    // O(1) - Direct access, no iteration
    static int constantTime(int[] arr) {
        return arr[0]; // one step regardless of array size
    }

    // O(n) - Single pass
    static int linearTime(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x; // n iterations
        return sum;
    }

    // O(n^2) - Nested loops, n*n iterations
    static int quadraticTime(int n) {
        int count = 0;
        for (int i = 0; i < n; i++)       // n iterations
            for (int j = 0; j < n; j++)   // n iterations each
                count++;
        return count; // = n^2
    }

    // O(log n) - Halving each step
    static int logarithmicTime(int n) {
        int steps = 0;
        while (n > 1) { n /= 2; steps++; } // log2(n) iterations
        return steps;
    }

    // O(n) linear search
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i; // found
        }
        return -1; // not found
    }

    // O(log n) binary search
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
}
