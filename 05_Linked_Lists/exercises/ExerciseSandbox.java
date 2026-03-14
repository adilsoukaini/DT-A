/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Linked Lists           ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== Linked List Exercises ===\n");

        // Build a test list: 1 -> 2 -> 3 -> 4 -> 5
        Node head = buildList(new int[]{1, 2, 3, 4, 5});

        System.out.println("Exercise 1: Find the middle node");
        System.out.print("List: "); printList(head);
        System.out.println("Middle: " + findMiddle(head).data + " (expected: 3)\n");

        System.out.println("Exercise 2: Detect a cycle");
        System.out.println("Normal list has cycle? " + hasCycle(head) + " (expected: false)");
        // Create a cycle: tail points back to node at index 1
        Node cycleHead = buildList(new int[]{1, 2, 3, 4, 5});
        createCycle(cycleHead, 1); // tail -> node[1]
        System.out.println("List with cycle has cycle? " + hasCycle(cycleHead) + " (expected: true)\n");

        System.out.println("Exercise 3: Remove Nth node from end");
        Node head3 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.print("Before: "); printList(head3);
        head3 = removeNthFromEnd(head3, 2);
        System.out.print("After removing 2nd from end: "); printList(head3);
        System.out.println("Expected: 1 -> 2 -> 3 -> 5 -> null");
    }

    /**
     * TODO Exercise 1: Find the middle node using the slow/fast pointer technique.
     * slow moves 1 step, fast moves 2 steps.
     * When fast reaches the end, slow is at the middle.
     */
    static Node findMiddle(Node head) {
        // TODO: implement two-pointer (tortoise and hare) approach
        return null; // replace this
    }

    /**
     * TODO Exercise 2: Detect if a linked list has a cycle (loop).
     * Use Floyd's cycle detection: slow/fast pointers.
     * If they ever meet, there's a cycle.
     */
    static boolean hasCycle(Node head) {
        // TODO: implement Floyd's algorithm
        // slow = head, fast = head
        // while fast != null && fast.next != null:
        //   slow = slow.next
        //   fast = fast.next.next
        //   if slow == fast: return true
        // return false
        return false; // replace this
    }

    /**
     * TODO Exercise 3: Remove the Nth node from the end of the list.
     * Use two pointers: advance first pointer n steps ahead,
     * then move both until first reaches the end.
     * The second pointer will be just before the node to remove.
     */
    static Node removeNthFromEnd(Node head, int n) {
        // TODO: implement two-pointer approach
        return head; // replace this
    }

    // --- Helper methods ---
    static Node buildList(int[] values) {
        if (values.length == 0) return null;
        Node head = new Node(values[0]);
        Node current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
        }
        return head;
    }

    static void createCycle(Node head, int pos) {
        Node tail = head;
        Node cycleNode = head;
        int i = 0;
        while (tail.next != null) {
            if (i == pos) cycleNode = tail;
            tail = tail.next;
            i++;
        }
        tail.next = cycleNode; // create the cycle
    }

    static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println(" -> null");
    }
}
