/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Recursion               ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║            RECURSION                 ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        System.out.println("-- PART 1: Factorial (unwinding the call stack) --");
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("How it works:");
        System.out.println("  factorial(5)");
        System.out.println("  = 5 * factorial(4)");
        System.out.println("  = 5 * 4 * factorial(3)");
        System.out.println("  = 5 * 4 * 3 * factorial(2)");
        System.out.println("  = 5 * 4 * 3 * 2 * factorial(1)");
        System.out.println("  = 5 * 4 * 3 * 2 * 1 * factorial(0)");
        System.out.println("  = 5 * 4 * 3 * 2 * 1 * 1 = 120");

        System.out.println("\n-- PART 2: Power of 2 --");
        for (int i = 0; i <= 8; i++) {
            System.out.println("  2^" + i + " = " + power(2, i));
        }

        System.out.println("\n-- PART 3: Sum of digits --");
        System.out.println("sumDigits(1234) = " + sumDigits(1234) + " (1+2+3+4=10)");
        System.out.println("sumDigits(9999) = " + sumDigits(9999) + " (9+9+9+9=36)");

        System.out.println("\n-- PART 4: Reverse a String --");
        System.out.println("reverse(\"hello\") = " + reverseString("hello"));
        System.out.println("reverse(\"Java\")  = " + reverseString("Java"));

        System.out.println("\n-- PART 5: Recursive vs Iterative --");
        System.out.println("Factorial iterative(10) = " + factorialIterative(10));
        System.out.println("Factorial recursive(10) = " + factorial(10));
        System.out.println("Same result! Recursion uses the call stack; iteration uses a loop.");
    }

    static int factorial(int n) {
        if (n <= 0) return 1;
        return n * factorial(n - 1);
    }

    static int factorialIterative(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    // 2^exp = 2 * 2^(exp-1), base case: 2^0 = 1
    static long power(int base, int exp) {
        if (exp == 0) return 1;           // base case
        return base * power(base, exp - 1); // recursive case
    }

    // Sum digits of n: last digit + sumDigits(n/10)
    static int sumDigits(int n) {
        if (n < 10) return n;             // single digit
        return (n % 10) + sumDigits(n / 10);
    }

    // Reverse string: last char + reverse of rest
    static String reverseString(String s) {
        if (s.isEmpty()) return "";
        return s.charAt(s.length() - 1) + reverseString(s.substring(0, s.length() - 1));
    }
}
