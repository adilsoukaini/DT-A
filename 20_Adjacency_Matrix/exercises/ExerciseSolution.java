/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Adjacency Matrix║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        int n = 4;
        int[][] m = new int[n][n];
        addEdge(m,0,1); addEdge(m,0,2); addEdge(m,1,3); addEdge(m,2,3);
        System.out.println("Edges: " + countEdges(m, n));
        System.out.println("Path len 2 from 0 to 3? " + hasPathLength2(m, n, 0, 3));
        System.out.println("Adjacency list:");
        printAdjacencyList(m, n);
    }

    static int countEdges(int[][] m, int n) {
        int total = 0;
        for (int[] row : m) for (int v : row) total += v;
        return total / 2;
    }

    static boolean hasPathLength2(int[][] m, int n, int u, int v) {
        for (int k = 0; k < n; k++) {
            if (m[u][k] == 1 && m[k][v] == 1) return true; // found intermediate node
        }
        return false;
    }

    static void printAdjacencyList(int[][] m, int n) {
        for (int i = 0; i < n; i++) {
            System.out.print("  " + i + " -> [");
            boolean first = true;
            for (int j = 0; j < n; j++) {
                if (m[i][j] == 1) {
                    if (!first) System.out.print(", ");
                    System.out.print(j);
                    first = false;
                }
            }
            System.out.println("]");
        }
    }

    static void addEdge(int[][] m, int u, int v) { m[u][v] = 1; m[v][u] = 1; }
}
