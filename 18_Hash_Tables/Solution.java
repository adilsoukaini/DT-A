import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Hash Tables             ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           HASH TABLES                ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        System.out.println("-- PART 1: HashMap basics --");
        basicHashMapDemo();

        System.out.println("\n-- PART 2: Frequency counter (classic use case) --");
        frequencyCounter("hello world");

        System.out.println("\n-- PART 3: Two Sum using HashMap (O(n)) --");
        int[] arr = {2, 7, 11, 15, 1, 8};
        int target = 9;
        int[] result = twoSum(arr, target);
        System.out.println("twoSum([2,7,11,15,1,8], 9) = [" + result[0] + ", " + result[1] + "]");

        System.out.println("\n-- PART 4: Detect duplicates using HashSet --");
        int[] nums = {1, 2, 3, 1, 5, 6};
        System.out.println("hasDuplicate([1,2,3,1,5,6]) = " + hasDuplicate(nums));
        System.out.println("hasDuplicate([1,2,3,4,5,6]) = " + hasDuplicate(new int[]{1,2,3,4,5,6}));

        System.out.println("\n-- PART 5: How hashing works internally --");
        System.out.println("hash(\"Alice\")   = " + Math.abs("Alice".hashCode() % 16));
        System.out.println("hash(\"Bob\")     = " + Math.abs("Bob".hashCode() % 16));
        System.out.println("hash(\"Charlie\") = " + Math.abs("Charlie".hashCode() % 16));
        System.out.println("(Keys mapped to indices 0-15 in the internal array)");
    }

    static void basicHashMapDemo() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 3);
        map.put("banana", 1);
        map.put("cherry", 5);
        System.out.println("Map: " + map);
        System.out.println("get(apple) = " + map.get("apple") + "  -- O(1)");
        System.out.println("getOrDefault(mango, 0) = " + map.getOrDefault("mango", 0));
        map.put("apple", map.get("apple") + 2); // increment
        System.out.println("After incrementing apple: " + map.get("apple"));
        System.out.println("Remove banana: " + map.remove("banana"));
        System.out.println("Size: " + map.size());
    }

    static void frequencyCounter(String text) {
        HashMap<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        System.out.println("Character frequencies in \"" + text + "\":");
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getKey() != ' ')
                System.out.println("  '" + e.getKey() + "' : " + e.getValue());
        }
    }

    static int[] twoSum(int[] arr, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>(); // value -> index
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }

    static boolean hasDuplicate(int[] arr) {
        HashSet<Integer> seen = new HashSet<>();
        for (int n : arr) {
            if (!seen.add(n)) return true; // add() returns false if already present
        }
        return false;
    }
}
