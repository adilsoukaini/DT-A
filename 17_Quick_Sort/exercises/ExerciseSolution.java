import java.util.Random;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Quick Sort    ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    static Random rand = new Random(42);

    public static void main(String[] args) {
        int[] arr1 = {7,10,4,3,20,15};
        System.out.println("3rd smallest: " + quickSelect(arr1.clone(), 0, arr1.length-1, 3));

        int[] arr2 = {2,0,2,1,1,0};
        threeWayPartition(arr2);
        System.out.print("Three-way: "); printArray(arr2);

        int[] arr3 = {64,25,12,22,11};
        quickSort(arr3, 0, arr3.length-1);
        System.out.print("Sorted: "); printArray(arr3);
    }

    // QuickSelect: average O(n), only recurse into the side containing k
    static int quickSelect(int[] arr, int low, int high, int k) {
        if (low == high) return arr[low];
        int pi = partition(arr, low, high);
        if (pi == k - 1) return arr[pi];       // found it!
        if (k - 1 < pi) return quickSelect(arr, low, pi - 1, k);  // look left
        return quickSelect(arr, pi + 1, high, k); // look right
    }

    // Dutch National Flag: single pass O(n), three pointers
    static void threeWayPartition(int[] arr) {
        int lo = 0, mid = 0, hi = arr.length - 1;
        while (mid <= hi) {
            if (arr[mid] == 0) {
                int t = arr[lo]; arr[lo] = arr[mid]; arr[mid] = t;
                lo++; mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int t = arr[mid]; arr[mid] = arr[hi]; arr[hi] = t;
                hi--; // don't increment mid, need to check swapped value
            }
        }
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Randomize pivot to avoid worst case on sorted input
            int ri = low + rand.nextInt(high - low + 1);
            int t = arr[ri]; arr[ri] = arr[high]; arr[high] = t;
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++)
            if (arr[j] < pivot) { i++; int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
        int t = arr[i+1]; arr[i+1] = arr[high]; arr[high] = t;
        return i + 1;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
