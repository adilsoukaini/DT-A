import java.util.ArrayList;
import java.util.LinkedList;

/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISE SOLUTIONS: LL vs AL       ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== LL vs AL Exercise Solutions ===\n");

        System.out.println("Exercise 1:");
        System.out.println("  frequent_middle_insert -> " + chooseBestStructure("frequent_middle_insert"));
        System.out.println("  frequent_random_access -> " + chooseBestStructure("frequent_random_access"));

        System.out.println("\nExercise 2: Text Buffer");
        LinkedList<Character> buffer = new LinkedList<>();
        typeText(buffer, "Hello");
        System.out.println("Typed 'Hello': " + bufferToString(buffer));
        backspace(buffer, 2);
        System.out.println("Backspace x2:  " + bufferToString(buffer));
        typeText(buffer, "p!");
        System.out.println("Typed 'p!':    " + bufferToString(buffer));

        System.out.println("\nExercise 3: Benchmark");
        runBenchmark(30_000);
    }

    static String chooseBestStructure(String scenario) {
        if (scenario.contains("middle_insert") || scenario.contains("front")) {
            return "LinkedList (O(1) insert/delete once position is known)";
        } else {
            return "ArrayList (O(1) random access by index)";
        }
    }

    static void typeText(LinkedList<Character> buffer, String text) {
        for (char c : text.toCharArray()) {
            buffer.addLast(c); // O(1) - add to end
        }
    }

    static void backspace(LinkedList<Character> buffer, int count) {
        for (int i = 0; i < count; i++) {
            if (!buffer.isEmpty()) buffer.removeLast(); // O(1) - remove from end
        }
    }

    static String bufferToString(LinkedList<Character> buffer) {
        StringBuilder sb = new StringBuilder();
        for (char c : buffer) sb.append(c);
        return sb.toString();
    }

    static void runBenchmark(int n) {
        ArrayList<Integer> al = new ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) al.add(0, i); // insert at front -> O(n) each time!
        long alMs = (System.nanoTime() - start) / 1_000_000;

        LinkedList<Integer> ll = new LinkedList<>();
        start = System.nanoTime();
        for (int i = 0; i < n; i++) ll.addFirst(i); // O(1) each time
        long llMs = (System.nanoTime() - start) / 1_000_000;

        System.out.println("  ArrayList  (" + n + " front insertions): " + alMs + " ms  -- O(n^2) total");
        System.out.println("  LinkedList (" + n + " front insertions): " + llMs + " ms  -- O(n) total");
        System.out.println("  LinkedList is faster because addFirst() is O(1), not O(n)");
    }
}
