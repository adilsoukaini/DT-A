import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISE SOLUTIONS: Priority Queue ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Priority Queue Exercise Solutions ===\n");

        int[] arr = {7, 10, 4, 3, 20, 15};
        System.out.print("Exercise 1 - K Smallest (k=3): ");
        for (int v : kSmallest(arr, 3)) System.out.print(v + " ");

        System.out.println("\n\nExercise 2 - Merge K Sorted:");
        int[][] arrays = {{1,4,7},{2,5,8},{3,6,9}};
        int[] merged = mergeKSorted(arrays);
        for (int v : merged) System.out.print(v + " ");

        System.out.println("\n\nExercise 3 - Nearly Sorted:");
        int[] nearly = {6, 5, 3, 2, 8, 10, 9};
        nearlySortedSort(nearly, 3);
        for (int v : nearly) System.out.print(v + " ");
        System.out.println();
    }

    // Max-heap of size k: keep only the k smallest seen so far
    static int[] kSmallest(int[] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) {
            maxHeap.offer(num);
            if (maxHeap.size() > k) maxHeap.poll(); // remove largest
        }
        int[] result = new int[k];
        for (int i = 0; i < k; i++) result[i] = maxHeap.poll();
        Arrays.sort(result);
        return result;
    }

    // Min-heap stores [value, arrayIndex, elementIndex]
    // Always know which array the element came from
    static int[] mergeKSorted(int[][] arrays) {
        int totalSize = 0;
        for (int[] a : arrays) totalSize += a.length;
        int[] result = new int[totalSize];
        int idx = 0;

        // heap element: [value, arrayRow, elementCol]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // Seed with first element of each array
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                minHeap.offer(new int[]{arrays[i][0], i, 0});
            }
        }

        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            result[idx++] = curr[0]; // record value
            int row = curr[1], col = curr[2];
            if (col + 1 < arrays[row].length) {
                minHeap.offer(new int[]{arrays[row][col + 1], row, col + 1});
            }
        }
        return result;
    }

    // Sliding window min-heap of size k+1
    static void nearlySortedSort(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            minHeap.offer(arr[i]);
            if (minHeap.size() > k) {
                arr[idx++] = minHeap.poll(); // safe to place this minimum
            }
        }
        while (!minHeap.isEmpty()) {
            arr[idx++] = minHeap.poll();
        }
    }
}
