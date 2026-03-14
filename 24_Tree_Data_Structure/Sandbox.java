/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Tree Data Structure      ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A Tree is a hierarchical data structure.
 * - One ROOT node at the top
 * - Each node has zero or more CHILDREN
 * - No cycles!
 *
 * Binary tree: each node has at most 2 children (left & right)
 */
public class Sandbox {

    static class TreeNode {
        int data;
        TreeNode left, right;
        TreeNode(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== Tree Data Structure Sandbox ===\n");

        // Build a tree manually:
        //        1
        //       / \
        //      2   3
        //     / \   \
        //    4   5   6
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);

        System.out.println("Tree structure:");
        System.out.println("       1 (root)");
        System.out.println("      / \\");
        System.out.println("     2   3");
        System.out.println("    / \\   \\");
        System.out.println("   4   5   6");

        System.out.println("\nRoot: " + root.data);
        System.out.println("Root's left child: " + root.left.data);
        System.out.println("Root's right child: " + root.right.data);
        System.out.println("Root's left-left grandchild: " + root.left.left.data);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Add a left child to node 3
        // root.right.left = new TreeNode(7);

        // TODO 2: Count all nodes in the tree
        // System.out.println("Total nodes: " + countNodes(root));

        // TODO 3: Find the height of the tree
        // height = 1 + max(height(left), height(right))
    }
}
