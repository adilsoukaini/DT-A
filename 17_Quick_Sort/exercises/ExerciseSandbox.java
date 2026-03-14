import java.util.Random;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Quick Sort             ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    static Random rand = new Random(42);

    public static void main(String[] args) {
        System.out.println("=== Quick Sort Exercises ===\n");

        System.out.println("Exercise 1: Quick Select (find Kth smallest)");
        int[] arr1 = {7, 10, 4, 3, 20, 15};
        System.out.println("3rd smallest of {7,10,4,3,20,15}: " + quickSelect(arr1.clone(), 0, arr1.length-1, 3) + " (expected: 7)");

        System.out.println("\nExercise 2: Three-way partition (Dutch National Flag)");
        int[] arr2 = {2, 0, 2, 1, 1, 0};
        threeWayPartition(arr2);
        System.out.print("Result: "); printArray(arr2);
        System.out.println("Expected: [0,0,1,1,2,2] (all 0s, then 1s, then 2s)\n");

        System.out.println("Exercise 3: Recursive Quick Sort implementation");
        int[] arr3 = {64, 25, 12, 22, 11};
        quickSort(arr3, 0, arr3.length - 1);
        System.out.print("Result: "); printArray(arr3);
        System.out.println("Expected: [11,12,22,25,64]");
    }

    /** TODO Exercise 1: QuickSelect - find the Kth smallest element in O(n) average */
    static int quickSelect(int[] arr, int low, int high, int k) {
        // TODO: partition the array, check if pivot position == k-1
        // if so, return arr[pi]
        // if k-1 < pi, recurse left; else recurse right
        return -1;
    }

    /** TODO Exercise 2: Three-way partition (Dutch National Flag Problem)
     *  Sort an array of 0s, 1s, and 2s in one pass.
     *  Use three pointers: low, mid, high */
    static void threeWayPartition(int[] arr) {
        // TODO: Dutch National Flag algorithm
        // low=0, mid=0, high=arr.length-1
        // while mid <= high:
        //   if arr[mid]==0: swap arr[low] and arr[mid]; low++; mid++
        //   if arr[mid]==1: mid++
        //   if arr[mid]==2: swap arr[mid] and arr[high]; high--
    }

    /** TODO Exercise 3: Implement Quick Sort with random pivot */
    static void quickSort(int[] arr, int low, int high) {
        // TODO: same as quick sort but randomize pivot before partitioning
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++)
            if (arr[j] < pivot) { i++; int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
        int t = arr[i+1]; arr[i+1] = arr[high]; arr[high] = t;
        return i + 1;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
