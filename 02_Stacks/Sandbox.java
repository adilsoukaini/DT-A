import java.util.Stack;

/**
 * ╔══════════════════════════════════════╗
 * ║   SANDBOX: Stacks                   ║
 * ║   This is YOUR playground!          ║
 * ║   Run this file and experiment.     ║
 * ╚══════════════════════════════════════╝
 *
 * A Stack is LIFO - Last In, First Out
 * Like a stack of plates: you add/remove from the TOP.
 */
public class Sandbox {

    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        // --- Pre-loaded demo ---
        System.out.println("=== Stack Sandbox ===\n");

        // Pushing items onto the stack
        stack.push("First plate");
        stack.push("Second plate");
        stack.push("Third plate");

        System.out.println("Stack after pushing 3 items: " + stack);
        System.out.println("Top of stack (peek): " + stack.peek());

        System.out.println("\n--- Your turn! Try the TODOs below ---\n");

        // TODO 1: Push your own item onto the stack
        // stack.push("your item here");

        // TODO 2: Pop an item off and print it
        // String removed = stack.pop();
        // System.out.println("Popped: " + removed);

        // TODO 3: Check if the stack is empty
        // System.out.println("Is empty? " + stack.isEmpty());

        // TODO 4: Try using a stack to reverse a word
        // Hint: push each character, then pop them all
        String word = "HELLO";
        Stack<Character> charStack = new Stack<>();
        // Your code here...
        System.out.println("Word to reverse: " + word + " (see TODO 4)");

        System.out.println("\nCurrent stack state: " + stack);
    }
}
