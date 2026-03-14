import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Tree Traversal         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    static class Node {
        int data; Node left, right;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== Tree Traversal Exercises ===\n");
        Node root = build();

        System.out.println("Exercise 1: All four traversals");
        System.out.print("In-order:    "); inOrder(root);    System.out.println();
        System.out.print("Pre-order:   "); preOrder(root);   System.out.println();
        System.out.print("Post-order:  "); postOrder(root);  System.out.println();
        System.out.print("Level-order: "); levelOrder(root); System.out.println();
        System.out.println();

        System.out.println("Exercise 2: Build tree from traversals");
        // Given in-order [1,2,3,4,5,6,7] and pre-order [4,2,1,3,6,5,7]
        // Can you reconstruct the tree? (advanced)
        System.out.println("(See README for the theory)\n");

        System.out.println("Exercise 3: Iterative pre-order using a Stack");
        System.out.print("Iterative pre-order: "); iterativePreOrder(root); System.out.println();
    }

    /** TODO: In-order traversal */
    static void inOrder(Node n) {
        // TODO: left, visit, right
    }

    /** TODO: Pre-order traversal */
    static void preOrder(Node n) {
        // TODO: visit, left, right
    }

    /** TODO: Post-order traversal */
    static void postOrder(Node n) {
        // TODO: left, right, visit
    }

    /** TODO: Level-order using a Queue */
    static void levelOrder(Node root) {
        // TODO: BFS with a queue of TreeNodes
    }

    /** TODO Exercise 3: Iterative pre-order using an explicit Stack */
    static void iterativePreOrder(Node root) {
        // TODO: push root, then while stack not empty: pop, print, push right, push left
        // (push right first so left is processed first)
    }

    static Node build() {
        Node root = new Node(4);
        root.left = new Node(2); root.right = new Node(6);
        root.left.left = new Node(1); root.left.right = new Node(3);
        root.right.left = new Node(5); root.right.right = new Node(7);
        return root;
    }
}
