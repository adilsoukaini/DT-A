import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Adjacency List           ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * An Adjacency List stores for each vertex, the LIST of its neighbors.
 * More space-efficient than adjacency matrix for sparse graphs.
 *
 * Space: O(V + E) -- only stores actual edges, not all possible edges.
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Adjacency List Sandbox ===\n");

        // Using HashMap<Integer, List<Integer>>
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int n = 5;
        for (int i = 0; i < n; i++) graph.put(i, new ArrayList<>());

        addEdge(graph, 0, 1);
        addEdge(graph, 0, 4);
        addEdge(graph, 1, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 3, 4);

        System.out.println("Adjacency List:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + i + " -> " + graph.get(i));
        }

        System.out.println("\nNeighbors of node 1: " + graph.get(1));
        System.out.println("Degree of node 1: " + graph.get(1).size());

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Add a new node 5 connected to 0 and 3
        // TODO 2: Check if nodes 2 and 4 are connected
        // TODO 3: Remove node 3 from node 1's neighbor list
    }

    static void addEdge(Map<Integer, List<Integer>> g, int u, int v) {
        g.get(u).add(v);
        g.get(v).add(u);
    }
}
