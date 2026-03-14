/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Big-O Notation         ║
 * ║   Analyze and classify code!        ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Big-O Exercises ===\n");

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        int n = arr.length;

        System.out.println("Exercise 1: Classify the Big-O of each method below.");
        System.out.println("(Answer in comments next to each method)\n");

        // Run each and observe
        System.out.println("constantTime(arr): " + constantTime(arr));
        System.out.println("linearTime(arr):   " + linearTime(arr));
        System.out.println("quadraticTime(n):  " + quadraticTime(n));
        System.out.println("logarithmicTime(n):" + logarithmicTime(n));

        System.out.println("\nExercise 2: What is the Big-O of this combined code?");
        System.out.println("See comments inside twoLoops() below.\n");
        twoLoops(n);

        System.out.println("\nExercise 3: Implement two solutions, compare Big-O.");
        int[] sortedArr = {1,2,3,4,5,6,7,8,9,10};
        int target = 7;
        System.out.println("Linear search for " + target + ": index " + linearSearch(sortedArr, target));
        System.out.println("Binary search for " + target + ": index " + binarySearch(sortedArr, target));
        System.out.println("Linear is O(n), Binary is O(log n).");
    }

    // TODO: What is the Big-O of this? Write your answer in the comment.
    // Big-O: ???
    static int constantTime(int[] arr) {
        return arr[0]; // only one operation
    }

    // TODO: What is the Big-O of this? Write your answer in the comment.
    // Big-O: ???
    static int linearTime(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x;
        return sum;
    }

    // TODO: What is the Big-O of this? Write your answer in the comment.
    // Big-O: ???
    static int quadraticTime(int n) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }
        return count;
    }

    // TODO: What is the Big-O of this? Write your answer in the comment.
    // Big-O: ???
    static int logarithmicTime(int n) {
        int steps = 0;
        while (n > 1) { n /= 2; steps++; }
        return steps;
    }

    // TODO: What is the combined Big-O? (two sequential loops)
    // Big-O: ???
    static void twoLoops(int n) {
        // Loop 1: O(n)
        for (int i = 0; i < n; i++) { /* work */ }
        // Loop 2: O(n)
        for (int j = 0; j < n; j++) { /* work */ }
        // Combined: O(n) + O(n) = O(2n) = ??? (after simplification)
        System.out.println("  Two sequential O(n) loops = O(?) total");
    }

    // TODO Exercise 3: Implement linear search O(n)
    static int linearSearch(int[] arr, int target) {
        // TODO: scan every element
        return -1;
    }

    // TODO Exercise 3: Implement binary search O(log n)
    static int binarySearch(int[] arr, int target) {
        // TODO: halving approach on sorted array
        return -1;
    }
}
