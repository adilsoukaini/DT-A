/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Binary Search Tree      ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static class BST {
        Node root;

        // INSERT -- O(log n) average, O(n) worst case
        // Rule: smaller values go LEFT, larger go RIGHT
        Node insert(Node node, int data) {
            if (node == null) return new Node(data); // found the spot!
            if (data < node.data)
                node.left = insert(node.left, data);   // go left
            else if (data > node.data)
                node.right = insert(node.right, data); // go right
            // equal: ignore duplicates
            return node;
        }
        void insert(int data) { root = insert(root, data); }

        // SEARCH -- O(log n) average
        boolean search(Node node, int data) {
            if (node == null) return false;           // not found
            if (data == node.data) return true;       // found!
            if (data < node.data) return search(node.left, data);  // go left
            return search(node.right, data);           // go right
        }
        boolean search(int data) { return search(root, data); }

        // DELETE -- O(log n) average
        // 3 cases: no children, one child, two children
        Node delete(Node node, int data) {
            if (node == null) return null;
            if (data < node.data) { node.left = delete(node.left, data); }
            else if (data > node.data) { node.right = delete(node.right, data); }
            else {
                // CASE 1: Leaf node (no children) -- just remove it
                if (node.left == null && node.right == null) return null;
                // CASE 2: One child -- replace with that child
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                // CASE 3: Two children -- replace with in-order successor
                // (smallest value in the right subtree)
                Node successor = findMin(node.right);
                node.data = successor.data;
                node.right = delete(node.right, successor.data);
            }
            return node;
        }
        void delete(int data) { root = delete(root, data); }

        Node findMin(Node node) {
            while (node.left != null) node = node.left; // go all the way left
            return node;
        }

        // IN-ORDER TRAVERSAL: Left -> Root -> Right = SORTED output!
        void inOrder(Node node) {
            if (node == null) return;
            inOrder(node.left);
            System.out.print(node.data + " ");
            inOrder(node.right);
        }
        void printSorted() { inOrder(root); System.out.println(); }
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       BINARY SEARCH TREE (BST)       ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        BST tree = new BST();

        System.out.println("-- Building BST: insert 50, 30, 70, 20, 40, 60, 80 --");
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) {
            tree.insert(v);
            System.out.print("After insert(" + v + "): ");
            tree.printSorted();
        }
        /*
         Tree structure:
                [50]
               /    \
            [30]    [70]
            /  \    /  \
          [20][40][60][80]
        */

        System.out.println("\n-- Searching --");
        System.out.println("search(40): " + tree.search(40));
        System.out.println("search(55): " + tree.search(55));

        System.out.println("\n-- Deleting --");
        System.out.println("delete(20) -- leaf node:");
        tree.delete(20); tree.printSorted();

        System.out.println("delete(30) -- node with two children:");
        tree.delete(30); tree.printSorted();
        // 30 is replaced by its in-order successor (40)
    }
}
