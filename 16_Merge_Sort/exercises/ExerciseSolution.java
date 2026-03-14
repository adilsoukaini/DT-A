/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Merge Sort    ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("Inversions in [3,1,2]: " + countInversions(new int[]{3,1,2}));
        int[] arr2 = {5,2,8,1,9};
        mergeSortDescending(arr2, 0, arr2.length-1);
        System.out.print("Descending: "); printArray(arr2);
        int[] merged = mergeKSorted(new int[][]{{1,5,9},{2,6,10},{3,7,11}});
        System.out.print("K-merged: "); printArray(merged);
    }

    static long countInversions(int[] arr) {
        if (arr.length <= 1) return 0;
        int mid = arr.length / 2;
        int[] left = java.util.Arrays.copyOfRange(arr, 0, mid);
        int[] right = java.util.Arrays.copyOfRange(arr, mid, arr.length);
        long count = countInversions(left) + countInversions(right);
        // Merge and count cross-inversions
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
                count += (left.length - i); // all remaining left elements > right[j]
            }
        }
        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
        return count;
    }

    static void mergeSortDescending(int[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortDescending(arr, left, mid);
        mergeSortDescending(arr, mid+1, right);
        mergeDescending(arr, left, mid, right);
    }

    static void mergeDescending(int[] arr, int left, int mid, int right) {
        int n1 = mid-left+1, n2 = right-mid;
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left+i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid+1+j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) arr[k++] = (L[i] >= R[j]) ? L[i++] : R[j++]; // >= for descending
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static int[] mergeKSorted(int[][] arrays) {
        int[] result = arrays[0];
        for (int i = 1; i < arrays.length; i++) {
            result = mergeTwoArrays(result, arrays[i]);
        }
        return result;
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
