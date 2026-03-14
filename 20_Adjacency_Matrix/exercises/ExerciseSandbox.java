/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISES: Adjacency Matrix        ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Adjacency Matrix Exercises ===\n");

        int n = 4;
        int[][] m = new int[n][n];
        // Build: 0-1, 0-2, 1-3, 2-3
        addEdge(m,0,1); addEdge(m,0,2); addEdge(m,1,3); addEdge(m,2,3);

        System.out.println("Exercise 1: Count total edges");
        System.out.println("Edges: " + countEdges(m, n) + " (expected: 4)\n");

        System.out.println("Exercise 2: Is there a path of length 2 from 0 to 3?");
        System.out.println("Path of len 2 from 0 to 3? " + hasPathLength2(m, n, 0, 3) + " (expected: true)\n");

        System.out.println("Exercise 3: Convert to adjacency list");
        printAdjacencyList(m, n);
    }

    /** TODO: Count total edges in undirected graph */
    static int countEdges(int[][] m, int n) {
        // Sum all 1s and divide by 2 (each edge stored twice)
        return 0;
    }

    /** TODO: Check if there exists a path of exactly length 2 from u to v.
     *  That means: exists some intermediate node k where m[u][k]=1 AND m[k][v]=1 */
    static boolean hasPathLength2(int[][] m, int n, int u, int v) {
        return false;
    }

    /** TODO: Print adjacency list representation from the matrix */
    static void printAdjacencyList(int[][] m, int n) {
        // For each node i, print all j where m[i][j] == 1
    }

    static void addEdge(int[][] m, int u, int v) {
        m[u][v] = 1; m[v][u] = 1;
    }
}
