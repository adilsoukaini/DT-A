/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Linear Search           ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           LINEAR SEARCH              ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] arr = {64, 25, 12, 22, 11, 90, 47};
        System.out.println("Array: [64, 25, 12, 22, 11, 90, 47]\n");

        // PART 1: Basic search with step output
        System.out.println("-- PART 1: Search with steps --");
        searchWithSteps(arr, 22);
        System.out.println();
        searchWithSteps(arr, 99);

        // PART 2: Find ALL occurrences
        System.out.println("\n-- PART 2: Find ALL occurrences --");
        int[] arr2 = {3, 1, 4, 1, 5, 9, 2, 6, 1, 3};
        System.out.println("Array: [3,1,4,1,5,9,2,6,1,3]");
        System.out.print("All indices of 1: ");
        findAll(arr2, 1);

        // PART 3: Search on Strings
        System.out.println("\n-- PART 3: Search on Strings --");
        String[] names = {"Alice", "Bob", "Charlie", "Diana", "Eve"};
        System.out.println("Names: [Alice, Bob, Charlie, Diana, Eve]");
        System.out.println("Index of 'Charlie': " + linearSearch(names, "Charlie"));
        System.out.println("Index of 'Zara':    " + linearSearch(names, "Zara"));
    }

    // Search with step-by-step visualization
    static void searchWithSteps(int[] arr, int target) {
        System.out.println("Searching for " + target + ":");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("  Check [%d]=%d  ", i, arr[i]);
            if (arr[i] == target) {
                System.out.println("-> FOUND at index " + i + "!");
                return;
            } else {
                System.out.println("-> not it");
            }
        }
        System.out.println("  Not found (-1)");
    }

    // Find ALL occurrences
    static void findAll(int[] arr, int target) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.print(i + " ");
                found = true;
            }
        }
        if (!found) System.out.print("none");
        System.out.println();
    }

    // Linear search on generic arrays
    static int linearSearch(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) return i;
        }
        return -1;
    }
}
