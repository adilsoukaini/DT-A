import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Adjacency List          ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         ADJACENCY LIST               ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // Build graph
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < 5; i++) g.put(i, new ArrayList<>());
        int[][] edges = {{0,1},{0,4},{1,2},{1,3},{1,4},{2,3},{3,4}};
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }

        System.out.println("-- Adjacency List --");
        for (int i = 0; i < 5; i++) System.out.println("  " + i + " -> " + g.get(i));

        System.out.println("\n-- Space comparison (5 nodes, 7 edges) --");
        System.out.println("  Adjacency Matrix: 5x5 = 25 cells");
        System.out.println("  Adjacency List:   5 + 7*2 = 19 entries (V + 2E)");
        System.out.println("  For sparse graphs, list wins dramatically!");

        System.out.println("\n-- Weighted adjacency list --");
        Map<Integer, List<int[]>> weighted = new HashMap<>();
        for (int i = 0; i < 4; i++) weighted.put(i, new ArrayList<>());
        weighted.get(0).add(new int[]{1, 5}); weighted.get(1).add(new int[]{0, 5});
        weighted.get(0).add(new int[]{2, 3}); weighted.get(2).add(new int[]{0, 3});
        weighted.get(1).add(new int[]{3, 2}); weighted.get(3).add(new int[]{1, 2});
        System.out.println("Weighted (neighbor, weight):");
        for (int i = 0; i < 4; i++) {
            System.out.print("  " + i + " -> ");
            for (int[] nw : weighted.get(i)) System.out.print("(" + nw[0] + ",w=" + nw[1] + ") ");
            System.out.println();
        }
    }
}
