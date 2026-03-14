# Selection Sort

## What Is Selection Sort?

Imagine you have a messy pile of numbered cards. You sort them like this:

1. Scan the entire pile, find the SMALLEST card.
2. Pick it up and place it at the far left.
3. Now scan the REST of the pile (ignoring the one you placed).
4. Find the smallest again. Place it second from the left.
5. Repeat until all cards are in order.

That is **Selection Sort**: on each pass, SELECT the minimum from the unsorted
region and place it at the beginning of that region.

```
Key idea:
  The array is split into two regions:
  [ SORTED | UNSORTED ]
             ^^^^^^^^^ each pass selects min from here
                       and appends it to the sorted region
```

---

## Full Step-by-Step Walkthrough

**Sorting: [64, 25, 12, 22, 11]**

```
Starting array:  [ 64, 25, 12, 22, 11 ]
                   0   1   2   3   4

Regions:  SORTED = []   UNSORTED = [64, 25, 12, 22, 11]
```

### Pass 1: Find minimum in entire array

```
Unsorted region: [ 64, 25, 12, 22, 11 ]
                   ^   ^   ^   ^   ^
                   Scan all elements...

  Comparing: 64 vs 25 -> min is 25
  Comparing: 25 vs 12 -> min is 12
  Comparing: 12 vs 22 -> min is 12 (no change)
  Comparing: 12 vs 11 -> min is 11   <-- found overall minimum!

Minimum = 11 (at index 4)
Swap index 0 and index 4:

  Before: [ 64, 25, 12, 22, 11 ]
            ^               ^
  After:  [ 11, 25, 12, 22, 64 ]
            ^
       11 placed at start!

State: [ 11 | 25, 12, 22, 64 ]
         ^-- SORTED region
```

### Pass 2: Find minimum in remaining unsorted region

```
Unsorted region: [ 25, 12, 22, 64 ]
                   ^   ^   ^   ^
                   Scan...

  Comparing: 25 vs 12 -> min is 12
  Comparing: 12 vs 22 -> min is 12 (no change)
  Comparing: 12 vs 64 -> min is 12   <-- minimum!

Minimum = 12 (at index 2)
Swap index 1 and index 2:

  Before: [ 11, 25, 12, 22, 64 ]
                ^   ^
  After:  [ 11, 12, 25, 22, 64 ]

State: [ 11, 12 | 25, 22, 64 ]
         ^^^^^^-- SORTED region grows!
```

### Pass 3: Find minimum in remaining unsorted region

```
Unsorted region: [ 25, 22, 64 ]
                   ^   ^   ^

  Comparing: 25 vs 22 -> min is 22
  Comparing: 22 vs 64 -> min is 22   <-- minimum!

Minimum = 22 (at index 3)
Swap index 2 and index 3:

  Before: [ 11, 12, 25, 22, 64 ]
                    ^   ^
  After:  [ 11, 12, 22, 25, 64 ]

State: [ 11, 12, 22 | 25, 64 ]
         ^^^^^^^^^-- SORTED region grows!
```

### Pass 4: Find minimum in remaining unsorted region

```
Unsorted region: [ 25, 64 ]
                   ^   ^

  Comparing: 25 vs 64 -> min is 25   <-- minimum!

Minimum = 25 (at index 3 — already in position)
Swap index 3 with itself (no-op):

  [ 11, 12, 22, 25, 64 ]

State: [ 11, 12, 22, 25 | 64 ]
         ^^^^^^^^^^^--- SORTED region!
```

### Final Result

```
The last element is automatically in place.

Final:  [ 11, 12, 22, 25, 64 ]   SORTED!

Pass summary:
  Pass 1: min=11, swapped with index 0  -> [11 | 25,12,22,64]
  Pass 2: min=12, swapped with index 1  -> [11,12 | 25,22,64]
  Pass 3: min=22, swapped with index 2  -> [11,12,22 | 25,64]
  Pass 4: min=25, already at index 3    -> [11,12,22,25 | 64]
  Done!
```

---

## Growing Sorted Region Visualization

