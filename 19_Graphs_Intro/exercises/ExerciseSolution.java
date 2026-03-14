import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Graphs Intro    ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        Map<Integer, List<Integer>> g = buildGraph(5, new int[][]{{0,1},{0,2},{1,3},{2,3},{3,4}});
        System.out.println("Vertices: " + countVertices(g));
        System.out.println("Edges: " + countEdges(g));
        for (int i = 0; i < 5; i++) System.out.println("Degree of " + i + ": " + degree(g, i));
        System.out.println("Connected: " + isConnected(g, 5));
    }

    static int countVertices(Map<Integer, List<Integer>> g) { return g.size(); }

    static int countEdges(Map<Integer, List<Integer>> g) {
        int total = 0;
        for (List<Integer> neighbors : g.values()) total += neighbors.size();
        return total / 2; // each undirected edge counted twice
    }

    static int degree(Map<Integer, List<Integer>> g, int v) {
        return g.getOrDefault(v, new ArrayList<>()).size();
    }

    static boolean isConnected(Map<Integer, List<Integer>> g, int n) {
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited.add(node)) {
                for (int neighbor : g.get(node)) {
                    if (!visited.contains(neighbor)) stack.push(neighbor);
                }
            }
        }
        return visited.size() == n;
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
