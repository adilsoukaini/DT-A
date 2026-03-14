/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Binary Search ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Binary Search Exercise Solutions ===\n");

        System.out.println("Exercise 1: First Occurrence");
        int[] dupes = {1, 2, 2, 2, 3, 4, 5};
        System.out.println("First occurrence of 2: index " + findFirst(dupes, 2));
        System.out.println("First occurrence of 1: index " + findFirst(dupes, 1));
        System.out.println();

        System.out.println("Exercise 2: Rotated Array Search");
        int[] rotated = {7, 9, 11, 13, 1, 3, 5};
        System.out.println("Search for 1: index " + searchRotated(rotated, 1));
        System.out.println("Search for 11: index " + searchRotated(rotated, 11));
        System.out.println("Search for 99: index " + searchRotated(rotated, 99));
        System.out.println();

        System.out.println("Exercise 3: Count Occurrences");
        int[] arr = {1, 2, 2, 2, 3, 4, 4, 5};
        System.out.println("Count of 2: " + countOccurrences(arr, 2));
        System.out.println("Count of 4: " + countOccurrences(arr, 4));
        System.out.println("Count of 6: " + countOccurrences(arr, 6));
    }

    // Find first occurrence: when we find target, save result and keep searching LEFT
    static int findFirst(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;      // record this as a potential answer
                right = mid - 1;  // but keep searching LEFT for an earlier one
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    // Find last occurrence: same idea but keep searching RIGHT
    static int findLast(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;     // record, but keep searching RIGHT
                left = mid + 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    // Search in rotated sorted array
    // Key insight: when you split a rotated array at mid, one half is always sorted normally.
    static int searchRotated(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;

            // Check if LEFT half is normally sorted
            if (arr[left] <= arr[mid]) {
                // Target in the left sorted range?
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1; // search left
                } else {
                    left = mid + 1;  // search right
                }
            } else {
                // RIGHT half is normally sorted
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;  // search right
                } else {
                    right = mid - 1; // search left
                }
            }
        }
        return -1;
    }

    // Count = lastIndex - firstIndex + 1 (or 0 if not found)
    static int countOccurrences(int[] arr, int target) {
        int first = findFirst(arr, target);
        if (first == -1) return 0;
        int last = findLast(arr, target);
        return last - first + 1;
    }
}
