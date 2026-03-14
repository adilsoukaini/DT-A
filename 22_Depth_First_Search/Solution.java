import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Depth First Search      ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       DEPTH FIRST SEARCH (DFS)       ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < 7; i++) g.put(i, new ArrayList<>());
        int[][] edges = {{0,1},{0,2},{1,3},{1,4},{2,5},{2,6}};
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }

        System.out.println("Graph:");
        System.out.println("       0");
        System.out.println("      / \\");
        System.out.println("     1   2");
        System.out.println("    / \\ / \\");
        System.out.println("   3  4 5  6\n");

        System.out.print("DFS (recursive) from 0: ");
        dfsRecursive(g, 0);
        System.out.println();

        System.out.print("DFS (iterative) from 0: ");
        dfsIterative(g, 0);
        System.out.println();

        System.out.println("\n-- Path finding --");
        System.out.println("Path from 0 to 5: " + findPath(g, 0, 5));
        System.out.println("Path from 0 to 9: " + findPath(g, 0, 9));

        System.out.println("\n-- Connected components --");
        // Add isolated nodes 10, 11
        g.put(10, new ArrayList<>()); g.put(11, new ArrayList<>());
        g.get(10).add(11); g.get(11).add(10);
        System.out.println("Components: " + connectedComponents(g));
    }

    static void dfsRecursive(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        dfsRec(g, start, visited);
    }
    static void dfsRec(Map<Integer, List<Integer>> g, int node, Set<Integer> visited) {
        visited.add(node);
        System.out.print(node + " ");
        for (int n : g.get(node)) if (!visited.contains(n)) dfsRec(g, n, visited);
    }

    static void dfsIterative(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited.add(node)) {
                System.out.print(node + " ");
                for (int n : g.get(node)) if (!visited.contains(n)) stack.push(n);
            }
        }
    }

    static List<Integer> findPath(Map<Integer, List<Integer>> g, int start, int end) {
        Map<Integer, Integer> parent = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        dfsPath(g, start, end, visited, parent);
        if (!parent.containsKey(end) && start != end) return null;
        List<Integer> path = new ArrayList<>();
        for (int at = end; at != start; at = parent.get(at)) path.add(0, at);
        path.add(0, start);
        return path;
    }
    static boolean dfsPath(Map<Integer, List<Integer>> g, int node, int end, Set<Integer> visited, Map<Integer, Integer> parent) {
        visited.add(node);
        if (node == end) return true;
        for (int n : g.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(n)) {
                parent.put(n, node);
                if (dfsPath(g, n, end, visited, parent)) return true;
            }
        }
        return false;
    }

    static int connectedComponents(Map<Integer, List<Integer>> g) {
        Set<Integer> visited = new HashSet<>();
        int count = 0;
        for (int node : g.keySet()) {
            if (!visited.contains(node)) { dfsRec(g, node, visited); count++; System.out.println(); }
        }
        return count;
    }
}
