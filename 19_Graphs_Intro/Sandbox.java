import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Graphs Introduction      ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A Graph is a set of NODES (vertices) connected by EDGES.
 *
 * Types:
 *   Undirected: edges go both ways (A-B means B-A)
 *   Directed:   edges have direction (A->B doesn't mean B->A)
 *   Weighted:   edges have a cost/weight (distances, etc.)
 *
 * Social network: nodes=people, edges=friendships
 * Map: nodes=cities, edges=roads (with weights=distances)
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Graph Introduction Sandbox ===\n");

        // Represent a graph as adjacency list
        // Nodes: 0, 1, 2, 3, 4
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i <= 4; i++) graph.put(i, new ArrayList<>());

        // Add edges (undirected)
        addEdge(graph, 0, 1);
        addEdge(graph, 0, 4);
        addEdge(graph, 1, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 1, 4);
        addEdge(graph, 2, 3);
        addEdge(graph, 3, 4);

        System.out.println("Graph adjacency list:");
        for (var entry : graph.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Add a new node 5 and connect it to node 2
        // graph.put(5, new ArrayList<>());
        // addEdge(graph, 2, 5);

        // TODO 2: Count the degree of each node (how many edges it has)
        // for (var entry : graph.entrySet())
        //     System.out.println("Node " + entry.getKey() + " degree: " + entry.getValue().size());

        // TODO 3: Check if two nodes are directly connected
        // System.out.println("0 and 1 connected? " + graph.get(0).contains(1));
    }

    static void addEdge(HashMap<Integer, List<Integer>> graph, int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u); // undirected
    }
}
