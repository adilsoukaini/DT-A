/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Adjacency Matrix         ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * An Adjacency Matrix is a 2D array where:
 *   matrix[i][j] = 1 means there IS an edge from i to j
 *   matrix[i][j] = 0 means there is NO edge from i to j
 *
 * Pros: O(1) edge lookup
 * Cons: O(V^2) space (even for sparse graphs)
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Adjacency Matrix Sandbox ===\n");

        // 5 nodes: 0,1,2,3,4
        int n = 5;
        int[][] matrix = new int[n][n];

        // Add edges (undirected)
        addEdge(matrix, 0, 1);
        addEdge(matrix, 0, 4);
        addEdge(matrix, 1, 2);
        addEdge(matrix, 1, 3);
        addEdge(matrix, 3, 4);

        System.out.println("Adjacency Matrix:");
        printMatrix(matrix, n);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Check if there's an edge between 0 and 4
        // System.out.println("0-4 edge? " + (matrix[0][4] == 1));

        // TODO 2: Add an edge between 2 and 4
        // addEdge(matrix, 2, 4);
        // printMatrix(matrix, n);

        // TODO 3: Count the degree of node 1
        // int degree = 0;
        // for (int j = 0; j < n; j++) degree += matrix[1][j];
        // System.out.println("Degree of node 1: " + degree);
    }

    static void addEdge(int[][] matrix, int u, int v) {
        matrix[u][v] = 1;
        matrix[v][u] = 1; // undirected
    }

    static void printMatrix(int[][] matrix, int n) {
        System.out.print("  ");
        for (int i = 0; i < n; i++) System.out.print(i + " ");
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < n; j++) System.out.print(matrix[i][j] + " ");
            System.out.println();
        }
    }
}
