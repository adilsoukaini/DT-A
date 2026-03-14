# Execution Time Exercises

## Exercise 1: Benchmark Sort Algorithms

Time bubble sort, merge sort, and `Arrays.sort` on the same 5,000-element array.

Expected results:
- Bubble sort should be significantly slower (O(n^2))
- Merge sort and Arrays.sort should be much faster (O(n log n))

---

## Exercise 2: Verify Growth Rates

Run O(n) code for n=10,000 and n=20,000. Observe the time roughly doubles.
Run O(n^2) code for n=1,000 and n=2,000. Observe the time roughly quadruples.

This empirically verifies Big-O predictions.

---

## Exercise 3: JVM Warmup Effect

Run the same sorting code 5 times in a row. The first 1-2 runs are typically slower because the JVM hasn't JIT-compiled the hot paths yet. Later runs benefit from optimization.

---

## Benchmark Tips

1. Clone your test array before each sort (don't sort an already-sorted array!)
2. Use `System.nanoTime()` for sub-millisecond precision
3. For very fast operations, run thousands of iterations and divide
4. Discard the first run or two to avoid JIT warmup bias

## How to Run

```
cd /home/adil/DT&A/27_Calculate_Execution_Time/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
