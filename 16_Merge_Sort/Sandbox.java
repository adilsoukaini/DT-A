/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Merge Sort               ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Merge Sort: DIVIDE the array in half, SORT each half,
 * then MERGE them back together.
 *
 * It's a classic "divide and conquer" algorithm.
 * Time: O(n log n) always -- consistent and fast!
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Merge Sort Sandbox ===\n");

        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        System.out.print("Before: "); printArray(arr);

        mergeSort(arr, 0, arr.length - 1);

        System.out.print("After:  "); printArray(arr);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");
        // TODO 1: Try with a single element array (should be unchanged)
        // int[] single = {42};
        // mergeSort(single, 0, 0);

        // TODO 2: Try with an already-sorted array
        // int[] sorted = {1, 2, 3, 4, 5};
        // mergeSort(sorted, 0, sorted.length - 1);
        // (Merge sort is always O(n log n) regardless!)
    }

    static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return; // base case: 1 element
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);       // sort left half
        mergeSort(arr, mid + 1, right);  // sort right half
        merge(arr, left, mid, right);    // merge both halves
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
