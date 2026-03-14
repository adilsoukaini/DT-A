# Bubble Sort

## What Is Bubble Sort?

Imagine bubbles rising to the surface in a glass of water. The largest bubbles
float to the top fastest.

Bubble Sort does the same with numbers. It repeatedly walks through the array,
comparing neighboring pairs and swapping them if they are out of order. After
each pass, the LARGEST unsorted number has "bubbled up" to its correct final
position.

```
Bubble Sort in one sentence:
  "Compare neighbors. Swap if wrong order. Repeat until done."
```

---

## Full Step-by-Step Walkthrough

**Sorting: [5, 3, 8, 4, 2]**

We will show EVERY comparison and swap for all passes.

```
Starting array:  [ 5, 3, 8, 4, 2 ]
                   0  1  2  3  4
```

### Pass 1: Find the largest element and move it to the end

```
Compare index 0 and 1:  5 > 3?  YES -> SWAP
  Before: [ 5, 3, 8, 4, 2 ]
            ^  ^
  After:  [ 3, 5, 8, 4, 2 ]

Compare index 1 and 2:  5 > 8?  NO  -> no swap
  Before: [ 3, 5, 8, 4, 2 ]
               ^  ^
  After:  [ 3, 5, 8, 4, 2 ]  (unchanged)

Compare index 2 and 3:  8 > 4?  YES -> SWAP
  Before: [ 3, 5, 8, 4, 2 ]
                  ^  ^
  After:  [ 3, 5, 4, 8, 2 ]

Compare index 3 and 4:  8 > 2?  YES -> SWAP
  Before: [ 3, 5, 4, 8, 2 ]
                     ^  ^
  After:  [ 3, 5, 4, 2, 8 ]
                         ^
                    8 is now LOCKED in its final position!

End of Pass 1:  [ 3, 5, 4, 2, | 8 ]
                                 ^--- SORTED (locked)
```

### Pass 2: Find the second-largest and move it to second-from-end

```
(We only need to sort indices 0 to 3, since index 4 is locked)

Compare index 0 and 1:  3 > 5?  NO  -> no swap
  [ 3, 5, 4, 2, | 8 ]
    ^  ^

Compare index 1 and 2:  5 > 4?  YES -> SWAP
  Before: [ 3, 5, 4, 2, | 8 ]
               ^  ^
  After:  [ 3, 4, 5, 2, | 8 ]

Compare index 2 and 3:  5 > 2?  YES -> SWAP
  Before: [ 3, 4, 5, 2, | 8 ]
                  ^  ^
  After:  [ 3, 4, 2, 5, | 8 ]
                     ^
                5 is now LOCKED!

End of Pass 2:  [ 3, 4, 2, | 5, 8 ]
                              ^  ^--- SORTED
```

### Pass 3

```
Compare index 0 and 1:  3 > 4?  NO  -> no swap
  [ 3, 4, 2, | 5, 8 ]
    ^  ^

Compare index 1 and 2:  4 > 2?  YES -> SWAP
  Before: [ 3, 4, 2, | 5, 8 ]
               ^  ^
  After:  [ 3, 2, 4, | 5, 8 ]
                  ^
             4 is LOCKED!

End of Pass 3:  [ 3, 2, | 4, 5, 8 ]
                          ^  ^  ^--- SORTED
```

### Pass 4

```
Compare index 0 and 1:  3 > 2?  YES -> SWAP
  Before: [ 3, 2, | 4, 5, 8 ]
            ^  ^
  After:  [ 2, 3, | 4, 5, 8 ]
               ^
          3 is LOCKED!

End of Pass 4:  [ 2, | 3, 4, 5, 8 ]
                       ^  ^  ^  ^--- SORTED
```

### Final Result

```
After 4 passes:  [ 2, 3, 4, 5, 8 ]  SORTED!

Summary of what got locked each pass:
  After Pass 1: [..., ..., ..., ..., 8]   -> 8 locked at end
  After Pass 2: [..., ..., ..., 5, 8]     -> 5 locked
  After Pass 3: [..., ..., 4, 5, 8]       -> 4 locked
  After Pass 4: [..., 3, 4, 5, 8]         -> 3 locked
  Remaining 2 is already in place.

Each pass locks ONE more element at the RIGHT end.
```

---

## The "Swapped" Optimization (Early Exit)

If an entire pass completes with ZERO swaps, the array is already sorted!
We can stop early instead of continuing pointless passes.

```
Array: [1, 2, 3, 4, 5]  (already sorted)

Pass 1:
  1>2? No.  2>3? No.  3>4? No.  4>5? No.
  swapped = false

  swapped is false -> STOP! Array is sorted.
  Only 1 pass needed instead of 4!

This gives best-case O(n) for already-sorted data.
```

---

## Algorithm

```
FUNCTION bubbleSort(array):
    n = length(array)
    FOR i = 0 TO n-2:                    // n-1 passes total
        swapped = false
        FOR j = 0 TO n-2-i:             // shrink unsorted region
            IF array[j] > array[j+1]:
                SWAP array[j] and array[j+1]
                swapped = true
        IF NOT swapped:
            BREAK                        // early exit optimization
```

```java
// Java implementation
public static void bubbleSort(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        boolean swapped = false;
        for (int j = 0; j < n - 1 - i; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) break;  // already sorted
    }
}
```

---

## State Summary After Each Pass

```
Pass  | Array State           | Element Locked
------|-----------------------|---------------
Start | [5, 3, 8, 4, 2]       | none
  1   | [3, 5, 4, 2, 8]       | 8 at index 4
  2   | [3, 4, 2, 5, 8]       | 5 at index 3
  3   | [3, 2, 4, 5, 8]       | 4 at index 2
  4   | [2, 3, 4, 5, 8]       | 3 at index 1
Done  | [2, 3, 4, 5, 8]       | all sorted
```

---

## Time and Space Complexity

| Case | Time | When |
|------|------|------|
| Best case (with optimization) | O(n) | Array is already sorted |
| Average case | O(n^2) | Random order |
| Worst case | O(n^2) | Array is reverse-sorted: [5,4,3,2,1] |
| Space | O(1) | Sorting happens in-place, no extra array |

**Why O(n^2)?** There are n passes, and each pass does up to n comparisons.
n * n = n^2 total comparisons.

---

## Key Takeaways

```
+-----------------------------------------------------------+
|  1. Easiest to understand and implement                   |
|     Good for learning; rarely used in production         |
|                                                           |
|  2. O(n^2) makes it slow on large arrays                  |
|     n=10,000 -> ~100,000,000 comparisons. Avoid!          |
|                                                           |
|  3. With the "swapped" flag: O(n) best case               |
|     If already sorted, only one pass is needed            |
|                                                           |
|  4. STABLE sort                                           |
|     Equal elements stay in their original relative order  |
|                                                           |
|  5. In-place — O(1) extra space                           |
|     No additional array needed                            |
|                                                           |
|  6. After each pass k, the last k elements are SORTED     |
|     The sorted region grows by one from the right         |
+-----------------------------------------------------------+
```
