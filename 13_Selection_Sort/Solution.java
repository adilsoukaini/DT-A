/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Selection Sort          ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           SELECTION SORT             ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        int[] arr = {64, 25, 12, 22, 11};
        System.out.println("-- Step-by-step --");
        selectionSortWithSteps(arr.clone());

        System.out.println("\n-- Comparisons: always O(n^2) --");
        System.out.println("For n=5: " + selectionSortCountComparisons(new int[]{5,4,3,2,1}) + " comparisons");
        System.out.println("For n=5 sorted: " + selectionSortCountComparisons(new int[]{1,2,3,4,5}) + " comparisons");
        System.out.println("(Same! Unlike bubble sort, no early exit possible.)");
    }

    static void selectionSortWithSteps(int[] arr) {
        int n = arr.length;
        System.out.print("Start:  "); printArray(arr);
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            System.out.println("Pass " + (i+1) + ": min=" + arr[minIdx] + " at idx=" + minIdx + ", swap with idx=" + i);
            int temp = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = temp;
            System.out.print("  Result: "); printArray(arr);
        }
    }

    static int selectionSortCountComparisons(int[] arr) {
        int n = arr.length, comparisons = 0;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = temp;
        }
        return comparisons;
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
