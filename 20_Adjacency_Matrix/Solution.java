/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Adjacency Matrix        ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        ADJACENCY MATRIX              ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int n = 5;
        int[][] matrix = new int[n][n];
        int[][] edges = {{0,1},{0,4},{1,2},{1,3},{1,4},{2,3},{3,4}};
        for (int[] e : edges) { matrix[e[0]][e[1]] = 1; matrix[e[1]][e[0]] = 1; }

        System.out.println("-- Graph as Adjacency Matrix --");
        printMatrix(matrix, n);

        System.out.println("\n-- O(1) edge check: matrix[1][3] = " + matrix[1][3] + " (1=edge exists) --");
        System.out.println("-- O(1) edge check: matrix[0][3] = " + matrix[0][3] + " (0=no edge)    --");

        System.out.println("\n-- Degree of each node (sum of row) --");
        for (int i = 0; i < n; i++) {
            int degree = 0;
            for (int j = 0; j < n; j++) degree += matrix[i][j];
            System.out.println("  Node " + i + " degree = " + degree);
        }

        System.out.println("\n-- Weighted graph (0 = no edge, weight > 0 = edge) --");
        int[][] weighted = new int[4][4];
        weighted[0][1] = 5; weighted[1][0] = 5;
        weighted[0][2] = 3; weighted[2][0] = 3;
        weighted[1][3] = 2; weighted[3][1] = 2;
        weighted[2][3] = 7; weighted[3][2] = 7;
        System.out.println("Weighted adjacency matrix:");
        printMatrix(weighted, 4);
    }

    static void printMatrix(int[][] matrix, int n) {
        System.out.print("  ");
        for (int i = 0; i < n; i++) System.out.printf("%3d", i);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%2d", i);
            for (int j = 0; j < n; j++) System.out.printf("%3d", matrix[i][j]);
            System.out.println();
        }
    }
}
