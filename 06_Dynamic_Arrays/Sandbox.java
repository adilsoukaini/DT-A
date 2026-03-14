import java.util.ArrayList;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Dynamic Arrays           ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A Dynamic Array automatically RESIZES when it gets full.
 * In Java this is ArrayList. Internally it's a regular array
 * that doubles in size when capacity is exceeded.
 *
 * Static array:  fixed size at creation, e.g. int[10]
 * Dynamic array: grows as needed, e.g. ArrayList<Integer>
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Dynamic Array Sandbox ===\n");

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Adding elements one by one:");
        for (int i = 1; i <= 5; i++) {
            list.add(i * 10);
            System.out.println("  Added " + (i*10) + " | size=" + list.size() + " | list=" + list);
        }

        System.out.println("\nAccess by index (O(1)):  list.get(2) = " + list.get(2));
        System.out.println("Size: " + list.size());

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Add an element at a specific index
        // list.add(2, 999);
        // System.out.println("After insert at index 2: " + list);

        // TODO 2: Remove an element by value
        // list.remove(Integer.valueOf(30));
        // System.out.println("After removing 30: " + list);

        // TODO 3: Check if list contains a value
        // System.out.println("Contains 40? " + list.contains(40));

        // TODO 4: Convert ArrayList back to a plain array
        // Integer[] arr = list.toArray(new Integer[0]);

        System.out.println("\nFinal list: " + list);
    }
}
