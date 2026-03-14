import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Breadth First Search   ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== BFS Exercises ===\n");

        Map<Integer, List<Integer>> g = buildGraph(6, new int[][]{{0,1},{0,2},{1,3},{1,4},{2,5}});

        System.out.println("Exercise 1: BFS shortest distance from 0 to each node");
        Map<Integer, Integer> dist = bfsDistances(g, 0);
        for (int i = 0; i < 6; i++) System.out.println("  dist(0," + i + ")=" + dist.get(i));
        System.out.println();

        System.out.println("Exercise 2: Level order traversal");
        bfsLevels(g, 0);
        System.out.println();

        System.out.println("Exercise 3: BFS implementation from scratch");
        System.out.print("BFS from 0: ");
        bfs(g, 0);
        System.out.println();
    }

    /** TODO: Return a map of distances from start to every reachable node */
    static Map<Integer, Integer> bfsDistances(Map<Integer, List<Integer>> g, int start) {
        // TODO: standard BFS, but track distance[node] = distance[parent] + 1
        return new HashMap<>();
    }

    /** TODO: Print nodes level by level */
    static void bfsLevels(Map<Integer, List<Integer>> g, int start) {
        // TODO: BFS, but process all nodes at current depth before moving to next
        // Track queue size at start of each level to know when level ends
    }

    /** TODO: Standard BFS traversal, print each visited node */
    static void bfs(Map<Integer, List<Integer>> g, int start) {
        // TODO: queue-based BFS with visited set
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
