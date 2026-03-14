/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Tree Data Structure    ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    static class TreeNode {
        int data;
        TreeNode left, right;
        TreeNode(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== Tree Exercises ===\n");
        // Tree:  1, left=2, right=3, 2.left=4, 2.right=5, 3.right=6
        TreeNode root = build();

        System.out.println("Exercise 1: Max value in tree");
        System.out.println("Max: " + findMax(root) + " (expected: 6)\n");

        System.out.println("Exercise 2: Sum of all leaves");
        System.out.println("Leaf sum: " + leafSum(root) + " (expected: 15 = 4+5+6)\n");

        System.out.println("Exercise 3: Mirror/flip the tree");
        mirror(root);
        System.out.println("After mirror, root.left = " + root.left.data + " (expected: 3, was 2)");
    }

    /** TODO: Find the maximum value in the tree */
    static int findMax(TreeNode node) {
        // TODO: max(node.data, findMax(left), findMax(right))
        return Integer.MIN_VALUE;
    }

    /** TODO: Sum only the leaf nodes */
    static int leafSum(TreeNode node) {
        // TODO: if leaf, return node.data; else return leafSum(left) + leafSum(right)
        return 0;
    }

    /** TODO: Mirror the tree (swap all left and right children) */
    static void mirror(TreeNode node) {
        // TODO: swap node.left and node.right, then recurse on both
    }

    static TreeNode build() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        return root;
    }
}
