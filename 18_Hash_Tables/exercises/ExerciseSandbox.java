import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Hash Tables            ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Hash Table Exercises ===\n");

        System.out.println("Exercise 1: First non-repeating character");
        System.out.println("firstUnique(\"aabcbd\") = " + firstUnique("aabcbd") + " (expected: 'c')");
        System.out.println("firstUnique(\"aabb\")   = " + firstUnique("aabb")   + " (expected: no unique)");

        System.out.println("\nExercise 2: Group anagrams");
        String[] words = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> groups = groupAnagrams(words);
        System.out.println("Anagram groups: " + groups);
        System.out.println("Expected: [[eat,tea,ate], [tan,nat], [bat]] (order may vary)\n");

        System.out.println("Exercise 3: Subarray with sum equal to K");
        int[] arr = {1, 1, 1};
        System.out.println("subarrayCount([1,1,1], k=2) = " + subarrayCount(arr, 2) + " (expected: 2)");
    }

    /** TODO: Return the first character that appears exactly once, or 0 if none */
    static char firstUnique(String s) {
        // TODO: 1. Build frequency map
        //       2. Iterate through string again, return first with count==1
        return 0;
    }

    /** TODO: Group words that are anagrams of each other.
     *  Anagrams have the same characters in different order.
     *  Key insight: sort each word's characters -> anagrams have the same sorted form */
    static List<List<String>> groupAnagrams(String[] words) {
        // TODO: HashMap<String, List<String>> where key = sorted version of word
        return new ArrayList<>();
    }

    /** TODO: Count number of subarrays with sum equal to k.
     *  Use prefix sum + HashMap for O(n) solution.
     *  Key insight: if prefixSum[j] - prefixSum[i] == k, then subarray i+1..j has sum k */
    static int subarrayCount(int[] arr, int k) {
        // TODO: HashMap<Integer, Integer> prefixSumCount
        // prefixSumCount.put(0, 1) // empty prefix
        // For each element, check if (currentSum - k) is in the map
        return 0;
    }
}
