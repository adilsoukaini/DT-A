import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Depth First Search (DFS) ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * DFS explores as FAR as possible along each branch
 * before backtracking. Uses a STACK (or recursion).
 *
 * Like exploring a maze: always go forward until you hit
 * a dead end, then backtrack and try another path.
 */
public class Sandbox {

    static Map<Integer, List<Integer>> graph = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("=== Depth First Search Sandbox ===\n");

        // Build graph
        for (int i = 0; i < 6; i++) graph.put(i, new ArrayList<>());
        addEdge(0,1); addEdge(0,2); addEdge(1,3); addEdge(1,4); addEdge(2,5);

        System.out.println("Graph (adjacency list):");
        for (int i = 0; i < 6; i++) System.out.println("  " + i + " -> " + graph.get(i));

        System.out.println("\nDFS from node 0: ");
        dfs(0);
        System.out.println();

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: DFS from node 2 -- which nodes does it visit?
        // TODO 2: What if you DFS from a disconnected node?
        // TODO 3: Use DFS to find if there's a path from 0 to 5
    }

    static void dfs(int start) {
        Set<Integer> visited = new HashSet<>();
        dfsHelper(start, visited);
    }

    static void dfsHelper(int node, Set<Integer> visited) {
        visited.add(node);
        System.out.print(node + " ");
        for (int neighbor : graph.get(node)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    static void addEdge(int u, int v) { graph.get(u).add(v); graph.get(v).add(u); }
}
