/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Binary Search           ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           BINARY SEARCH              ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] arr = {2, 5, 8, 12, 16, 23, 38, 45, 57, 72, 91};
        System.out.println("Array (MUST be sorted!): ");
        printArray(arr);

        System.out.println("\n-- PART 1: Iterative Binary Search --\n");
        searchWithSteps(arr, 38);

        System.out.println("\n-- PART 2: Searching for missing value --\n");
        searchWithSteps(arr, 50);

        System.out.println("\n-- PART 3: Recursive Binary Search --\n");
        int target = 72;
        int result = binarySearchRecursive(arr, target, 0, arr.length - 1);
        System.out.println("Searching for " + target + " (recursive): index " + result);

        System.out.println("\n-- PART 4: Linear vs Binary comparison --\n");
        compareSearches(arr, 91); // worst case for linear
    }

    // Iterative Binary Search with step-by-step output
    static int searchWithSteps(int[] arr, int target) {
        System.out.println("Searching for: " + target);
        int left = 0, right = arr.length - 1, step = 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // avoids integer overflow
            System.out.printf("  Step %d: left=%d, right=%d, mid=%d, arr[mid]=%d%n",
                step++, left, right, mid, arr[mid]);

            if (arr[mid] == target) {
                System.out.println("  Found " + target + " at index " + mid + "!");
                return mid;
            } else if (arr[mid] < target) {
                System.out.println("  " + arr[mid] + " < " + target + " -> search RIGHT half");
                left = mid + 1;
            } else {
                System.out.println("  " + arr[mid] + " > " + target + " -> search LEFT half");
                right = mid - 1;
            }
        }
        System.out.println("  " + target + " not found");
        return -1;
    }

    // Recursive Binary Search
    static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) return -1; // base case: not found

        int mid = left + (right - left) / 2;

        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) return binarySearchRecursive(arr, target, mid + 1, right);
        else return binarySearchRecursive(arr, target, left, mid - 1);
    }

    // Compare Linear vs Binary
    static void compareSearches(int[] arr, int target) {
        System.out.println("Searching for " + target + " in array of size " + arr.length + ":");

        // Linear search
        int linearSteps = 0;
        for (int i = 0; i < arr.length; i++) {
            linearSteps++;
            if (arr[i] == target) break;
        }

        // Binary search (count steps)
        int binarySteps = 0;
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            binarySteps++;
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) break;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }

        System.out.println("  Linear Search steps: " + linearSteps);
        System.out.println("  Binary Search steps: " + binarySteps);
        System.out.println("  For 1,000,000 elements: Linear=1,000,000  Binary=~20");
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
