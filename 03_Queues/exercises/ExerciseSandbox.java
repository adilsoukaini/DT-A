import java.util.LinkedList;
import java.util.Queue;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Queues                 ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Queue Exercises ===\n");

        // Exercise 1: Hot Potato simulation
        System.out.println("Exercise 1: Hot Potato");
        System.out.println("Players: Alice, Bob, Charlie, Diana, Eve");
        System.out.println("Pass count: 4");
        System.out.println("Eliminated: " + hotPotato(new String[]{"Alice","Bob","Charlie","Diana","Eve"}, 4));
        System.out.println("Expected: Diana\n");

        // Exercise 2: Generate Binary Numbers
        System.out.println("Exercise 2: Binary Numbers 1 to 10");
        generateBinary(10);
        System.out.println();

        // Exercise 3: Reverse a Queue
        System.out.println("Exercise 3: Reverse a Queue");
        Queue<Integer> q = new LinkedList<>();
        q.offer(1); q.offer(2); q.offer(3); q.offer(4); q.offer(5);
        System.out.println("Original: " + q);
        reverseQueue(q);
        System.out.println("Reversed: " + q);
        System.out.println("Expected: [5, 4, 3, 2, 1]");
    }

    /**
     * TODO Exercise 1: Hot Potato simulation.
     * Players sit in a circle (use a Queue).
     * Pass the potato 'count' times (move front to back 'count' times).
     * The player at the front after 'count' passes is eliminated.
     * Repeat until one player remains. Return that player's name.
     */
    static String hotPotato(String[] players, int count) {
        Queue<String> queue = new LinkedList<>();
        for (String p : players) queue.offer(p);

        // TODO: simulate the game
        // While more than 1 player remains:
        //   Pass the potato 'count' times (move front to back count-1 times)
        //   The player at front after that gets eliminated (poll them)
        // Return the last remaining player

        return ""; // replace this
    }

    /**
     * TODO Exercise 2: Generate binary representations of numbers 1..n using a Queue.
     * Start: enqueue "1"
     * Each step: dequeue front, print it, enqueue front+"0" and front+"1"
     * This generates binary numbers in order!
     */
    static void generateBinary(int n) {
        Queue<String> queue = new LinkedList<>();
        // TODO: implement this
        // 1. queue.offer("1")
        // 2. Loop n times:
        //    a. String current = queue.poll()
        //    b. Print current
        //    c. queue.offer(current + "0")
        //    d. queue.offer(current + "1")
    }

    /**
     * TODO Exercise 3: Reverse a Queue using a Stack (or recursion).
     * After this method, the queue should have all elements in reverse order.
     * Hint: A stack reverses order naturally!
     */
    static void reverseQueue(Queue<Integer> queue) {
        // TODO: implement this
        // 1. Create a java.util.Stack<Integer>
        // 2. Drain the queue into the stack (poll all, push all)
        // 3. Drain the stack back into the queue (pop all, offer all)
    }
}
