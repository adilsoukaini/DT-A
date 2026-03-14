import java.util.ArrayList;
import java.util.LinkedList;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: LinkedList vs ArrayList ║
 * ║   Full comparison + benchmarks      ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    LINKEDLIST vs ARRAYLIST           ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int N = 50_000;

        // === PART 1: Insert at Front ===
        System.out.println("-- Test: Insert " + N + " elements at FRONT --");

        ArrayList<Integer> al = new ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < N; i++) al.add(0, i);
        long alTime = System.nanoTime() - start;

        LinkedList<Integer> ll = new LinkedList<>();
        start = System.nanoTime();
        for (int i = 0; i < N; i++) ll.addFirst(i);
        long llTime = System.nanoTime() - start;

        System.out.printf("  ArrayList  (O(n) each): %,d ms%n", alTime / 1_000_000);
        System.out.printf("  LinkedList (O(1) each): %,d ms%n", llTime / 1_000_000);
        System.out.println("  LinkedList wins for front insertion!");

        // === PART 2: Random Access ===
        System.out.println("\n-- Test: Random access " + N + " times --");

        ArrayList<Integer> al2 = new ArrayList<>();
        for (int i = 0; i < N; i++) al2.add(i);
        LinkedList<Integer> ll2 = new LinkedList<>();
        for (int i = 0; i < N; i++) ll2.add(i);

        int checksum = 0;
        start = System.nanoTime();
        for (int i = 0; i < N; i++) checksum += al2.get(i % N);
        alTime = System.nanoTime() - start;

        checksum = 0;
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) checksum += ll2.get(i % N); // only 1000, LL is very slow here
        llTime = System.nanoTime() - start;

        System.out.printf("  ArrayList  (O(1) each, %,d ops): %,d ms%n", N, alTime / 1_000_000);
        System.out.printf("  LinkedList (O(n) each, 1,000 ops): %,d ms%n", llTime / 1_000_000);
        System.out.println("  ArrayList wins for random access!");

        // === PART 3: Summary ===
        System.out.println("\n-- Summary --");
        System.out.println("  Operation           | ArrayList | LinkedList");
        System.out.println("  --------------------|-----------|----------");
        System.out.println("  get(i)              | O(1)      | O(n)");
        System.out.println("  add to end          | O(1)*     | O(1)");
        System.out.println("  add to front        | O(n)      | O(1)");
        System.out.println("  add to middle       | O(n)      | O(n)");
        System.out.println("  remove from front   | O(n)      | O(1)");
        System.out.println("  Memory              | compact   | extra per node");
        System.out.println("\n  * amortized O(1) for ArrayList append");
    }
}
