/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Dynamic Arrays          ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 *
 * We implement our own simplified dynamic array from scratch
 * to understand HOW ArrayList works internally.
 */
public class Solution {

    // Our own dynamic array implementation
    static class DynamicArray {
        private int[] data;
        private int size;
        private int capacity;

        DynamicArray() {
            capacity = 4; // start small
            data = new int[capacity];
            size = 0;
        }

        // ADD to end -- amortized O(1)
        // Most of the time O(1), occasionally O(n) when resizing
        void add(int value) {
            if (size == capacity) {
                resize(); // double the capacity
            }
            data[size++] = value;
        }

        // Double the internal array when full
        private void resize() {
            capacity *= 2;
            int[] newData = new int[capacity];
            // Copy all existing elements
            for (int i = 0; i < size; i++) {
                newData[i] = data[i];
            }
            data = newData;
            System.out.println("    [RESIZE] Capacity doubled to " + capacity);
        }

        // GET by index -- O(1)
        int get(int index) {
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
            return data[index];
        }

        // INSERT at index -- O(n) due to shifting
        void insert(int index, int value) {
            if (size == capacity) resize();
            // Shift elements right to make room
            for (int i = size; i > index; i--) {
                data[i] = data[i - 1];
            }
            data[index] = value;
            size++;
        }

        // REMOVE at index -- O(n) due to shifting
        void remove(int index) {
            // Shift elements left to fill the gap
            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }
            size--;
        }

        int size() { return size; }
        int capacity() { return capacity; }

        void print() {
            System.out.print("  [");
            for (int i = 0; i < size; i++) {
                System.out.print(data[i]);
                if (i < size - 1) System.out.print(", ");
            }
            System.out.println("]  size=" + size + "  capacity=" + capacity);
        }
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       DYNAMIC ARRAYS                 ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        DynamicArray da = new DynamicArray();

        System.out.println("-- Adding 8 elements (watch for resizes!) --");
        for (int i = 1; i <= 8; i++) {
            System.out.print("add(" + i + "):");
            da.add(i);
            da.print();
        }

        System.out.println("\n-- Insert 99 at index 3 (shifts elements right) --");
        da.insert(3, 99);
        da.print();

        System.out.println("\n-- Remove at index 0 (shifts elements left) --");
        da.remove(0);
        da.print();

        System.out.println("\n-- Get by index (O(1)) --");
        System.out.println("get(0) = " + da.get(0));
        System.out.println("get(2) = " + da.get(2));
    }
}
