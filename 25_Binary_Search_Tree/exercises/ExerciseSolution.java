/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: BST           ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== BST Exercise Solutions ===\n");

        Node root = null;
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) root = insert(root, v);

        System.out.println("Exercise 1: Height");
        System.out.println("Height of tree: " + height(root));

        System.out.println("\nExercise 2: Validate BST");
        System.out.println("Valid tree: " + isValidBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE));
        Node invalid = new Node(5);
        invalid.left = new Node(1);
        invalid.right = new Node(4);
        invalid.right.left = new Node(3);
        invalid.right.right = new Node(6);
        System.out.println("Invalid tree: " + isValidBST(invalid, Integer.MIN_VALUE, Integer.MAX_VALUE));

        System.out.println("\nExercise 3: LCA");
        System.out.println("LCA(20, 40) = " + lca(root, 20, 40));
        System.out.println("LCA(20, 60) = " + lca(root, 20, 60));
        System.out.println("LCA(60, 80) = " + lca(root, 60, 80));
    }

    // Height: 1 + max of left and right subtree heights
    // Recurs down to every leaf, returns the deepest path length
    static int height(Node node) {
        if (node == null) return 0; // empty contributes nothing
        int leftHeight = height(node.left);
        int rightHeight = height(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // Validate BST: maintain valid range for each node
    // Left subtree: all values must be < parent (max shrinks)
    // Right subtree: all values must be > parent (min grows)
    static boolean isValidBST(Node node, int min, int max) {
        if (node == null) return true; // empty subtree is fine
        if (node.data <= min || node.data >= max) return false; // out of valid range
        return isValidBST(node.left, min, node.data)   // left: max = current
            && isValidBST(node.right, node.data, max); // right: min = current
    }

    // LCA in BST: exploit the BST ordering property
    // Both p and q less than current -> LCA must be in left subtree
    // Both p and q greater than current -> LCA must be in right subtree
    // Otherwise, current node is the "split point" = LCA
    static int lca(Node node, int p, int q) {
        if (node == null) return -1;
        if (p < node.data && q < node.data) return lca(node.left, p, q);
        if (p > node.data && q > node.data) return lca(node.right, p, q);
        return node.data; // split point found
    }

    static Node insert(Node node, int data) {
        if (node == null) return new Node(data);
        if (data < node.data) node.left = insert(node.left, data);
        else if (data > node.data) node.right = insert(node.right, data);
        return node;
    }
}
