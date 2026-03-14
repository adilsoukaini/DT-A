import java.util.ArrayList;
import java.util.HashSet;

/**
 * ╔══════════════════════════════════════╗
 * ║  EXERCISE SOLUTIONS: Dynamic Arrays ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Dynamic Array Exercise Solutions ===\n");

        ArrayList<Integer> list1 = new ArrayList<>();
        for (int v : new int[]{1,2,3,2,4,3,5,1}) list1.add(v);
        removeDuplicates(list1);
        System.out.println("Exercise 1: " + list1);

        ArrayList<Integer> list2 = new ArrayList<>();
        for (int v : new int[]{1,2,3,4,5}) list2.add(v);
        rotateRight(list2, 2);
        System.out.println("Exercise 2: " + list2);

        int[] res = twoSum(new int[]{2,7,11,15}, 9);
        System.out.println("Exercise 3: [" + res[0] + ", " + res[1] + "]");
    }

    static void removeDuplicates(ArrayList<Integer> list) {
        HashSet<Integer> seen = new HashSet<>();
        int i = 0;
        while (i < list.size()) {
            if (seen.contains(list.get(i))) {
                list.remove(i); // don't increment i after removal
            } else {
                seen.add(list.get(i));
                i++;
            }
        }
    }

    static void rotateRight(ArrayList<Integer> list, int k) {
        int n = list.size();
        k = k % n; // handle k >= n
        for (int i = 0; i < k; i++) {
            // Remove last element and insert at front
            int last = list.remove(list.size() - 1);
            list.add(0, last);
        }
    }

    static int[] twoSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
