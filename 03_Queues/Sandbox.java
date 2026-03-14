import java.util.LinkedList;
import java.util.Queue;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Queues                   ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A Queue is FIFO - First In, First Out
 * Like a line at a store: first person in line = first served.
 */
public class Sandbox {

    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        System.out.println("=== Queue Sandbox ===\n");

        // Pre-loaded demo
        queue.offer("Alice");
        queue.offer("Bob");
        queue.offer("Charlie");

        System.out.println("Queue: " + queue);
        System.out.println("Front of queue (peek): " + queue.peek());

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Add a new person to the queue
        // queue.offer("YourName");

        // TODO 2: Remove the person at the front (they're being served)
        // String served = queue.poll();
        // System.out.println("Now serving: " + served);

        // TODO 3: How many people are in line?
        // System.out.println("People in line: " + queue.size());

        // TODO 4: Simulate serving everyone
        // while(!queue.isEmpty()) {
        //     System.out.println("Serving: " + queue.poll());
        // }

        System.out.println("\nCurrent queue: " + queue);
    }
}
