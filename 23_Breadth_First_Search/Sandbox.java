import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║  SANDBOX: Breadth First Search (BFS)║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * BFS explores the graph LEVEL by LEVEL.
 * First all neighbors of start, then neighbors of those, etc.
 * Uses a QUEUE (FIFO).
 *
 * BFS always finds the SHORTEST PATH (in unweighted graphs).
 */
public class Sandbox {

    static Map<Integer, List<Integer>> graph = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("=== Breadth First Search Sandbox ===\n");

        for (int i = 0; i < 6; i++) graph.put(i, new ArrayList<>());
        addEdge(0,1); addEdge(0,2); addEdge(1,3); addEdge(1,4); addEdge(2,5);

        System.out.println("Graph:");
        for (int i = 0; i < 6; i++) System.out.println("  " + i + " -> " + graph.get(i));

        System.out.println("\nBFS from 0: ");
        bfs(0);
        System.out.println();

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: What order does BFS visit nodes? Why is it different from DFS?
        // TODO 2: Find the shortest path from 0 to 5 (use BFS!)
        // TODO 3: What is the "level" of each node from node 0?
    }

    static void bfs(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");
            for (int neighbor : graph.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
    }

    static void addEdge(int u, int v) { graph.get(u).add(v); graph.get(v).add(u); }
}
