import java.util.HashMap;
import java.util.HashSet;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Hash Tables              ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Hash Tables (HashMap in Java) store KEY-VALUE pairs.
 * They use a HASH FUNCTION to map keys to indices,
 * enabling NEAR-CONSTANT TIME lookup, insert, and delete.
 *
 * Average: O(1) for get, put, remove
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Hash Table Sandbox ===\n");

        HashMap<String, Integer> scores = new HashMap<>();

        // PUT: add key-value pairs
        scores.put("Alice", 95);
        scores.put("Bob", 87);
        scores.put("Charlie", 92);
        scores.put("Diana", 78);

        System.out.println("Score map: " + scores);
        System.out.println("Alice's score: " + scores.get("Alice"));
        System.out.println("Contains Bob? " + scores.containsKey("Bob"));
        System.out.println("Contains Eve? " + scores.containsKey("Eve"));

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Add Eve's score
        // scores.put("Eve", 88);
        // System.out.println("After adding Eve: " + scores);

        // TODO 2: Update Bob's score
        // scores.put("Bob", 91); // put() on existing key updates it
        // System.out.println("Bob's new score: " + scores.get("Bob"));

        // TODO 3: Remove Diana
        // scores.remove("Diana");

        // TODO 4: Iterate over all entries
        // for (var entry : scores.entrySet()) {
        //     System.out.println(entry.getKey() + " -> " + entry.getValue());
        // }

        // TODO 5: Use HashSet (like HashMap but only keys, no values)
        // HashSet<String> visited = new HashSet<>();
        // visited.add("page1");
        // System.out.println("visited page1? " + visited.contains("page1"));

        System.out.println("\nFinal map: " + scores);
    }
}
