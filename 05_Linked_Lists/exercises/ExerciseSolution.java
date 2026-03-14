/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Linked Lists  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        System.out.println("=== Linked List Exercise Solutions ===\n");

        Node head = buildList(new int[]{1, 2, 3, 4, 5});

        System.out.println("Exercise 1: Find Middle");
        System.out.print("List: "); printList(head);
        System.out.println("Middle node value: " + findMiddle(head).data);
        System.out.println();

        System.out.println("Exercise 2: Cycle Detection");
        System.out.println("Normal list: hasCycle = " + hasCycle(buildList(new int[]{1,2,3})));
        Node cycleList = buildList(new int[]{1, 2, 3, 4, 5});
        createCycle(cycleList, 1);
        System.out.println("Cycled list: hasCycle = " + hasCycle(cycleList));
        System.out.println();

        System.out.println("Exercise 3: Remove Nth from End");
        Node h = buildList(new int[]{1,2,3,4,5});
        System.out.print("Before: "); printList(h);
        h = removeNthFromEnd(h, 2);
        System.out.print("After (remove 2nd from end): "); printList(h);
    }

    // Find middle: slow moves 1 step, fast moves 2 steps.
    // When fast hits the end, slow is at the middle.
    static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;       // 1 step
            fast = fast.next.next;  // 2 steps
        }
        return slow; // slow is now at the middle
    }

    // Floyd's Cycle Detection (Tortoise and Hare)
    // If there's a cycle, fast will eventually lap slow and they'll meet.
    static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true; // they met -> cycle!
        }
        return false; // fast reached null -> no cycle
    }

    // Remove Nth from end using two pointers.
    // First pointer leads by n steps. When it reaches end, second is at target.
    static Node removeNthFromEnd(Node head, int n) {
        // Use a dummy node to handle edge case of removing the head
        Node dummy = new Node(0);
        dummy.next = head;
        Node first = dummy;
        Node second = dummy;

        // Advance first pointer n+1 steps
        for (int i = 0; i <= n; i++) {
            first = first.next;
        }

        // Move both until first reaches the end
        while (first != null) {
            first = first.next;
            second = second.next;
        }

        // second is now just before the node to remove
        second.next = second.next.next;
        return dummy.next;
    }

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
        tail.next = cycleNode;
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
