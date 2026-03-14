import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Tree Traversal          ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    static class Node {
        int data; Node left, right;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           TREE TRAVERSAL             ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Node root = build();
        System.out.println("Tree:       4");
        System.out.println("           / \\");
        System.out.println("          2   6");
        System.out.println("         / \\ / \\");
        System.out.println("        1  3 5  7\n");

        System.out.print("In-order   (Left->Root->Right): "); inOrder(root);   System.out.println(" <- sorted for BST!");
        System.out.print("Pre-order  (Root->Left->Right): "); preOrder(root);  System.out.println(" <- root first");
        System.out.print("Post-order (Left->Right->Root): "); postOrder(root); System.out.println(" <- root last");

        System.out.println("\n-- Level-order (BFS) --");
        System.out.print("Level-order: "); levelOrder(root); System.out.println();

        System.out.println("\n-- Iterative In-order (using Stack) --");
        System.out.print("Iterative in-order: "); inOrderIterative(root); System.out.println();
    }

    static void inOrder(Node n) { if(n==null)return; inOrder(n.left); System.out.print(n.data+" "); inOrder(n.right); }
    static void preOrder(Node n) { if(n==null)return; System.out.print(n.data+" "); preOrder(n.left); preOrder(n.right); }
    static void postOrder(Node n) { if(n==null)return; postOrder(n.left); postOrder(n.right); System.out.print(n.data+" "); }

    static void levelOrder(Node root) {
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node node = q.poll();
            System.out.print(node.data + " ");
            if (node.left != null) q.offer(node.left);
            if (node.right != null) q.offer(node.right);
        }
    }

    // Iterative in-order: go as left as possible, then visit, then go right
    static void inOrderIterative(Node root) {
        Deque<Node> stack = new ArrayDeque<>();
        Node curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) { stack.push(curr); curr = curr.left; } // go left
            curr = stack.pop();
            System.out.print(curr.data + " "); // visit
            curr = curr.right;                  // go right
        }
    }

    static Node build() {
        Node root = new Node(4);
        root.left = new Node(2); root.right = new Node(6);
        root.left.left = new Node(1); root.left.right = new Node(3);
        root.right.left = new Node(5); root.right.right = new Node(7);
        return root;
    }
}
