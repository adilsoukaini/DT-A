# Calculate Execution Time

## Why Measure Execution Time?

Big-O notation tells you how an algorithm GROWS. But measuring actual time:
- **Verifies** your Big-O analysis with real numbers
- **Compares** two implementations to see which is faster in practice
- **Exposes** constant factors that Big-O hides (O(n) with a huge constant can be slower than O(n^2) for small n)
- **Guides decisions** about which algorithm to use for your actual data size

```
Big-O says:      "Merge Sort is faster than Bubble Sort for large n"
Measurement says: "For n=10,000 on my machine, Bubble Sort took 180ms
                   and Merge Sort took 2ms. That is 90x faster."
```

---

## How to Measure Time in Java

```java
// Method 1: System.nanoTime()  <-- RECOMMENDED
// High precision (nanoseconds), not affected by system clock changes.

long start = System.nanoTime();

// ---- Your code goes here ----
bubbleSort(array);
// ---- End of code to measure ----

long end = System.nanoTime();
long elapsedNs = end - start;

System.out.println("Time: " + elapsedNs + " nanoseconds");
System.out.println("Time: " + elapsedNs / 1_000 + " microseconds");
System.out.println("Time: " + elapsedNs / 1_000_000 + " milliseconds");
System.out.println("Time: " + elapsedNs / 1_000_000_000.0 + " seconds");


// Method 2: System.currentTimeMillis()  <-- less precise
// Good for operations taking > 100ms. Can have 10-15ms resolution.

long startMs = System.currentTimeMillis();
// ... code ...
long elapsedMs = System.currentTimeMillis() - startMs;
System.out.println(elapsedMs + " ms");
```

---

## A Complete Benchmarking Example

```java
import java.util.Arrays;
import java.util.Random;

public class BenchmarkSorts {

    public static void main(String[] args) {
        int n = 10_000;
        int[] original = generateRandom(n);

        // Warm up the JVM first (see pitfalls section)
        bubbleSort(Arrays.copyOf(original, n));

        // --- Benchmark Bubble Sort ---
        int[] arr1 = Arrays.copyOf(original, n);
        long start = System.nanoTime();
        bubbleSort(arr1);
        long bubbleTime = System.nanoTime() - start;

        // --- Benchmark Merge Sort ---
        int[] arr2 = Arrays.copyOf(original, n);
        start = System.nanoTime();
        mergeSort(arr2, 0, arr2.length - 1);
        long mergeTime = System.nanoTime() - start;

        // --- Print results ---
        System.out.printf("n = %,d%n", n);
        System.out.printf("Bubble Sort:  %,d ms%n", bubbleTime / 1_000_000);
        System.out.printf("Merge Sort:   %,d ms%n", mergeTime  / 1_000_000);
        System.out.printf("Speedup: %.0fx%n", (double) bubbleTime / mergeTime);
    }

    static int[] generateRandom(int n) {
        int[] arr = new int[n];
        Random rand = new Random(42);  // fixed seed for reproducibility
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt(n);
        return arr;
    }
}
```

---

## Pitfalls to Avoid

```
+--------------------------------------------------------+
|  PITFALL 1: JVM Warmup                                 |
|                                                        |
|  The Java Virtual Machine (JVM) starts interpreting    |
|  bytecode, then after a while it "JIT compiles" the    |
|  hot code into native machine code — which is MUCH     |
|  faster.                                               |
|                                                        |
|  Without warmup:  run 1 might take 200ms              |
|  After warmup:    runs 3-5+ might take 20ms            |
|                                                        |
|  Fix: Run the code 3-5 times BEFORE measuring.         |
|       Discard the first 1-2 results.                   |
+--------------------------------------------------------+

+--------------------------------------------------------+
|  PITFALL 2: Garbage Collection (GC)                    |
|                                                        |
|  Java's GC can pause your program at any time to free  |
|  memory. This pause can add hundreds of milliseconds   |
|  to your measurement unpredictably.                    |
|                                                        |
|  Fix: Run multiple trials (5-10+), take the MEDIAN     |
|       not the minimum (min might miss GC pauses) and   |
|       not the maximum (might have been unlucky).        |
+--------------------------------------------------------+

+--------------------------------------------------------+
|  PITFALL 3: Input Too Small                            |
|                                                        |
|  For tiny n (e.g., n=10), all algorithms are so fast   |
|  that the JVM overhead (method calls, etc.) dominates. |
|  You will not see any meaningful difference.           |
|                                                        |
|  Fix: Use inputs large enough that the algorithm cost  |
|       is clearly visible. Start at n=1,000, then try   |
|       n=10,000 and n=100,000.                          |
+--------------------------------------------------------+

+--------------------------------------------------------+
|  PITFALL 4: Measuring the Wrong Thing                  |
|                                                        |
|  Common mistake: accidentally including data           |
|  generation time in your measurement.                  |
|                                                        |
|  Wrong:                                                |
|    long start = System.nanoTime();                     |
|    int[] arr = generateData(n);   // <- not part of algo|
|    sort(arr);                                          |
|    long end = System.nanoTime();                       |
|                                                        |
|  Right:                                                |
|    int[] arr = generateData(n);   // outside timing    |
|    long start = System.nanoTime();                     |
|    sort(arr);                     // only this!        |
|    long end = System.nanoTime();                       |
+--------------------------------------------------------+
```

