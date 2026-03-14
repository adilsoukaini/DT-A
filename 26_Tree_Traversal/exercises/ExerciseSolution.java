import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Tree Traversal  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    static class Node {
        int data; Node left, right;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        Node root = build();
        System.out.print("In-order:    "); inOrder(root);    System.out.println();
        System.out.print("Pre-order:   "); preOrder(root);   System.out.println();
        System.out.print("Post-order:  "); postOrder(root);  System.out.println();
        System.out.print("Level-order: "); levelOrder(root); System.out.println();
        System.out.print("Iter preOrder: "); iterativePreOrder(root); System.out.println();
    }

    static void inOrder(Node n) { if(n==null)return; inOrder(n.left); System.out.print(n.data+" "); inOrder(n.right); }
    static void preOrder(Node n) { if(n==null)return; System.out.print(n.data+" "); preOrder(n.left); preOrder(n.right); }
    static void postOrder(Node n) { if(n==null)return; postOrder(n.left); postOrder(n.right); System.out.print(n.data+" "); }

    static void levelOrder(Node root) {
        if (root == null) return;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node node = q.poll(); System.out.print(node.data + " ");
            if (node.left != null) q.offer(node.left);
            if (node.right != null) q.offer(node.right);
        }
    }

    // Iterative pre-order: push right first, then left (so left is processed first)
    static void iterativePreOrder(Node root) {
        if (root == null) return;
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            System.out.print(node.data + " ");
            if (node.right != null) stack.push(node.right); // push right first
            if (node.left != null) stack.push(node.left);   // push left second (processed first)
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
