import java.util.Stack;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISES: Stacks                 ║
 * ║   Complete the TODOs below!         ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSandbox {

    public static void main(String[] args) {
        System.out.println("=== Stack Exercises ===\n");

        // Exercise 1: Reverse a String using a Stack
        System.out.println("Exercise 1: Reverse a String");
        System.out.println("Input: \"hello\"");
        System.out.println("Output: " + reverseString("hello"));
        System.out.println("Expected: \"olleh\"\n");

        // Exercise 2: Check balanced brackets
        System.out.println("Exercise 2: Balanced Brackets");
        System.out.println("\"([{}])\" -> " + isBalanced("([{}])") + " (expected: true)");
        System.out.println("\"([)]\"   -> " + isBalanced("([)]")   + " (expected: false)");
        System.out.println("\"((\"     -> " + isBalanced("((")     + " (expected: false)\n");

        // Exercise 3: Evaluate postfix expression
        System.out.println("Exercise 3: Postfix Evaluation");
        System.out.println("\"3 4 +\"     -> " + evalPostfix("3 4 +")     + " (expected: 7)");
        System.out.println("\"5 1 2 + 4 * + 3 -\" -> " + evalPostfix("5 1 2 + 4 * + 3 -") + " (expected: 14)");
    }

    /**
     * TODO Exercise 1: Reverse a string using a Stack.
     * Push each character, then pop them all into a new string.
     * @param str the input string
     * @return the reversed string
     */
    static String reverseString(String str) {
        // TODO: implement this
        // 1. Create a Stack<Character>
        // 2. Push each character of str onto the stack
        // 3. Pop each character and append to a StringBuilder
        // 4. Return the result
        return ""; // replace this
    }

    /**
     * TODO Exercise 2: Check if brackets are balanced.
     * Opening brackets push onto stack.
     * Closing brackets must match the top of the stack.
     * @param s the string to check (may contain {, }, (, ), [, ])
     * @return true if all brackets are properly matched and nested
     */
    static boolean isBalanced(String s) {
        // TODO: implement this
        // 1. Create a Stack<Character>
        // 2. Loop through each character
        //    - If it's an opening bracket, push it
        //    - If it's a closing bracket, check if top matches
        // 3. Return true only if stack is empty at the end
        return false; // replace this
    }

    /**
     * TODO Exercise 3: Evaluate a postfix expression.
     * In postfix: "3 4 +" means 3 + 4 = 7
     * Algorithm: when you see a number, push it.
     *            when you see an operator, pop two numbers, apply, push result.
     * @param expression space-separated postfix expression
     * @return the integer result
     */
    static int evalPostfix(String expression) {
        // TODO: implement this
        // 1. Split expression by spaces
        // 2. For each token:
        //    - If it's a number, push Integer.parseInt(token)
        //    - If it's "+", "-", "*", or "/", pop b then a, push (a op b)
        // 3. Return stack.pop() as the final answer
        return 0; // replace this
    }
}