---

## Expected Results: Sorting Algorithms

```
Sorting n randomly ordered integers.
Results are approximate (vary by machine, JVM, and data).

+----------------+----------+-----------+-----------+-----------+
| Algorithm      | Big-O    | n=1,000   | n=10,000  | n=100,000 |
+----------------+----------+-----------+-----------+-----------+
| Bubble Sort    | O(n^2)   | ~1 ms     | ~180 ms   | ~18,000 ms|
| Selection Sort | O(n^2)   | ~1 ms     | ~100 ms   | ~10,000 ms|
| Insertion Sort | O(n^2)   | ~0.5 ms   | ~50 ms    | ~5,000 ms |
| Merge Sort     | O(n logn)| ~0.1 ms   | ~2 ms     | ~20 ms    |
| Arrays.sort()  | O(n logn)| ~0.05 ms  | ~1 ms     | ~10 ms    |
+----------------+----------+-----------+-----------+-----------+

Growth observation:
  When n goes from 10,000 to 100,000 (10x more data):
    Bubble Sort: 180ms -> 18,000ms  (100x slower! = 10^2 = O(n^2))
    Merge Sort:    2ms ->     20ms  (10x slower   = 10^1 = O(n logn))

  This proves Big-O's prediction in real time!
```

---

## Expected Results: Searching Algorithms

```
Searching for a target in a sorted array of n elements.

+-------------------+----------+------------+-------------+--------------+
| Algorithm         | Big-O    | n=1,000    | n=1,000,000 | n=1,000,000,000|
+-------------------+----------+------------+-------------+--------------+
| Linear Search     | O(n)     | ~0.01 ms   | ~5 ms       | ~5,000 ms    |
| Binary Search     | O(log n) | <0.001 ms  | <0.001 ms   | <0.001 ms    |
+-------------------+----------+------------+-------------+--------------+

Steps (not ms) required:
  n=1,000,000:
    Linear Search: up to 1,000,000 steps
    Binary Search: at most 20 steps

  n=1,000,000,000 (1 billion):
    Linear Search: up to 1,000,000,000 steps
    Binary Search: at most 30 steps!!!
```

---

## How Timing Scales: Proving Big-O Experimentally

```
Run the same algorithm with 3 different input sizes.
The RATIO of times tells you the Big-O.

  If doubling n doubles the time:  O(n)
  If doubling n quadruples time:   O(n^2)
  If doubling n barely changes:    O(log n)

EXAMPLE: Measuring Bubble Sort

  n=1,000:   time = 1 ms
  n=2,000:   time = 4 ms     (2x input -> 4x time = n^2)
  n=4,000:   time = 16 ms    (2x input -> 4x time = n^2)
  n=8,000:   time = 64 ms    (2x input -> 4x time = n^2)

  Ratio consistently ~4x when n doubles.  Confirmed: O(n^2)!

EXAMPLE: Measuring Binary Search

  n=1,000:       time = 0.001 ms
  n=1,000,000:   time = 0.002 ms     (1000x input -> 2x time = log n)
  n=1,000,000,000: time = 0.003 ms   (1000x input -> 1.5x time = log n)

  Time barely grows even with massive input increase.  Confirmed: O(log n)!
```

---

## Quick Reference: Time Units

```
1 second      = 1,000 milliseconds (ms)
1 millisecond = 1,000 microseconds (us)
1 microsecond = 1,000 nanoseconds  (ns)

Human blink:         ~400 ms
Web page response:   ~200 ms  (ideal)
Database query:      ~1-10 ms
In-memory array op:  ~10-100 ns

System.nanoTime() precision: ~100 ns on most JVMs
System.currentTimeMillis() precision: ~10-15 ms (too coarse for fast ops!)

When to use each:
  Measuring < 10ms:   use System.nanoTime()
  Measuring > 100ms:  either works
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Use System.nanoTime() for accurate measurement       |
|     currentTimeMillis() is too coarse for fast code      |
|                                                          |
|  2. Always warm up the JVM first                         |
|     Run 3-5 "throwaway" iterations before measuring      |
|                                                          |
|  3. Generate data OUTSIDE the timing window              |
|     Measure only the algorithm, not the setup            |
|                                                          |
|  4. Try multiple input sizes: n=1K, 10K, 100K            |
|     Watch HOW time grows — that reveals Big-O            |
|                                                          |
|  5. Take the median of multiple runs                      |
|     Protects against JVM pauses (garbage collection)     |
|                                                          |
|  6. Big-O ratios hold for large n                        |
|     O(n^2): doubling n quadruples time                   |
|     O(n):   doubling n doubles time                      |
|     O(log n): doubling n adds 1 to time                  |
+----------------------------------------------------------+
```
