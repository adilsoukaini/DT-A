/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Recursion              ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Recursion Exercises ===\n");

        System.out.println("Exercise 1: Power");
        System.out.println("power(2, 10) = " + power(2, 10) + " (expected: 1024)");
        System.out.println("power(3, 4)  = " + power(3, 4)  + " (expected: 81)\n");

        System.out.println("Exercise 2: Count down then up");
        countDownUp(3);
        System.out.println("(Expected: 3 2 1 GO! 1 2 3)\n");

        System.out.println("Exercise 3: Check palindrome recursively");
        System.out.println("isPalindrome(\"racecar\") = " + isPalindrome("racecar") + " (expected: true)");
        System.out.println("isPalindrome(\"hello\")   = " + isPalindrome("hello")   + " (expected: false)");
        System.out.println("isPalindrome(\"a\")       = " + isPalindrome("a")       + " (expected: true)");
    }

    /** TODO: Compute base^exp recursively. Base case: exp==0 returns 1 */
    static long power(int base, int exp) {
        // TODO: base case: exp==0 -> return 1
        //       recursive: base * power(base, exp-1)
        return 0;
    }

    /** TODO: Print n, n-1, ..., 1, "GO!", 1, 2, ..., n */
    static void countDownUp(int n) {
        // TODO: print n, recurse with n-1, then print n again
        // base case: n==0 -> print "GO!"
    }

    /** TODO: Check if a string is a palindrome recursively.
     *  A palindrome reads the same forwards and backwards.
     *  Base case: length 0 or 1 -> true
     *  Recursive: first char == last char, AND middle is also palindrome
     */
    static boolean isPalindrome(String s) {
        // TODO: implement
        return false;
    }
}
