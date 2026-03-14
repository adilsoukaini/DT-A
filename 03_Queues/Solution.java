import java.util.LinkedList;
import java.util.Queue;

/**
 * ╔══════════════════════════════════════╗
 * ║   SOLUTION: Queues                  ║
 * ║   Full implementation + explanation ║
 * ╚══════════════════════════════════════╝
 */
public class Solution {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        QUEUE DATA STRUCTURE          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        // === PART 1: Basic Queue Operations ===
        System.out.println("-- PART 1: Basic Operations --\n");

        Queue<String> queue = new LinkedList<>();

        // OFFER/ADD: Add to the BACK of the queue  O(1)
        System.out.println("Adding to queue: Alice, Bob, Charlie, Diana");
        queue.offer("Alice");   // Back
        queue.offer("Bob");
        queue.offer("Charlie");
        queue.offer("Diana");   // Back
        //  Queue looks like:
        //  FRONT -> [Alice][Bob][Charlie][Diana] <- BACK
        //           (exits here)     (enters here)
        System.out.println("Queue: " + queue);

        // PEEK: Look at front without removing  O(1)
        System.out.println("Peek (front): " + queue.peek() + "  <- queue unchanged");

        // POLL/REMOVE: Remove from FRONT  O(1)
        String served = queue.poll();
        System.out.println("\nServed (poll): " + served);
        System.out.println("Queue after serving Alice: " + queue);

        // === PART 2: Real-World Use - Printer Queue ===
        System.out.println("\n-- PART 2: Real-World Use -- Printer Queue --\n");
        printerQueueDemo();

        // === PART 3: Keyboard Buffer Simulation ===
        System.out.println("\n-- PART 3: Keyboard Buffer --\n");
        keyboardBufferDemo();
    }

    static void printerQueueDemo() {
        Queue<String> printJobs = new LinkedList<>();
        printJobs.offer("Document.pdf");
        printJobs.offer("Photo.jpg");
        printJobs.offer("Spreadsheet.xlsx");
        printJobs.offer("Resume.docx");

        System.out.println("Print queue: " + printJobs);
        System.out.println("\nPrinting in order:");
        while (!printJobs.isEmpty()) {
            System.out.println("  Printing: " + printJobs.poll());
        }
        System.out.println("All jobs done! Queue: " + printJobs);
    }

    static void keyboardBufferDemo() {
        // When you type fast, keystrokes go into a buffer queue
        Queue<Character> keyBuffer = new LinkedList<>();
        String typed = "Hello";
        System.out.println("User typed: \"" + typed + "\"");
        System.out.println("Each keystroke enters the buffer:");
        for (char c : typed.toCharArray()) {
            keyBuffer.offer(c);
            System.out.println("  Buffer: " + keyBuffer);
        }
        System.out.println("\nProcessing keystrokes (FIFO):");
        while (!keyBuffer.isEmpty()) {
            System.out.print(keyBuffer.poll());
        }
        System.out.println(" <- output");
    }
}
