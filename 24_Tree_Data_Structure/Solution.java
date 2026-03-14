import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Tree Data Structure     ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    static class TreeNode {
        int data;
        TreeNode left, right;
        TreeNode(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        TREE DATA STRUCTURE           ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        TreeNode root = buildTree();
        System.out.println("Tree:        1");
        System.out.println("            / \\");
        System.out.println("           2   3");
        System.out.println("          / \\   \\");
        System.out.println("         4   5   6\n");

        System.out.println("-- Properties --");
        System.out.println("Height:       " + height(root));
        System.out.println("Node count:   " + countNodes(root));
        System.out.println("Leaf count:   " + countLeaves(root));
        System.out.println("Sum of nodes: " + sum(root));

        System.out.println("\n-- Level-order (BFS on tree) --");
        levelOrder(root);

        System.out.println("\n-- Is balanced? --");
        System.out.println("Balanced: " + isBalanced(root));
    }

    static TreeNode buildTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        return root;
    }

    static int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    static int countNodes(TreeNode node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    static int countLeaves(TreeNode node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1; // leaf
        return countLeaves(node.left) + countLeaves(node.right);
    }

    static int sum(TreeNode node) {
        if (node == null) return 0;
        return node.data + sum(node.left) + sum(node.right);
    }

    static void levelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            System.out.print("Level " + level + ": ");
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                System.out.print(node.data + " ");
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
            System.out.println(); level++;
        }
    }

    static boolean isBalanced(TreeNode node) {
        return checkHeight(node) != -1;
    }
    static int checkHeight(TreeNode node) {
        if (node == null) return 0;
        int left = checkHeight(node.left);
        int right = checkHeight(node.right);
        if (left == -1 || right == -1 || Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }
}
