import java.util.PriorityQueue;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Priority Queues          ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A Priority Queue always serves the HIGHEST PRIORITY element first.
 * In Java's default PriorityQueue, the SMALLEST value = highest priority.
 *
 * Like a hospital emergency room: a patient with a heart attack
 * gets seen before someone with a sprained ankle, regardless of
 * who arrived first.
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Priority Queue Sandbox ===\n");

        // Default: Min-heap (smallest = highest priority)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(30);
        pq.offer(10);
        pq.offer(50);
        pq.offer(20);
        pq.offer(40);

        System.out.println("Added: 30, 10, 50, 20, 40");
        System.out.println("Peek (highest priority = min): " + pq.peek());

        System.out.println("\nPolling in priority order:");
        while (!pq.isEmpty()) {
            System.out.println("  Served: " + pq.poll());
        }

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Create a MAX heap (largest = highest priority)
        // PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        // maxPQ.offer(30); maxPQ.offer(10); maxPQ.offer(50);
        // System.out.println("Max peek: " + maxPQ.peek()); // should be 50

        // TODO 2: Add tasks with priorities (use a custom object or strings)
        // PriorityQueue<String> tasks = new PriorityQueue<>();
        // tasks.offer("LOW - clean desk");
        // tasks.offer("HIGH - fix crash");
        // tasks.offer("MED - write tests");
        // System.out.println("Next task: " + tasks.peek()); // alphabetical order

        System.out.println("Current pq: " + pq);
    }
}
