import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Adjacency List         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Adjacency List Exercises ===\n");

        Map<Integer, List<Integer>> g = buildGraph(5, new int[][]{{0,1},{0,2},{1,3},{2,3},{3,4}});

        System.out.println("Exercise 1: Find vertex with highest degree");
        System.out.println("Highest degree vertex: " + maxDegreeVertex(g) + " (expected: 3)\n");

        System.out.println("Exercise 2: Remove edge and verify");
        System.out.println("Before: 1's neighbors = " + g.get(1));
        removeEdge(g, 1, 3);
        System.out.println("After removing 1-3: " + g.get(1) + " (3 should be gone)\n");

        System.out.println("Exercise 3: Build graph from edge list");
        int[][] edges = {{0,1},{1,2},{2,3},{3,0}};
        Map<Integer, List<Integer>> g2 = buildGraphFromEdges(4, edges);
        for (int i = 0; i < 4; i++) System.out.println("  " + i + " -> " + g2.get(i));
    }

    /** TODO: Return the vertex with the most neighbors */
    static int maxDegreeVertex(Map<Integer, List<Integer>> g) {
        return -1;
    }

    /** TODO: Remove the edge between u and v (from both directions) */
    static void removeEdge(Map<Integer, List<Integer>> g, int u, int v) {
        // TODO: g.get(u).remove(Integer.valueOf(v)); and vice versa
    }

    /** TODO: Build and return a graph from n vertices and an edge list */
    static Map<Integer, List<Integer>> buildGraphFromEdges(int n, int[][] edges) {
        return new HashMap<>();
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
