/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISE SOLUTIONS: Bubble Sort    ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Bubble Sort Exercise Solutions ===\n");
        int[] arr1 = {3,1,4,1,5,9,2,6};
        bubbleSortDescending(arr1);
        System.out.print("Descending: "); printArray(arr1);
        System.out.println("Swaps for [5,4,3,2,1]: " + countSwaps(new int[]{5,4,3,2,1}));
        System.out.println("Passes for sorted [1,2,3,4,5]: " + optimizedBubbleSort(new int[]{1,2,3,4,5}));
    }

    static void bubbleSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - 1 - i; j++)
                if (arr[j] < arr[j + 1]) { // swap if left is SMALLER
                    int t = arr[j]; arr[j] = arr[j+1]; arr[j+1] = t;
                }
    }

    static int countSwaps(int[] arr) {
        int n = arr.length, swaps = 0;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - 1 - i; j++)
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j]; arr[j] = arr[j+1]; arr[j+1] = t;
                    swaps++;
                }
        return swaps;
    }

    static int optimizedBubbleSort(int[] arr) {
        int n = arr.length, passes = 0;
        for (int i = 0; i < n - 1; i++) {
            passes++;
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++)
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j]; arr[j] = arr[j+1]; arr[j+1] = t;
                    swapped = true;
                }
            if (!swapped) break;
        }
        return passes;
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
