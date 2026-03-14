/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Tree Structure  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    static class TreeNode {
        int data;
        TreeNode left, right;
        TreeNode(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        TreeNode root = build();
        System.out.println("Max: " + findMax(root));
        System.out.println("Leaf sum: " + leafSum(root));
        mirror(root);
        System.out.println("After mirror, root.left=" + root.left.data + " (was 2, now 3)");
    }

    static int findMax(TreeNode node) {
        if (node == null) return Integer.MIN_VALUE;
        int leftMax = findMax(node.left);
        int rightMax = findMax(node.right);
        return Math.max(node.data, Math.max(leftMax, rightMax));
    }

    static int leafSum(TreeNode node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return node.data; // leaf
        return leafSum(node.left) + leafSum(node.right);
    }

    static void mirror(TreeNode node) {
        if (node == null) return;
        // Swap left and right
        TreeNode temp = node.left;
        node.left = node.right;
        node.right = temp;
        // Recurse on both children
        mirror(node.left);
        mirror(node.right);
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
