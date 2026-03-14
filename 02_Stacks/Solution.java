import java.util.Stack;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Stacks                  ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         STACK DATA STRUCTURE         ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // === PART 1: Basic Stack Operations ===
        System.out.println("-- PART 1: Basic Operations --\n");

        Stack<Integer> stack = new Stack<>();

        // PUSH: Add to the top of the stack  O(1)
        System.out.println("Pushing: 10, 20, 30, 40");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        //  Stack looks like:
        //  [40] <- TOP
        //  [30]
        //  [20]
        //  [10] <- BOTTOM
        System.out.println("Stack: " + stack);

        // PEEK: Look at top without removing  O(1)
        System.out.println("Peek (top item): " + stack.peek() + "  <- stack unchanged");
        System.out.println("Stack still: " + stack);

        // POP: Remove from the top  O(1)
        int popped = stack.pop();
        System.out.println("\nPopped: " + popped);
        System.out.println("Stack after pop: " + stack);

        // SIZE and EMPTY check
        System.out.println("Size: " + stack.size());
        System.out.println("Is empty? " + stack.isEmpty());

        // === PART 2: Real-World Use Case - Undo Feature ===
        System.out.println("\n-- PART 2: Real-World Use -- Undo Feature --\n");
        undoDemo();

        // === PART 3: Real-World Use Case - Balanced Brackets ===
        System.out.println("\n-- PART 3: Real-World Use -- Balanced Brackets --\n");
        System.out.println("\"({[]})\" balanced? -> " + isBalanced("({[]})"));
        System.out.println("\"({[})\"  balanced? -> " + isBalanced("({[})"));
        System.out.println("\"((()))\" balanced? -> " + isBalanced("((()))"));
    }

    // -- Undo Demo --
    // Every action gets pushed. Ctrl+Z = pop the last action.
    static void undoDemo() {
        Stack<String> history = new Stack<>();

        // User performs actions
        performAction(history, "Typed 'Hello'");
        performAction(history, "Bold text");
        performAction(history, "Changed font to Arial");
        performAction(history, "Increased size to 14");

        System.out.println("Action history (bottom to top): " + history);

        // User presses Ctrl+Z three times
        System.out.println("\nUndo! <- " + history.pop());
        System.out.println("Undo! <- " + history.pop());
        System.out.println("Undo! <- " + history.pop());
        System.out.println("Remaining history: " + history);
    }

    static void performAction(Stack<String> history, String action) {
        history.push(action);
        System.out.println("  Performed: " + action);
    }

    // -- Balanced Brackets --
    // Classic stack problem: check if brackets are properly nested
    static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            // Push opening brackets
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            // For closing brackets, check if top matches
            else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty(); // Must be empty at end
    }
}
