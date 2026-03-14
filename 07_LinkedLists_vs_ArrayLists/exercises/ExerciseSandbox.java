import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISES: LinkedList vs ArrayList ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== LinkedList vs ArrayList Exercises ===\n");

        // Exercise 1: Choose the right structure
        System.out.println("Exercise 1: Choose the right data structure");
        System.out.println("Scenario A - Text editor (lots of insert/delete at cursor):");
        System.out.println("  Best choice: " + chooseBestStructure("frequent_middle_insert"));
        System.out.println("Scenario B - Student grade lookup by ID:");
        System.out.println("  Best choice: " + chooseBestStructure("frequent_random_access"));
        System.out.println();

        // Exercise 2: Implement a simple text buffer using LinkedList
        System.out.println("Exercise 2: Text Buffer");
        LinkedList<Character> buffer = new LinkedList<>();
        typeText(buffer, "Hello");
        System.out.println("Typed 'Hello': " + bufferToString(buffer));
        backspace(buffer, 2);
        System.out.println("Backspace x2:  " + bufferToString(buffer));
        typeText(buffer, "p!");
        System.out.println("Typed 'p!':    " + bufferToString(buffer));
        System.out.println("Expected: Hel -> Hel + p! -> Help!\n");

        // Exercise 3: Benchmark comparison
        System.out.println("Exercise 3: Run the benchmark");
        runBenchmark(10_000);
    }

    /** TODO: Return "ArrayList" or "LinkedList" based on scenario */
    static String chooseBestStructure(String scenario) {
        // TODO: return the better choice based on the scenario description
        return "?"; // replace
    }

    /** TODO: Append characters from text to the end of buffer */
    static void typeText(LinkedList<Character> buffer, String text) {
        // TODO: for each character in text, add to end of buffer
    }

    /** TODO: Remove last 'count' characters from buffer */
    static void backspace(LinkedList<Character> buffer, int count) {
        // TODO: remove last element from buffer, 'count' times
    }

    static String bufferToString(LinkedList<Character> buffer) {
        StringBuilder sb = new StringBuilder();
        for (char c : buffer) sb.append(c);
        return sb.toString();
    }

    /** TODO: Time ArrayList vs LinkedList for 'n' front insertions */
    static void runBenchmark(int n) {
        // TODO:
        // 1. Time n insertions at index 0 for ArrayList
        // 2. Time n addFirst() calls for LinkedList
        // 3. Print both times and explain why one is faster
        System.out.println("  (implement the benchmark here)");
    }
}
