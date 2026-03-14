import java.util.ArrayList;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Dynamic Arrays         ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Dynamic Array Exercises ===\n");

        System.out.println("Exercise 1: Remove all duplicates");
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int v : new int[]{1,2,3,2,4,3,5,1}) list1.add(v);
        System.out.println("Before: " + list1);
        removeDuplicates(list1);
        System.out.println("After:  " + list1);
        System.out.println("Expected: [1, 2, 3, 4, 5]\n");

        System.out.println("Exercise 2: Rotate array right by k steps");
        ArrayList<Integer> list2 = new ArrayList<>();
        for (int v : new int[]{1,2,3,4,5}) list2.add(v);
        System.out.println("Before (k=2): " + list2);
        rotateRight(list2, 2);
        System.out.println("After:        " + list2);
        System.out.println("Expected: [4, 5, 1, 2, 3]\n");

        System.out.println("Exercise 3: Two Sum - find indices of two numbers that add to target");
        int[] arr = {2, 7, 11, 15};
        int[] indices = twoSum(arr, 9);
        System.out.println("twoSum([2,7,11,15], 9) = [" + indices[0] + ", " + indices[1] + "]");
        System.out.println("Expected: [0, 1]");
    }

    /** TODO: Remove duplicate values from list, preserving order of first occurrence */
    static void removeDuplicates(ArrayList<Integer> list) {
        // TODO: use a separate set to track seen values
        // iterate, if value already seen -> remove it (be careful with index!)
    }

    /** TODO: Rotate the list right by k positions */
    static void rotateRight(ArrayList<Integer> list, int k) {
        // TODO: k = k % list.size() (handle wrap-around)
        // Move last k elements to the front
        // Hint: remove last element and add to front, repeat k times
    }

    /** TODO: Return indices [i, j] such that arr[i] + arr[j] == target */
    static int[] twoSum(int[] arr, int target) {
        // TODO: brute force O(n^2): check every pair
        // for each i: for each j > i: if arr[i]+arr[j]==target, return [i,j]
        return new int[]{-1, -1};
    }
}
