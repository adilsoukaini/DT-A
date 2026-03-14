import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: DFS           ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        Map<Integer, List<Integer>> g = buildGraph(6, new int[][]{{0,1},{0,2},{1,3},{1,4},{2,5}});
        System.out.println("Reachable from 0: " + countReachable(g, 0));
        System.out.println("Path 0->5: " + hasPath(g, 0, 5));
        Map<Integer, List<Integer>> cyclic = buildGraph(3, new int[][]{{0,1},{1,2},{2,0}});
        System.out.println("Cycle in triangle: " + hasCycle(cyclic, 3));
        System.out.println("Cycle in tree: " + hasCycle(g, 6));
    }

    static int countReachable(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        dfs(g, start, visited);
        return visited.size();
    }
    static void dfs(Map<Integer, List<Integer>> g, int node, Set<Integer> visited) {
        visited.add(node);
        for (int n : g.get(node)) if (!visited.contains(n)) dfs(g, n, visited);
    }

    static boolean hasPath(Map<Integer, List<Integer>> g, int start, int end) {
        Set<Integer> visited = new HashSet<>();
        return dfsPath(g, start, end, visited);
    }
    static boolean dfsPath(Map<Integer, List<Integer>> g, int node, int end, Set<Integer> visited) {
        if (node == end) return true;
        visited.add(node);
        for (int n : g.get(node)) if (!visited.contains(n) && dfsPath(g, n, end, visited)) return true;
        return false;
    }

    static boolean hasCycle(Map<Integer, List<Integer>> g, int n) {
        Set<Integer> visited = new HashSet<>();
        for (int node : g.keySet())
            if (!visited.contains(node) && dfsHasCycle(g, node, -1, visited)) return true;
        return false;
    }
    static boolean dfsHasCycle(Map<Integer, List<Integer>> g, int node, int parent, Set<Integer> visited) {
        visited.add(node);
        for (int n : g.get(node)) {
            if (!visited.contains(n)) {
                if (dfsHasCycle(g, n, node, visited)) return true;
            } else if (n != parent) {
                return true; // visited neighbor that isn't our parent = cycle!
            }
        }
        return false;
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
