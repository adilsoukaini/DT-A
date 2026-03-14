import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Graphs Introduction     ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        GRAPHS INTRODUCTION           ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        System.out.println("-- PART 1: Undirected Graph --");
        undirectedGraphDemo();

        System.out.println("\n-- PART 2: Directed Graph --");
        directedGraphDemo();

        System.out.println("\n-- PART 3: Weighted Graph --");
        weightedGraphDemo();

        System.out.println("\n-- PART 4: Graph properties --");
        graphProperties();
    }

    static void undirectedGraphDemo() {
        // Represents: 0-1-2-3-4 with extra edges
        int[][] edges = {{0,1},{0,4},{1,2},{1,3},{1,4},{2,3},{3,4}};
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i <= 4; i++) g.put(i, new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        System.out.println("Undirected graph:");
        for (var entry : g.entrySet())
            System.out.println("  " + entry.getKey() + " <-> " + entry.getValue());
    }

    static void directedGraphDemo() {
        // Directed: A->B, A->C, B->D, C->D
        Map<String, List<String>> g = new HashMap<>();
        String[] nodes = {"A","B","C","D"};
        for (String n : nodes) g.put(n, new ArrayList<>());
        g.get("A").add("B"); g.get("A").add("C");
        g.get("B").add("D"); g.get("C").add("D");
        System.out.println("Directed graph (A->B means A has edge TO B):");
        for (var e : g.entrySet()) System.out.println("  " + e.getKey() + " -> " + e.getValue());
    }

    static void weightedGraphDemo() {
        // City distances
        System.out.println("Weighted undirected graph (cities):");
        System.out.println("  New York -- Boston (215 miles)");
        System.out.println("  New York -- Philadelphia (95 miles)");
        System.out.println("  Boston -- Philadelphia (305 miles)");
        System.out.println("Edges stored as int[]{from, to, weight}");
    }

    static void graphProperties() {
        System.out.println("Key Graph Terms:");
        System.out.println("  Vertex (Node): a point in the graph");
        System.out.println("  Edge: connection between two vertices");
        System.out.println("  Degree: number of edges on a vertex");
        System.out.println("  Path: sequence of vertices connected by edges");
        System.out.println("  Cycle: path that starts and ends at same vertex");
        System.out.println("  Connected: every vertex reachable from every other");
        System.out.println("  DAG: Directed Acyclic Graph (no cycles)");
    }
}
