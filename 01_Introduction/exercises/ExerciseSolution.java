/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Introduction  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Introduction Exercise Solutions ===\n");

        int[] arr = {64, 25, 12, 22, 11};
        System.out.println("Exercise 1:");
        System.out.println("Min: " + findMin(arr) + ", Max: " + findMax(arr));

        int[] arr2 = {1, 3, 2, 1, 4, 1, 2, 3};
        System.out.println("\nExercise 2:");
        System.out.println("Count of 1: " + countOccurrences(arr2, 1));
        System.out.println("Count of 2: " + countOccurrences(arr2, 2));

        int[] arr3 = {1, 2, 3, 4, 5};
        System.out.println("\nExercise 3:");
        System.out.print("Before: "); printArray(arr3);
        reverseInPlace(arr3);
        System.out.print("After:  "); printArray(arr3);
    }

    static int findMin(int[] arr) {
        int min = arr[0]; // assume first is smallest
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i]; // update if smaller found
        }
        return min;
    }

    static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }

    static int countOccurrences(int[] arr, int target) {
        int count = 0;
        for (int n : arr) {
            if (n == target) count++;
        }
        return count;
    }

    static void reverseInPlace(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            // swap arr[left] and arr[right]
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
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
