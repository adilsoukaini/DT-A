/**
 * ╔══════════════════════════════════════╗
 * ║ EXERCISE SOLUTIONS: Interpolation   ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        int[] uniform = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50};
        System.out.println("Search 25: " + interpolationSearch(uniform, 25));
        System.out.println("Search 50: " + interpolationSearch(uniform, 50));
        System.out.println("Search 7:  " + interpolationSearch(uniform, 7));
        System.out.println("Comparisons to find 35: " + countComparisons(uniform, 35));
        int[] exp = {1,2,4,8,16,32,64,128,256,512};
        System.out.println("Exponential search 64: " + interpolationSearch(exp, 64));
    }

    static int interpolationSearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) return arr[low] == target ? low : -1;
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            if (arr[pos] == target) return pos;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }

    static int countComparisons(int[] arr, int target) {
        int low = 0, high = arr.length - 1, count = 0;
        while (low <= high && target >= arr[low] && target <= arr[high]) {
            count++;
            if (low == high) return count;
            int pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            if (arr[pos] == target) return count;
            if (arr[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return count;
    }
}
