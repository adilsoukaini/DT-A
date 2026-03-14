import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Queues        ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Queue Exercise Solutions ===\n");

        System.out.println("Exercise 1: Hot Potato");
        System.out.println("Winner: " + hotPotato(new String[]{"Alice","Bob","Charlie","Diana","Eve"}, 4));
        System.out.println();

        System.out.println("Exercise 2: Binary Numbers 1 to 10");
        generateBinary(10);
        System.out.println();

        System.out.println("Exercise 3: Reverse a Queue");
        Queue<Integer> q = new LinkedList<>();
        q.offer(1); q.offer(2); q.offer(3); q.offer(4); q.offer(5);
        System.out.println("Before: " + q);
        reverseQueue(q);
        System.out.println("After:  " + q);
    }

    // Hot Potato: players pass in a circle; count off 'count' times to eliminate
    static String hotPotato(String[] players, int count) {
        Queue<String> queue = new LinkedList<>();
        for (String p : players) queue.offer(p);

        while (queue.size() > 1) {
            // Pass the potato 'count' times: move front to back (count-1) times
            for (int i = 0; i < count - 1; i++) {
                queue.offer(queue.poll()); // move front person to back
            }
            // The person at the front now is eliminated
            String eliminated = queue.poll();
            System.out.println("  Eliminated: " + eliminated);
        }
        return queue.poll(); // last person standing
    }

    // Generate binary using a queue: BFS-style expansion
    // "1" -> print, enqueue "10", "11"
    // "10" -> print, enqueue "100", "101"
    // etc.
    static void generateBinary(int n) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("1");
        for (int i = 0; i < n; i++) {
            String current = queue.poll();
            System.out.println("  " + current);
            queue.offer(current + "0");
            queue.offer(current + "1");
        }
    }

    // Reverse a queue by routing through a stack
    // Stack naturally reverses order due to LIFO
    static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();
        // Drain queue into stack
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }
        // Drain stack back into queue (now reversed)
        while (!stack.isEmpty()) {
            queue.offer(stack.pop());
        }
    }
}
