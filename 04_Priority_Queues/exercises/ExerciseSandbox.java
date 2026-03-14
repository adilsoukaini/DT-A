import java.util.PriorityQueue;
import java.util.Collections;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Priority Queues        ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Priority Queue Exercises ===\n");

        System.out.println("Exercise 1: Find K Smallest Elements");
        int[] arr = {7, 10, 4, 3, 20, 15};
        int[] result = kSmallest(arr, 3);
        System.out.print("K=3 smallest of {7,10,4,3,20,15}: ");
        for (int v : result) System.out.print(v + " ");
        System.out.println("(expected: 3 4 7)\n");

        System.out.println("Exercise 2: Merge K Sorted Arrays");
        int[][] arrays = {{1,4,7},{2,5,8},{3,6,9}};
        int[] merged = mergeKSorted(arrays);
        System.out.print("Merged: ");
        for (int v : merged) System.out.print(v + " ");
        System.out.println("\nExpected: 1 2 3 4 5 6 7 8 9\n");

        System.out.println("Exercise 3: Sort a nearly-sorted array");
        int[] nearly = {6, 5, 3, 2, 8, 10, 9};
        nearlySortedSort(nearly, 3);
        System.out.print("Sorted: ");
        for (int v : nearly) System.out.print(v + " ");
        System.out.println("\nExpected: 2 3 5 6 8 9 10");
    }

    /**
     * TODO Exercise 1: Find K smallest elements using a max-heap of size k.
     * Keep only k elements in the max-heap.
     * If a new element is smaller than the max, replace it.
     */
    static int[] kSmallest(int[] arr, int k) {
        // TODO: use a max-heap of size k
        // For each element: if heap.size() < k, add it
        //                   else if element < heap.peek(), poll then offer
        // Return heap elements as sorted array
        return new int[k]; // replace
    }

    /**
     * TODO Exercise 2: Merge k sorted arrays using a min-heap.
     * Add first element of each array to heap.
     * Poll min, add to result, then add that element's "next" to heap.
     */
    static int[] mergeKSorted(int[][] arrays) {
        // TODO: use a min-heap of int[]s: [value, arrayIndex, elementIndex]
        // Poll smallest, record it, enqueue next element from same array
        int totalSize = 0;
        for (int[] a : arrays) totalSize += a.length;
        return new int[totalSize]; // replace
    }

    /**
     * TODO Exercise 3: Sort a nearly-sorted array where each element
     * is at most k positions away from its sorted position.
     * Use a min-heap of size k+1 as a sliding window.
     */
    static void nearlySortedSort(int[] arr, int k) {
        // TODO: add first k+1 elements to min-heap
        // Then slide: poll min (put in arr), offer next element
        // Finally drain the heap
    }
}
