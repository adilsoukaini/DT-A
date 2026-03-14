/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Introduction to DSA      ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Welcome to Data Structures and Algorithms!
 *
 * A DATA STRUCTURE is a way to organize data.
 * An ALGORITHM is a step-by-step procedure to solve a problem.
 *
 * Together they are the foundation of ALL software.
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Welcome to Data Structures & Algorithms ===\n");

        // Pre-loaded: a simple array (the most basic data structure)
        int[] numbers = {5, 2, 8, 1, 9, 3};
        System.out.println("An array of numbers:");
        printArray(numbers);

        // A simple algorithm: find the maximum
        int max = findMax(numbers);
        System.out.println("Maximum value: " + max);

        // A simple algorithm: sum all elements
        int sum = sum(numbers);
        System.out.println("Sum of all: " + sum);

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Create your own array and find its minimum
        // int[] myArray = {10, 4, 7, 2, 15};
        // int min = findMin(myArray);
        // System.out.println("Min: " + min);

        // TODO 2: Count how many elements are greater than 5
        // int count = 0;
        // for (int n : numbers) if (n > 5) count++;
        // System.out.println("Count > 5: " + count);

        // TODO 3: Reverse the array manually
        // (without using any library methods)

        System.out.println("\nThis course covers:");
        String[] topics = {
            "Stacks & Queues", "Linked Lists", "Big-O Notation",
            "Searching Algorithms", "Sorting Algorithms",
            "Recursion", "Hash Tables", "Graphs", "Trees"
        };
        for (int i = 0; i < topics.length; i++) {
            System.out.println("  " + (i+1) + ". " + topics[i]);
        }
    }

    static int findMax(int[] arr) {
        int max = arr[0];
        for (int n : arr) if (n > max) max = n;
        return max;
    }

    static int sum(int[] arr) {
        int total = 0;
        for (int n : arr) total += n;
        return total;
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
