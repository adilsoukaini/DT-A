import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Depth First Search     ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== DFS Exercises ===\n");

        Map<Integer, List<Integer>> g = buildGraph(6, new int[][]{{0,1},{0,2},{1,3},{1,4},{2,5}});

        System.out.println("Exercise 1: Count reachable nodes from start");
        System.out.println("Reachable from 0: " + countReachable(g, 0) + " (expected: 6)");
        System.out.println("Reachable from 3: " + countReachable(g, 3) + " (expected: 6 since connected)\n");

        System.out.println("Exercise 2: Check if path exists");
        System.out.println("Path 0->5? " + hasPath(g, 0, 5) + " (expected: true)");
        System.out.println("Path 3->5? " + hasPath(g, 3, 5) + " (expected: true)\n");

        System.out.println("Exercise 3: Detect cycle");
        // Graph 0-1, 1-2, 2-0 (triangle = cycle)
        Map<Integer, List<Integer>> cyclic = buildGraph(3, new int[][]{{0,1},{1,2},{2,0}});
        System.out.println("Cycle in triangle? " + hasCycle(cyclic, 3) + " (expected: true)");
        System.out.println("Cycle in tree? " + hasCycle(g, 6) + " (expected: false)");
    }

    /** TODO: Count nodes reachable from start using DFS */
    static int countReachable(Map<Integer, List<Integer>> g, int start) {
        return 0;
    }

    /** TODO: Return true if there's any path from start to end */
    static boolean hasPath(Map<Integer, List<Integer>> g, int start, int end) {
        return false;
    }

    /** TODO: Detect if undirected graph has a cycle using DFS.
     *  A cycle exists if we reach an already-visited node that isn't our direct parent. */
    static boolean hasCycle(Map<Integer, List<Integer>> g, int n) {
        return false;
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
