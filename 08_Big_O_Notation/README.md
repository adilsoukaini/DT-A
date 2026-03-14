# Big-O Notation

## What Is Big-O?

Big-O notation answers one simple question:

**"If I double the size of my input, how much slower does my program get?"**

It describes how the RUNTIME of an algorithm GROWS as the input grows.
We do not care about exact seconds — those depend on the computer.
We care about the PATTERN of growth.

```
Real-life analogy:

  READING a book (O(n)):
    100-page book  -> takes 2 hours
    200-page book  -> takes 4 hours   (double pages = double time)
    400-page book  -> takes 8 hours

  FINDING your name on the spine (O(1)):
    100-book shelf -> glance at spine -> 1 second
    1000-book shelf -> glance at spine -> still 1 second
    (the number of OTHER books doesn't matter)

  COMPARING every pair of students (O(n^2)):
    10 students  -> 100 comparisons
    20 students  -> 400 comparisons  (double students = 4x the work!)
    100 students -> 10,000 comparisons
```

---

## The Common Complexities (Best to Worst)

```
+----------+---------------+------------------------------------------+
| Notation | Name          | Plain-English Description                |
+----------+---------------+------------------------------------------+
| O(1)     | Constant      | Same time no matter how big input is     |
| O(log n) | Logarithmic   | Cuts problem in half each step           |
| O(n)     | Linear        | One operation per item                   |
| O(n log n)| Linearithmic | One pass per split level                 |
| O(n^2)   | Quadratic     | Check every pair; nested loops           |
| O(2^n)   | Exponential   | Try every possible combination           |
| O(n!)    | Factorial     | Try every possible ordering              |
+----------+---------------+------------------------------------------+
  FAST ^^^^^^                                           SLOW ^^^^^^
```

---

## Visual Growth Comparison

```
Operations
(how much
 work done)
    |
    |                                                     O(n^2)
    |                                                  .
 1M +                                              .
    |                                          .
    |                                      .
    |                                  .
500k+                              .
    |                           .
    |                       .
    |         O(n log n) ..
    |                  .. .
    |               ..      .
100k+           ...           .
    |        ...                .
    |      ..                     .
    |    ..                         .
 10k+ ...                              .
    |..  O(n) ..........................................
  1k+. .........
    |........    O(log n)............................
 100+...........
    |...........
  10+      O(1) ............................................
    |
   1+--+--------+---------+---------+---------+---------+-> n (input size)
       1       10        100       1K        10K      100K
```

---

## Code Examples for Each Complexity

```java
// O(1) - Constant: no loop, no search
int first = arr[0];              // just grab index 0
int last  = arr[arr.length - 1]; // just grab last index


// O(log n) - Logarithmic: halve the problem each step
// Example: Binary Search
int low = 0, high = arr.length - 1;
while (low <= high) {
    int mid = (low + high) / 2;
    if (arr[mid] == target) return mid;
    else if (arr[mid] < target) low = mid + 1;
    else high = mid - 1;
}
// Each iteration cuts the search space in HALF.


// O(n) - Linear: one loop, touches each element once
int sum = 0;
for (int i = 0; i < n; i++) {   // runs n times
    sum += arr[i];
}


// O(n log n) - Linearithmic: efficient sorting
// Example: Merge Sort
// Split array in half (log n levels), then merge each level (n work)
mergeSort(arr, 0, arr.length - 1);


// O(n^2) - Quadratic: nested loops
// Example: Bubble Sort, checking all pairs
for (int i = 0; i < n; i++) {         // runs n times
    for (int j = 0; j < n; j++) {     // runs n times for EACH i
        // body runs n * n = n^2 times
    }
}


// O(2^n) - Exponential: recursion that branches into 2 every step
int fib(int n) {
    if (n <= 1) return n;
    return fib(n-1) + fib(n-2);  // two recursive calls each time
}
```

---

## The Simplification Rules

These rules let you simplify complex-looking Big-O expressions:

