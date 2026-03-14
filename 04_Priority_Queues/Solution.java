import java.util.Collections;
import java.util.PriorityQueue;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Priority Queues         ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    // Task with priority level (lower number = higher priority)
    static class Task implements Comparable<Task> {
        String name;
        int priority; // 1 = highest, 5 = lowest
        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
        @Override
        public int compareTo(Task other) {
            return this.priority - other.priority; // min-heap by priority number
        }
        @Override
        public String toString() {
            return "[P" + priority + "] " + name;
        }
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       PRIORITY QUEUE                 ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // === PART 1: Min Heap (default) ===
        System.out.println("-- PART 1: Min Heap (smallest = first out) --\n");
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();
        for (int v : new int[]{5, 1, 4, 2, 3}) minPQ.offer(v);
        System.out.print("Added {5,1,4,2,3}. Poll order: ");
        while (!minPQ.isEmpty()) System.out.print(minPQ.poll() + " ");
        System.out.println("(always ascending)");

        // === PART 2: Max Heap ===
        System.out.println("\n-- PART 2: Max Heap (largest = first out) --\n");
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        for (int v : new int[]{5, 1, 4, 2, 3}) maxPQ.offer(v);
        System.out.print("Added {5,1,4,2,3}. Poll order: ");
        while (!maxPQ.isEmpty()) System.out.print(maxPQ.poll() + " ");
        System.out.println("(always descending)");

        // === PART 3: Task Scheduler ===
        System.out.println("\n-- PART 3: Task Scheduler --\n");
        PriorityQueue<Task> taskQueue = new PriorityQueue<>();
        taskQueue.offer(new Task("Write report", 3));
        taskQueue.offer(new Task("Fix critical bug", 1));
        taskQueue.offer(new Task("Reply to emails", 4));
        taskQueue.offer(new Task("Deploy hotfix", 2));
        taskQueue.offer(new Task("Update docs", 5));

        System.out.println("Processing tasks by priority:");
        while (!taskQueue.isEmpty()) {
            System.out.println("  Executing: " + taskQueue.poll());
        }

        // === PART 4: Find K Largest Elements ===
        System.out.println("\n-- PART 4: Find K Largest (using min-heap of size k) --\n");
        int[] data = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
        int k = 3;
        int[] kLargest = findKLargest(data, k);
        System.out.print("Array: {3,1,4,1,5,9,2,6,5,3,5}  K=3  Largest " + k + ": ");
        for (int v : kLargest) System.out.print(v + " ");
        System.out.println();
    }

    // Trick: maintain a min-heap of size k.
    // If current element > min in heap, replace it.
    // At the end, heap contains the k largest.
    static int[] findKLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : arr) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll(); // remove smallest
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) result[i] = minHeap.poll();
        return result;
    }
}
