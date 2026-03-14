/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Linked Lists             ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * A Linked List is a chain of nodes.
 * Each node holds a VALUE and a POINTER to the next node.
 *
 *  [10|->] -> [20|->] -> [30|->] -> [40|null]
 *   head
 */
public class Sandbox {

    // Node class -- the building block
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Simple LinkedList with head pointer
    static Node head = null;

    public static void main(String[] args) {
        System.out.println("=== Linked List Sandbox ===\n");

        // Pre-loaded: build a list 10 -> 20 -> 30
        head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        System.out.println("Starting list:");
        printList(head);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Add a node at the end (value = 40)
        // head.next.next.next = new Node(40);
        // printList(head);

        // TODO 2: Print only the second node's value
        // System.out.println("Second node: " + head.next.data);

        // TODO 3: Change the middle node's value to 99
        // head.next.data = 99;
        // printList(head);

        // TODO 4: Try to traverse and find a value
        // Node current = head;
        // while (current != null) {
        //     if (current.data == 20) System.out.println("Found 20!");
        //     current = current.next;
        // }

        System.out.println("\nFinal list:");
        printList(head);
    }

    static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print("[" + current.data + "]");
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println(" -> null");
    }
}
