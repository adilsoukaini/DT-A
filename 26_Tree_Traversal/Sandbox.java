import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Tree Traversal           ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Tree traversal: visit every node in a specific ORDER.
 *
 * Three depth-first orders:
 *   In-order:  Left -> Root -> Right (gives sorted output for BST!)
 *   Pre-order: Root -> Left -> Right (good for copying a tree)
 *   Post-order: Left -> Right -> Root (good for deleting a tree)
 *
 * Level-order: row by row using BFS (breadth-first)
 */
public class Sandbox {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== Tree Traversal Sandbox ===\n");

        //      4
        //     / \
        //    2   6
        //   / \ / \
        //  1  3 5  7
        Node root = new Node(4);
        root.left = new Node(2);  root.right = new Node(6);
        root.left.left = new Node(1); root.left.right = new Node(3);
        root.right.left = new Node(5); root.right.right = new Node(7);

        System.out.print("In-order   (L->N->R): "); inOrder(root);   System.out.println();
        System.out.print("Pre-order  (N->L->R): "); preOrder(root);  System.out.println();
        System.out.print("Post-order (L->R->N): "); postOrder(root); System.out.println();

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Notice in-order gives 1,2,3,4,5,6,7 (sorted!) - why?
        // TODO 2: What would in-order give for a non-BST tree?
        // TODO 3: Implement level-order traversal using a Queue
    }

    static void inOrder(Node n) {
        if (n == null) return;
        inOrder(n.left); System.out.print(n.data + " "); inOrder(n.right);
    }
    static void preOrder(Node n) {
        if (n == null) return;
        System.out.print(n.data + " "); preOrder(n.left); preOrder(n.right);
    }
    static void postOrder(Node n) {
        if (n == null) return;
        postOrder(n.left); postOrder(n.right); System.out.print(n.data + " ");
    }
}
