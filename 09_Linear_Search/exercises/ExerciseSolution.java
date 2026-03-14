/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISE SOLUTIONS: Linear Search  ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Linear Search Exercise Solutions ===\n");
        int[] arr = {3, 9, 1, 7, 5, 8, 2};
        int[] r = findMaxWithIndex(arr);
        System.out.println("Max=" + r[0] + " at index " + r[1]);
        System.out.println("Count of 1: " + countOccurrences(new int[]{1,2,1,3,1,4,1}, 1));
        System.out.println("First even: " + findFirstEven(new int[]{10,23,5,17,8,42,3}));
        System.out.println("First > 20: " + findFirstGreaterThan(new int[]{10,23,5,17,8,42,3}, 20));
    }

    static int[] findMaxWithIndex(int[] arr) {
        int maxVal = arr[0], maxIdx = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxVal) { maxVal = arr[i]; maxIdx = i; }
        }
        return new int[]{maxVal, maxIdx};
    }

    static int countOccurrences(int[] arr, int target) {
        int count = 0;
        for (int x : arr) if (x == target) count++;
        return count;
    }

    static int findFirstEven(int[] arr) {
        for (int x : arr) if (x % 2 == 0) return x;
        return -1;
    }

    static int findFirstGreaterThan(int[] arr, int threshold) {
        for (int x : arr) if (x > threshold) return x;
        return -1;
    }
}
