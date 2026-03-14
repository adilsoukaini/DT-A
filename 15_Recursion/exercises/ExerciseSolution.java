/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Recursion     ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("power(2,10) = " + power(2, 10));
        System.out.println("power(3,4)  = " + power(3, 4));
        System.out.print("countDownUp(3): ");
        countDownUp(3);
        System.out.println();
        System.out.println("isPalindrome(racecar) = " + isPalindrome("racecar"));
        System.out.println("isPalindrome(hello)   = " + isPalindrome("hello"));
    }

    static long power(int base, int exp) {
        if (exp == 0) return 1;           // base case: anything^0 = 1
        return base * power(base, exp - 1); // recursive: base * base^(exp-1)
    }

    static void countDownUp(int n) {
        System.out.print(n + " ");
        if (n == 0) { System.out.print("GO! "); return; } // base case
        countDownUp(n - 1);  // recurse down
        System.out.print(n + " "); // print again on way back up
    }

    // First char must equal last char, AND the substring between them is also a palindrome
    static boolean isPalindrome(String s) {
        if (s.length() <= 1) return true; // base case: 0 or 1 char
        if (s.charAt(0) != s.charAt(s.length() - 1)) return false;
        return isPalindrome(s.substring(1, s.length() - 1)); // check middle
    }
}
