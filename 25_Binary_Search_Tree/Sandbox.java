/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Binary Search Tree (BST) ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A BST organizes values so that:
 *   - Left child < parent
 *   - Right child > parent
 *
 *        [50]
 *       /    \
 *    [30]    [70]
 *    /  \    /  \
 *  [20][40][60][80]
 */
public class Sandbox {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node root = null;

    public static void main(String[] args) {
        System.out.println("=== Binary Search Tree Sandbox ===\n");

        // Pre-loaded: build a BST
        root = insert(root, 50);
        root = insert(root, 30);
        root = insert(root, 70);
        root = insert(root, 20);
        root = insert(root, 40);

        System.out.println("Tree (in-order = sorted!): ");
        inOrder(root);
        System.out.println();

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Insert more values
        // root = insert(root, 60);
        // root = insert(root, 80);
        // inOrder(root); System.out.println();

        // TODO 2: Search for a value
        // System.out.println("Contains 40? " + search(root, 40));
        // System.out.println("Contains 99? " + search(root, 99));

        // TODO 3: What is the smallest value in the tree?
        // (Hint: it's the leftmost node!)
        // Node current = root;
        // while (current.left != null) current = current.left;
        // System.out.println("Minimum: " + current.data);
    }

    static Node insert(Node node, int data) {
        if (node == null) return new Node(data);
        if (data < node.data) node.left = insert(node.left, data);
        else if (data > node.data) node.right = insert(node.right, data);
        return node;
    }

    static boolean search(Node node, int data) {
        if (node == null) return false;
        if (data == node.data) return true;
        if (data < node.data) return search(node.left, data);
        return search(node.right, data);
    }

    static void inOrder(Node node) {
        if (node == null) return;
        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }
}
