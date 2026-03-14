/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Quick Sort               ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Quick Sort picks a PIVOT, partitions the array so
 * everything < pivot is left, everything > pivot is right,
 * then recursively sorts both sides.
 *
 * Average: O(n log n) -- often faster than merge sort in practice!
 * Worst:   O(n^2) -- happens with bad pivot choice on sorted input
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Quick Sort Sandbox ===\n");

        int[] arr = {10, 7, 8, 9, 1, 5};
        System.out.print("Before: "); printArray(arr);

        quickSort(arr, 0, arr.length - 1);

        System.out.print("After:  "); printArray(arr);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: What happens if you sort an already-sorted array?
        // int[] sorted = {1,2,3,4,5};
        // quickSort(sorted, 0, sorted.length-1);
        // (With last-element pivot, this is worst case O(n^2)!)

        // TODO 2: Try randomizing the pivot to avoid worst case
        // Swap a random element with arr[right] before calling partition
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Partition: put pivot in correct position, smaller on left, larger on right
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // last element as pivot
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i+1]; arr[i+1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
