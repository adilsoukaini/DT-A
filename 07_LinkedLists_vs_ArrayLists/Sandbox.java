import java.util.ArrayList;
import java.util.LinkedList;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: LinkedLists vs ArrayLists║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Both store lists of items, but they differ in HOW they store them.
 * ArrayList  = backed by an array (good for random access)
 * LinkedList = backed by nodes    (good for frequent insert/delete at front)
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== LinkedList vs ArrayList Sandbox ===\n");

        ArrayList<String>  arrayList  = new ArrayList<>();
        LinkedList<String> linkedList = new LinkedList<>();

        // Both support the same List interface!
        String[] names = {"Alice", "Bob", "Charlie", "Diana"};
        for (String name : names) {
            arrayList.add(name);
            linkedList.add(name);
        }

        System.out.println("ArrayList:  " + arrayList);
        System.out.println("LinkedList: " + linkedList);

        // Random access
        System.out.println("\nGet index 2:");
        System.out.println("  ArrayList  (O(1)): " + arrayList.get(2));
        System.out.println("  LinkedList (O(n)): " + linkedList.get(2));

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Add to front - notice both support it
        // arrayList.add(0, "Zara");   // O(n) - must shift!
        // linkedList.addFirst("Zara"); // O(1) - just update pointer
        // System.out.println("After adding to front:");
        // System.out.println("  ArrayList:  " + arrayList);
        // System.out.println("  LinkedList: " + linkedList);

        // TODO 2: Time how fast each is at inserting 10,000 elements at index 0
        // long start = System.nanoTime();
        // for(int i=0;i<10000;i++) arrayList.add(0, "x");
        // System.out.println("ArrayList insert-at-front 10k: " + (System.nanoTime()-start) + "ns");

        System.out.println("Both look the same from the outside!");
        System.out.println("The difference is internal structure and performance.");
    }
}
