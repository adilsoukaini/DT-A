import java.util.Random;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Quick Sort              ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    static Random rand = new Random(42);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            QUICK SORT                ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] arr = {10, 7, 8, 9, 1, 5};
        System.out.println("-- PART 1: Step-by-step partitioning --");
        partitionDemo(new int[]{3,6,8,10,1,2,1}, 0, 6);

        System.out.println("\n-- PART 2: Standard Quick Sort --");
        System.out.print("Before: "); printArray(arr);
        quickSort(arr, 0, arr.length - 1);
        System.out.print("After:  "); printArray(arr);

        System.out.println("\n-- PART 3: Randomized Quick Sort (avoids worst case) --");
        int[] arr2 = {1, 2, 3, 4, 5}; // sorted = worst case for basic quicksort
        System.out.print("Sorted input before: "); printArray(arr2);
        quickSortRandom(arr2, 0, arr2.length - 1);
        System.out.print("After randomized QS: "); printArray(arr2);
    }

    static void partitionDemo(int[] arr, int low, int high) {
        System.out.println("Partitioning [3,6,8,10,1,2,1] with pivot=" + arr[high] + " (last element)");
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++) {
            System.out.printf("  arr[%d]=%d %s pivot(%d): %s%n",
                j, arr[j], arr[j] < pivot ? "<" : ">=", pivot,
                arr[j] < pivot ? "swap to left side" : "leave in place");
            if (arr[j] < pivot) {
                i++;
                int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            }
        }
        int t = arr[i+1]; arr[i+1] = arr[high]; arr[high] = t;
        System.out.println("Pivot placed at index " + (i+1));
        System.out.print("Result: "); printArray(arr);
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) { i++; int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
        }
        int t = arr[i+1]; arr[i+1] = arr[high]; arr[high] = t;
        return i + 1;
    }

    static void quickSortRandom(int[] arr, int low, int high) {
        if (low < high) {
            // Randomize pivot to avoid O(n^2) on sorted input
            int randomIdx = low + rand.nextInt(high - low + 1);
            int t = arr[randomIdx]; arr[randomIdx] = arr[high]; arr[high] = t;
            int pi = partition(arr, low, high);
            quickSortRandom(arr, low, pi - 1);
            quickSortRandom(arr, pi + 1, high);
        }
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