```
RULE 1: Drop constants — they don't change the shape of growth
  O(3n)     -->  O(n)
  O(500)    -->  O(1)
  O(2n^2)   -->  O(n^2)

  Why? If you upgrade to a computer 3x faster, O(3n) becomes O(n)
  on that machine. Constants wash out. Growth shape stays.


RULE 2: Keep only the dominant (fastest-growing) term
  O(n^2 + n)     -->  O(n^2)     (n^2 dwarfs n for large n)
  O(n + log n)   -->  O(n)       (n dwarfs log n)
  O(n^3 + n^2)   -->  O(n^3)

  Why? For large n, the dominant term is almost the entire cost.
  Example: if n=1000, n^2=1,000,000 and n=1,000.
  The n term is only 0.1% of the total. Irrelevant.


RULE 3: Two different inputs = two different variables
  Loop over array A (size a), then loop over array B (size b):
  --> O(a + b)   NOT O(n)

  Nested loop: for each item in A, loop all of B:
  --> O(a * b)   NOT O(n^2)


RULE 4: O(n) then O(n) = O(n), not O(2n)
  Two separate loops over same array: still O(n)
  for (int x : arr) { ... }   // O(n)
  for (int x : arr) { ... }   // O(n)
  Total: O(n) + O(n) = O(2n) = O(n)   (drop constant 2)
```

---

## Real-World Impact Table

This table shows ACTUAL number of operations for different input sizes.
Imagine each "operation" takes 1 nanosecond.

| n (input size) | O(1) | O(log n) | O(n) | O(n log n) | O(n^2) | O(2^n) |
|----------------|------|----------|------|------------|--------|--------|
| 10 | 1 | 3 | 10 | 33 | 100 | 1,024 |
| 100 | 1 | 7 | 100 | 664 | 10,000 | 10^30 |
| 1,000 | 1 | 10 | 1,000 | 9,966 | 1,000,000 | impossible |
| 10,000 | 1 | 13 | 10,000 | 132,877 | 100,000,000 | impossible |
| 1,000,000 | 1 | 20 | 1,000,000 | ~20,000,000 | 10^12 | impossible |

```
Real-time feel:
  O(1)      with n=1,000,000:  1 ns      (instant)
  O(log n)  with n=1,000,000:  20 ns     (instant)
  O(n)      with n=1,000,000:  1 ms      (fast)
  O(n log n)with n=1,000,000:  20 ms     (fast)
  O(n^2)    with n=1,000,000:  ~16 minutes  (VERY SLOW!)
  O(2^n)    with n=100:        longer than the age of the universe
```

---

## Comparing Algorithms on the Same Problem

```
Sorting 1,000 elements:

  Bubble Sort  O(n^2):     1,000 x 1,000 = 1,000,000 operations
  Merge Sort   O(n log n): 1,000 x 10    =    10,000 operations
                           ^^^^^^^^^^^^^^
                           100x fewer operations!

Sorting 1,000,000 elements:

  Bubble Sort  O(n^2):     1,000,000 x 1,000,000 = 10^12 operations
  Merge Sort   O(n log n): 1,000,000 x 20         = 20,000,000 ops
                                                    50,000x fewer!

The gap between O(n^2) and O(n log n) grows DRAMATICALLY with input size.
```

---

## Key Takeaways

```
+-----------------------------------------------------------+
|  1. Big-O measures GROWTH RATE, not exact time            |
|     "If input doubles, does work double? Quadruple?"      |
|                                                           |
|  2. Drop constants: O(5n) = O(n)                          |
|     We care about shape, not scale                        |
|                                                           |
|  3. Keep dominant term: O(n^2 + n) = O(n^2)              |
|     Smaller terms become irrelevant for large n           |
|                                                           |
|  4. O(log n) is amazingly fast                            |
|     1,000,000 items -> only 20 steps!                     |
|                                                           |
|  5. O(n^2) is dangerous at scale                          |
|     n=10,000 -> 100,000,000 operations. Avoid if possible.|
|                                                           |
|  6. Two separate variables -> two separate letters        |
|     Loop over A then B = O(a + b), not O(n)               |
+-----------------------------------------------------------+
```
