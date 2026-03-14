import java.util.*;

/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Hash Tables     ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("firstUnique(\"aabcbd\") = " + firstUnique("aabcbd"));
        String[] words = {"eat","tea","tan","ate","nat","bat"};
        System.out.println("groupAnagrams: " + groupAnagrams(words));
        System.out.println("subarrayCount([1,1,1], k=2) = " + subarrayCount(new int[]{1,1,1}, 2));
    }

    static char firstUnique(String s) {
        // Build frequency map
        LinkedHashMap<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        // Find first with count 1 (LinkedHashMap preserves insertion order)
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) return e.getKey();
        }
        return 0; // none found
    }

    static List<List<String>> groupAnagrams(String[] words) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String word : words) {
            // Sort characters to get the canonical anagram key
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(map.values());
    }

    static int subarrayCount(int[] arr, int k) {
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix has sum 0
        int sum = 0, count = 0;
        for (int num : arr) {
            sum += num;
            // If (sum - k) was seen before, those prefix sums create valid subarrays
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.put(sum, prefixCount.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}
