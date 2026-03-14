/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Linked Lists            ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    // -- Node: the building block --
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    // -- Linked List with full operations --
    static class LinkedList {
        Node head;

        // APPEND: Add to end -- O(n)
        void append(int data) {
            Node newNode = new Node(data);
            if (head == null) { head = newNode; return; }
            Node current = head;
            while (current.next != null) current = current.next; // walk to end
            current.next = newNode;
        }

        // PREPEND: Add to front -- O(1)
        void prepend(int data) {
            Node newNode = new Node(data);
            newNode.next = head; // new node points to old head
            head = newNode;      // new node becomes head
        }

        // INSERT AT INDEX -- O(n)
        void insertAt(int index, int data) {
            if (index == 0) { prepend(data); return; }
            Node newNode = new Node(data);
            Node current = head;
            for (int i = 0; i < index - 1; i++) {
                if (current == null) throw new IndexOutOfBoundsException();
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }

        // DELETE by value -- O(n)
        void delete(int data) {
            if (head == null) return;
            if (head.data == data) { head = head.next; return; }
            Node current = head;
            while (current.next != null) {
                if (current.next.data == data) {
                    current.next = current.next.next; // skip the node
                    return;
                }
                current = current.next;
            }
        }

        // SEARCH -- O(n)
        boolean contains(int data) {
            Node current = head;
            while (current != null) {
                if (current.data == data) return true;
                current = current.next;
            }
            return false;
        }

        // SIZE -- O(n)
        int size() {
            int count = 0;
            Node current = head;
            while (current != null) { count++; current = current.next; }
            return count;
        }

        // REVERSE -- O(n)
        void reverse() {
            Node prev = null;
            Node current = head;
            while (current != null) {
                Node next = current.next; // save next
                current.next = prev;     // reverse pointer
                prev = current;          // move prev forward
                current = next;          // move current forward
            }
            head = prev; // prev is now the new head
        }

        void print() {
            Node current = head;
            System.out.print("HEAD -> ");
            while (current != null) {
                System.out.print("[" + current.data + "] -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       LINKED LIST DATA STRUCTURE     ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        LinkedList list = new LinkedList();

        System.out.println("-- Building the list --");
        list.append(10);    list.print();
        list.append(20);    list.print();
        list.append(30);    list.print();
        list.append(40);    list.print();

        System.out.println("\n-- Prepend 5 to front --");
        list.prepend(5);    list.print();

        System.out.println("\n-- Insert 25 at index 3 --");
        list.insertAt(3, 25); list.print();

        System.out.println("\n-- Delete value 20 --");
        list.delete(20);    list.print();

        System.out.println("\n-- Search --");
        System.out.println("Contains 25? " + list.contains(25));
        System.out.println("Contains 99? " + list.contains(99));
        System.out.println("Size: " + list.size());

        System.out.println("\n-- Reverse --");
        list.reverse();     list.print();
    }
}
