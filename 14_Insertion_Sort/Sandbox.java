/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Insertion Sort           ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Insertion Sort builds a sorted array one element at a time.
 * Like sorting playing cards in your hand:
 * pick up one card and INSERT it in the correct position.
 *
 * Great for nearly-sorted data! O(n) best case.
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Insertion Sort Sandbox ===\n");

        int[] arr = {5, 2, 4, 6, 1, 3};
        System.out.print("Before: "); printArray(arr);

        insertionSort(arr);

        System.out.print("After:  "); printArray(arr);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Test on nearly-sorted data (should be very fast!)
        // int[] nearly = {1, 2, 3, 5, 4, 6};
        // insertionSort(nearly);

        // TODO 2: Test on reverse-sorted (worst case)
        // int[] reversed = {6, 5, 4, 3, 2, 1};
        // insertionSort(reversed);
    }

    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i]; // element to be inserted
            int j = i - 1;
            // Shift elements that are greater than key one position right
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key; // place key in correct position
        }
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
