/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Insertion Sort          ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           INSERTION SORT             ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        System.out.println("-- PART 1: Step-by-step --");
        insertionSortWithSteps(new int[]{5, 2, 4, 6, 1, 3});

        System.out.println("\n-- PART 2: Best case (nearly sorted) --");
        int[] nearly = {1, 2, 3, 5, 4, 6};
        System.out.print("Before: "); printArray(nearly);
        int shifts = countShifts(nearly);
        System.out.print("After:  "); printArray(nearly);
        System.out.println("Shifts: " + shifts + " (very few for nearly-sorted!)");

        System.out.println("\n-- PART 3: Worst case (reverse sorted) --");
        int[] reversed = {6, 5, 4, 3, 2, 1};
        System.out.print("Before: "); printArray(reversed);
        int shifts2 = countShifts(reversed);
        System.out.print("After:  "); printArray(reversed);
        System.out.println("Shifts: " + shifts2 + " (maximum for n=6: n*(n-1)/2 = 15)");
    }

    static void insertionSortWithSteps(int[] arr) {
        System.out.print("Start:  "); printArray(arr);
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            System.out.print("Insert " + key + " at idx " + (j+1) + ": "); printArray(arr);
        }
    }

    static int countShifts(int[] arr) {
        int shifts = 0;
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i], j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j]; j--; shifts++;
            }
            arr[j + 1] = key;
        }
        return shifts;
    }

    static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i<arr.length-1) System.out.print(", "); }
        System.out.println("]");
    }
}
