/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Recursion                ║
 * ║   This is YOUR playground!          ║
 * ╚══════════════════════════════════════╝
 *
 * Recursion: a function that calls ITSELF.
 * Every recursive function needs:
 *   1. BASE CASE    - when to stop
 *   2. RECURSIVE CASE - the call to itself with smaller input
 *
 * Without a base case -> StackOverflowError!
 */
public class Sandbox {

    public static void main(String[] args) {
        System.out.println("=== Recursion Sandbox ===\n");

        // Classic example: Factorial
        // 5! = 5 * 4 * 3 * 2 * 1 = 120
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("factorial(0) = " + factorial(0));

        // Fibonacci
        System.out.println("\nfibonacci(6) = " + fibonacci(6)); // 0,1,1,2,3,5,8 -> index 6 = 8

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Try countdown recursion
        // countdown(5);

        // TODO 2: What happens with factorial(-1)? (Dangerous! Comment out after trying)
        // System.out.println(factorial(-1)); // WARNING: infinite recursion -> StackOverflow

        // TODO 3: Implement power(base, exp) recursively
        // power(2, 10) should return 1024
    }

    // FACTORIAL: n! = n * (n-1)!
    // Base case: 0! = 1
    static int factorial(int n) {
        if (n <= 0) return 1;      // BASE CASE
        return n * factorial(n-1); // RECURSIVE CASE
    }

    // FIBONACCI: fib(n) = fib(n-1) + fib(n-2)
    // Base cases: fib(0) = 0, fib(1) = 1
    static int fibonacci(int n) {
        if (n <= 0) return 0;        // BASE CASE
        if (n == 1) return 1;        // BASE CASE
        return fibonacci(n-1) + fibonacci(n-2); // RECURSIVE CASE
    }

    // TODO: implement countdown(int n) - prints n, n-1, ... 1, "Go!"
    static void countdown(int n) {
        // Your code here
    }
}