```
PASS 0 (start):
+----+----+----+----+----+
| 64 | 25 | 12 | 22 | 11 |
+----+----+----+----+----+
 UNSORTED REGION

PASS 1 (after):
+====+----+----+----+----+
| 11 | 25 | 12 | 22 | 64 |
+====+----+----+----+----+
 SORT  UNSORTED REGION

PASS 2 (after):
+====+====+----+----+----+
| 11 | 12 | 25 | 22 | 64 |
+====+====+----+----+----+
 SORTED    UNSORTED

PASS 3 (after):
+====+====+====+----+----+
| 11 | 12 | 22 | 25 | 64 |
+====+====+====+----+----+
  SORTED       UNSORTED

PASS 4 (after):
+====+====+====+====+----+
| 11 | 12 | 22 | 25 | 64 |
+====+====+====+====+----+
  SORTED            UNSORTED

DONE (last element is automatically in place):
+====+====+====+====+====+
| 11 | 12 | 22 | 25 | 64 |
+====+====+====+====+====+
       FULLY SORTED
```

---

## Algorithm

```
FUNCTION selectionSort(array):
    n = length(array)
    FOR i = 0 TO n-2:                  // for each position in sorted region
        minIndex = i
        FOR j = i+1 TO n-1:           // scan unsorted region
            IF array[j] < array[minIndex]:
                minIndex = j           // found a new minimum
        IF minIndex != i:
            SWAP array[i] and array[minIndex]
```

```java
// Java implementation
public static void selectionSort(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        int minIndex = i;
        for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }
        }
        // swap arr[i] with arr[minIndex]
        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;
    }
}
```

---

## Selection Sort vs Bubble Sort

```
Suppose array = [5, 4, 3, 2, 1]  (worst case, reverse sorted, n=5)

BUBBLE SORT swaps on EVERY comparison:
  Pass 1: swaps (5,4), (5,3), (5,2), (5,1) -> 4 swaps
  Pass 2: swaps (4,3), (4,2), (4,1)         -> 3 swaps
  Pass 3: swaps (3,2), (3,1)                -> 2 swaps
  Pass 4: swaps (2,1)                       -> 1 swap
  TOTAL: 10 swaps, 10 comparisons

SELECTION SORT swaps at most ONCE per pass:
  Pass 1: scans all 5, finds min, 1 swap -> 1 swap
  Pass 2: scans 4, finds min, 1 swap     -> 1 swap
  Pass 3: scans 3, finds min, 1 swap     -> 1 swap
  Pass 4: scans 2, finds min, 1 swap     -> 1 swap
  TOTAL: 4 swaps  (n-1 swaps maximum ever)

+-----------------+--------------+--------------+
| Algorithm       | Comparisons  | Swaps        |
+-----------------+--------------+--------------+
| Bubble Sort     | O(n^2)       | O(n^2)       |
| Selection Sort  | O(n^2)       | O(n)         |
+-----------------+--------------+--------------+

Selection Sort makes at most n-1 swaps total.
This is useful when WRITES are expensive (e.g., writing to flash memory).
```

---

## Time and Space Complexity

| Case | Time | Notes |
|------|------|-------|
| Best case | O(n^2) | No early exit — always does full scan |
| Average case | O(n^2) | Same regardless of input |
| Worst case | O(n^2) | Same regardless of input |
| Swaps | O(n) | At most n-1 swaps total |
| Space | O(1) | In-place, no extra arrays needed |

**Note:** Selection Sort has NO early-exit optimization. Even if the array is
already sorted, it still scans every element every pass to confirm the minimum.

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. SORTED region grows from left, one element per pass  |
|     Unsorted region shrinks from left                    |
|                                                          |
|  2. Always O(n^2) — no optimization possible             |
|     Unlike Bubble Sort, cannot detect sorted early       |
|                                                          |
|  3. At most n-1 swaps total (great when writes cost)     |
|     Each element moves at most once to its final position|
|                                                          |
|  4. NOT stable                                           |
|     Equal elements may change relative order due to swaps|
|     Example: [3a, 3b, 1] -> 1 swaps with 3a             |
|     Result: [1, 3b, 3a] -> 3a and 3b swapped order!     |
|                                                          |
|  5. Works well for small arrays                          |
|     Simple and predictable, good for teaching            |
+----------------------------------------------------------+
```
