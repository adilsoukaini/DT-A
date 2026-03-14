/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Binary Search Tree     ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== BST Exercises ===\n");

        // Build: 50, 30, 70, 20, 40, 60, 80
        Node root = null;
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) root = insert(root, v);

        System.out.println("Exercise 1: Height of BST");
        System.out.println("Height: " + height(root) + " (expected: 3)\n");

        System.out.println("Exercise 2: Is Valid BST?");
        System.out.println("Valid BST? " + isValidBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE));
        // Create an invalid BST manually
        Node invalid = new Node(5);
        invalid.left = new Node(1);
        invalid.right = new Node(4); // 4 < 5, should be > 5 for valid BST
        invalid.right.left = new Node(3);
        invalid.right.right = new Node(6);
        System.out.println("Invalid tree valid? " + isValidBST(invalid, Integer.MIN_VALUE, Integer.MAX_VALUE) + "\n");

        System.out.println("Exercise 3: Lowest Common Ancestor");
        System.out.println("LCA(20, 40): " + lca(root, 20, 40) + " (expected: 30)");
        System.out.println("LCA(20, 60): " + lca(root, 20, 60) + " (expected: 50)");
    }

    /**
     * TODO Exercise 1: Find the height of the BST.
     * Height = number of edges on the longest path from root to leaf.
     * A single node has height 1. Empty tree has height 0.
     * Hint: height = 1 + max(height(left), height(right))
     */
    static int height(Node node) {
        // TODO: implement recursively
        return 0; // replace this
    }

    /**
     * TODO Exercise 2: Validate that a tree IS a valid BST.
     * Every node must satisfy: min < node.data < max
     * For left children, max becomes parent's value.
     * For right children, min becomes parent's value.
     */
    static boolean isValidBST(Node node, int min, int max) {
        // TODO: implement validation
        // Base case: null node is valid
        // Check: node.data > min && node.data < max
        // Recurse left with updated max, recurse right with updated min
        return true; // replace this
    }

    /**
     * TODO Exercise 3: Find the Lowest Common Ancestor (LCA) of two nodes.
     * LCA is the deepest node that has both p and q as descendants.
     * In a BST, use the BST property:
     *   if both p and q < node -> LCA is in left subtree
     *   if both p and q > node -> LCA is in right subtree
     *   otherwise -> current node IS the LCA
     */
    static int lca(Node node, int p, int q) {
        // TODO: implement using BST property
        return -1; // replace this
    }

    // Helper: insert into BST
    static Node insert(Node node, int data) {
        if (node == null) return new Node(data);
        if (data < node.data) node.left = insert(node.left, data);
        else if (data > node.data) node.right = insert(node.right, data);
        return node;
    }
}
