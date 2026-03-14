import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: BFS           ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        Map<Integer, List<Integer>> g = buildGraph(6, new int[][]{{0,1},{0,2},{1,3},{1,4},{2,5}});
        Map<Integer, Integer> d = bfsDistances(g, 0);
        for (int i = 0; i < 6; i++) System.out.println("dist(0," + i + ")=" + d.get(i));
        System.out.println();
        bfsLevels(g, 0);
        System.out.print("\nBFS: "); bfs(g, 0); System.out.println();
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

    static void bfsLevels(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(start); visited.add(start); int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            System.out.print("Level " + level + ": ");
            for (int i = 0; i < size; i++) {
                int node = q.poll(); System.out.print(node + " ");
                for (int n : g.get(node)) if (visited.add(n)) q.offer(n);
            }
            System.out.println(); level++;
        }
    }

    static void bfs(Map<Integer, List<Integer>> g, int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.offer(start); visited.add(start);
        while (!q.isEmpty()) {
            int node = q.poll(); System.out.print(node + " ");
            for (int n : g.get(node)) if (visited.add(n)) q.offer(n);
        }
    }

    static Map<Integer, List<Integer>> buildGraph(int n, int[][] edges) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return g;
    }
}
