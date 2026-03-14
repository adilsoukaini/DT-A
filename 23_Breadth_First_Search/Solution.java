import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Breadth First Search    ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      BREADTH FIRST SEARCH (BFS)      ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Map<Integer, List<Integer>> g = buildGraph(7, new int[][]{{0,1},{0,2},{1,3},{1,4},{2,5},{2,6}});

        System.out.println("-- BFS traversal --");
        System.out.print("BFS from 0: "); bfs(g, 0); System.out.println();

        System.out.println("\n-- BFS level by level --");
        bfsLevels(g, 0);

        System.out.println("\n-- Shortest path (BFS guarantees shortest) --");
        System.out.println("Shortest path 0->6: " + shortestPath(g, 0, 6));
        System.out.println("Shortest path 3->5: " + shortestPath(g, 3, 5));

        System.out.println("\n-- Distance from source --");
        Map<Integer, Integer> dist = bfsDistances(g, 0);
        for (int node : new int[]{0,1,2,3,4,5,6})
            System.out.println("  dist(0, " + node + ") = " + dist.get(node));
    }

    static void bfs(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(start); visited.add(start);
        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");
            for (int n : g.get(node)) if (visited.add(n)) q.offer(n);
        }
    }

    static void bfsLevels(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(start); visited.add(start);
        int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            System.out.print("Level " + level + ": ");
            for (int i = 0; i < size; i++) {
                int node = q.poll();
                System.out.print(node + " ");
                for (int n : g.get(node)) if (visited.add(n)) q.offer(n);
            }
            System.out.println();
            level++;
        }
    }

    static List<Integer> shortestPath(Map<Integer, List<Integer>> g, int start, int end) {
        Map<Integer, Integer> parent = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(start); visited.add(start); parent.put(start, -1);
        while (!q.isEmpty()) {
            int node = q.poll();
            if (node == end) {
                List<Integer> path = new ArrayList<>();
                for (int at = end; at != -1; at = parent.get(at)) path.add(0, at);
                return path;
            }
            for (int n : g.get(node)) if (visited.add(n)) { parent.put(n, node); q.offer(n); }
        }
        return null;
    }

    static Map<Integer, Integer> bfsDistances(Map<Integer, List<Integer>> g, int start) {
        Map<Integer, Integer> dist = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(start); dist.put(start, 0);
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int n : g.get(node)) {
                if (!dist.containsKey(n)) { dist.put(n, dist.get(node) + 1); q.offer(n); }
            }
        }
        return dist;
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
