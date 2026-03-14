/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Selection Sort  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        int[] arr1 = {3,1,4,1,5,9,2,6};
        selectionSortDescending(arr1);
        System.out.print("Descending: "); printArray(arr1);

        String[] words = {"banana","fig","apple","kiwi","date"};
        selectionSortByLength(words);
        System.out.print("By length:  "); printStringArray(words);

        System.out.println("Swaps for [5,4,3,2,1]: " + countSwaps(new int[]{5,4,3,2,1}));
    }

    static void selectionSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++)
                if (arr[j] > arr[maxIdx]) maxIdx = j;
            int t = arr[maxIdx]; arr[maxIdx] = arr[i]; arr[i] = t;
        }
    }

    static void selectionSortByLength(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++)
                if (arr[j].length() < arr[minIdx].length()) minIdx = j;
            String t = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = t;
        }
    }

    static int countSwaps(int[] arr) {
        int n = arr.length, swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++)
                if (arr[j] < arr[minIdx]) minIdx = j;
            if (minIdx != i) {
                int t = arr[minIdx]; arr[minIdx] = arr[i]; arr[i] = t;
                swaps++;
            }
        }
        return swaps;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
    static void printStringArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
