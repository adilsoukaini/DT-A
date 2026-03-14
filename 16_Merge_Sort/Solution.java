/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Merge Sort              ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            MERGE SORT                ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("-- PART 1: Step-by-step split & merge --");
        System.out.println("Array: [38, 27, 43, 3, 9, 82, 10]");
        System.out.println("Split -> [38,27,43,3] and [9,82,10]");
        System.out.println("Split -> [38,27] [43,3] [9,82] [10]");
        System.out.println("Split -> [38][27] [43][3] [9][82] [10]");
        System.out.println("Merge -> [27,38] [3,43] [9,82] [10]");
        System.out.println("Merge -> [3,27,38,43] [9,10,82]");
        System.out.println("Merge -> [3,9,10,27,38,43,82]");
        mergeSortWithSteps(arr, 0, arr.length - 1, 0);
        System.out.print("Final: "); printArray(arr);

        System.out.println("\n-- PART 2: Merge two sorted arrays --");
        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6, 8};
        int[] merged = mergeTwoSorted(a, b);
        System.out.print("Merge [1,3,5,7] and [2,4,6,8]: "); printArray(merged);
    }

    static void mergeSortWithSteps(int[] arr, int left, int right, int depth) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSortWithSteps(arr, left, mid, depth + 1);
        mergeSortWithSteps(arr, mid + 1, right, depth + 1);
        merge(arr, left, mid, right);
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1, n2 = right - mid;
        int[] L = new int[n1], R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static int[] mergeTwoSorted(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            result[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
        }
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
