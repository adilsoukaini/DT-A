import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Graphs Introduction    ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Graph Intro Exercises ===\n");

        // Build graph: 0-1, 0-2, 1-3, 2-3, 3-4
        Map<Integer, List<Integer>> g = buildGraph(5, new int[][]{{0,1},{0,2},{1,3},{2,3},{3,4}});

        System.out.println("Exercise 1: Count vertices and edges");
        System.out.println("Vertices: " + countVertices(g) + " (expected: 5)");
        System.out.println("Edges: " + countEdges(g) + " (expected: 5)\n");

        System.out.println("Exercise 2: Find degree of each vertex");
        for (int i = 0; i < 5; i++)
            System.out.println("  Degree of " + i + ": " + degree(g, i));
        System.out.println();

        System.out.println("Exercise 3: Check if graph is connected");
        System.out.println("Connected? " + isConnected(g, 5) + " (expected: true)");
    }

    /** TODO: Return number of vertices */
    static int countVertices(Map<Integer, List<Integer>> g) { return 0; }

    /** TODO: Return number of edges (each undirected edge is counted once) */
    static int countEdges(Map<Integer, List<Integer>> g) {
        // sum all adjacency list sizes / 2
        return 0;
    }

    /** TODO: Return the degree (number of edges) of vertex v */
    static int degree(Map<Integer, List<Integer>> g, int v) { return 0; }

    /** TODO: Return true if all vertices are reachable from vertex 0.
     *  Use DFS or BFS from vertex 0, count visited. If visited count == n, connected. */
    static boolean isConnected(Map<Integer, List<Integer>> g, int n) {
        return false;
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
