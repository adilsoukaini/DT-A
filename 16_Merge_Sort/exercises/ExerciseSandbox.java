/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Merge Sort             ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Merge Sort Exercises ===\n");

        System.out.println("Exercise 1: Count inversions");
        int[] arr1 = {3, 1, 2};
        System.out.println("Inversions in [3,1,2]: " + countInversions(arr1.clone()) + " (expected: 2)");
        // Inversions: (3,1) and (3,2) - pairs where left > right

        System.out.println("\nExercise 2: Sort descending with merge sort");
        int[] arr2 = {5, 2, 8, 1, 9};
        mergeSortDescending(arr2, 0, arr2.length - 1);
        System.out.print("Result: "); printArray(arr2);
        System.out.println("Expected: [9, 8, 5, 2, 1]\n");

        System.out.println("Exercise 3: Merge k sorted arrays");
        int[][] arrays = {{1,5,9},{2,6,10},{3,7,11}};
        int[] merged = mergeKSorted(arrays);
        System.out.print("Merged: "); printArray(merged);
        System.out.println("Expected: [1,2,3,5,6,7,9,10,11]");
    }

    /** TODO: Count inversions - pairs (i,j) where i<j and arr[i]>arr[j].
     *  Modify merge sort: each time you take from RIGHT before LEFT, that counts inversions. */
    static long countInversions(int[] arr) {
        // TODO: modify merge() to count and return inversions
        return 0;
    }

    /** TODO: Merge sort in descending order */
    static void mergeSortDescending(int[] arr, int left, int right) {
        // TODO: same as merge sort but merge in reverse order
    }

    /** TODO: Merge multiple sorted arrays using repeated merging */
    static int[] mergeKSorted(int[][] arrays) {
        // TODO: merge arrays[0] and arrays[1], then merge result with arrays[2], etc.
        return new int[0];
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid-left+1, n2 = right-mid;
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left+i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid+1+j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static int[] mergeTwoArrays(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) result[k++] = (a[i]<=b[j]) ? a[i++] : b[j++];
        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];
        return result;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
