import java.util.Stack;

/**
 * ╔══════════════════════════════════════╗
 * ║   EXERCISE SOLUTIONS: Stacks        ║
 * ╚══════════════════════════════════════╝
 */
public class ExerciseSolution {

    public static void main(String[] args) {
        System.out.println("=== Stack Exercise Solutions ===\n");

        System.out.println("Exercise 1: Reverse a String");
        System.out.println("\"hello\" -> \"" + reverseString("hello") + "\"");
        System.out.println("\"Java\"  -> \"" + reverseString("Java") + "\"\n");

        System.out.println("Exercise 2: Balanced Brackets");
        System.out.println("\"([{}])\" -> " + isBalanced("([{}])"));
        System.out.println("\"([)]\"   -> " + isBalanced("([)]"));
        System.out.println("\"((\"     -> " + isBalanced("((") + "\n");

        System.out.println("Exercise 3: Postfix Evaluation");
        System.out.println("\"3 4 +\"                -> " + evalPostfix("3 4 +"));
        System.out.println("\"5 1 2 + 4 * + 3 -\"   -> " + evalPostfix("5 1 2 + 4 * + 3 -"));
        System.out.println("\"2 3 * 4 +\"            -> " + evalPostfix("2 3 * 4 +"));
    }

    // Exercise 1 Solution: Reverse a String
    // Push each char onto the stack, then pop them all back off.
    // Since stack is LIFO, popping reverses the order.
    static String reverseString(String str) {
        Stack<Character> stack = new Stack<>();
        // Push all characters
        for (char c : str.toCharArray()) {
            stack.push(c);
        }
        // Pop all characters - they come out in reverse order
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    // Exercise 2 Solution: Balanced Brackets
    // For every closing bracket, check that the top of the stack
    // is the corresponding opening bracket.
    static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c); // push opening brackets
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false; // no matching opener
                char top = stack.pop();
                // Check that the opener matches the closer
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty(); // if stack is empty, all brackets matched
    }

    // Exercise 3 Solution: Postfix (Reverse Polish Notation) Evaluation
    // Postfix eliminates the need for parentheses and operator precedence rules.
    // "5 1 2 + 4 * + 3 -" = 5 + ((1+2) * 4) - 3 = 5 + 12 - 3 = 14
    static int evalPostfix(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.split(" ");
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                // Pop operands in correct order: b was pushed after a
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                }
            } else {
                // It's a number — push it
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop(); // final answer
    }
}
