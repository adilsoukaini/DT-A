/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Insertion Sort  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        int[] arr1 = {3,1,4,1,5,9};
        insertionSortDescending(arr1);
        System.out.print("Descending: "); printArray(arr1);

        String[] words = {"banana","apple","cherry","date"};
        insertionSortStrings(words);
        System.out.print("Strings: "); printStringArray(words);

        int[] arr3 = {5,2,4,6,1,3};
        binaryInsertionSort(arr3);
        System.out.print("Binary insertion: "); printArray(arr3);
    }

    static void insertionSortDescending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i], j = i - 1;
            while (j >= 0 && arr[j] < key) { arr[j+1] = arr[j]; j--; }
            arr[j+1] = key;
        }
    }

    static void insertionSortStrings(String[] arr) {
        for (int i = 1; i < arr.length; i++) {
            String key = arr[i]; int j = i - 1;
            while (j >= 0 && arr[j].compareTo(key) > 0) { arr[j+1] = arr[j]; j--; }
            arr[j+1] = key;
        }
    }

    static void binaryInsertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            // Binary search for insertion position in arr[0..i-1]
            int lo = 0, hi = i;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (arr[mid] <= key) lo = mid + 1;
                else hi = mid;
            }
            // lo is now the insertion position; shift elements right
            for (int j = i; j > lo; j--) arr[j] = arr[j-1];
            arr[lo] = key;
        }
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
