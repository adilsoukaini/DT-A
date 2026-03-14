import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Adjacency List  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        Map<Integer, List<Integer>> g = buildGraph(5, new int[][]{{0,1},{0,2},{1,3},{2,3},{3,4}});
        System.out.println("Max degree vertex: " + maxDegreeVertex(g));
        removeEdge(g, 1, 3);
        System.out.println("After removing 1-3, node 1 -> " + g.get(1));
        Map<Integer, List<Integer>> g2 = buildGraphFromEdges(4, new int[][]{{0,1},{1,2},{2,3},{3,0}});
        for (int i = 0; i < 4; i++) System.out.println(i + " -> " + g2.get(i));
    }

    static int maxDegreeVertex(Map<Integer, List<Integer>> g) {
        int maxVertex = -1, maxDeg = -1;
        for (var entry : g.entrySet()) {
            if (entry.getValue().size() > maxDeg) {
                maxDeg = entry.getValue().size();
                maxVertex = entry.getKey();
            }
        }
        return maxVertex;
    }

    static void removeEdge(Map<Integer, List<Integer>> g, int u, int v) {
        g.get(u).remove(Integer.valueOf(v));
        g.get(v).remove(Integer.valueOf(u));
    }

    static Map<Integer, List<Integer>> buildGraphFromEdges(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
