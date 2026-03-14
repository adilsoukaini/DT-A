# Merge Sort

## What Is Merge Sort?

Imagine you have a huge stack of unsorted papers to file. You hand HALF to
your colleague and keep HALF yourself. You each sort your own half. Then
you both pick up your sorted piles and interleave them in order.

That is **Merge Sort**: a divide-and-conquer algorithm that recursively splits
the array in half, sorts each half, then merges the two sorted halves.

```
The Three-Step Recipe:
  1. DIVIDE:  Split the array in half
  2. CONQUER: Recursively sort each half (same process, smaller array)
  3. COMBINE: Merge the two sorted halves into one sorted array
```

---

## Full Split-and-Merge Tree

**Sorting: [38, 27, 43, 3, 9, 82, 10]**

```
                    [ 38, 27, 43, 3, 9, 82, 10 ]
                           SPLIT
               /                               \
      [ 38, 27, 43, 3 ]              [ 9, 82, 10 ]
           SPLIT                          SPLIT
        /          \                   /         \
  [ 38, 27 ]    [ 43, 3 ]        [ 9, 82 ]      [ 10 ]
     SPLIT         SPLIT            SPLIT
    /     \       /     \          /     \
 [ 38 ] [ 27 ] [ 43 ] [ 3 ]    [ 9 ] [ 82 ]

  BASE CASE: Single elements are trivially sorted.

                    ^^ Now we MERGE back up ^^

 [ 38 ] [ 27 ] [ 43 ] [ 3 ]    [ 9 ] [ 82 ]    [ 10 ]
    \     /       \     /          \     /
  [ 27, 38 ]   [ 3, 43 ]         [ 9, 82 ]      [ 10 ]
        \          /                    \         /
      [ 3, 27, 38, 43 ]              [ 9, 10, 82 ]
                  \                     /
             [ 3, 9, 10, 27, 38, 43, 82 ]
                         SORTED!
```

---

## The Merge Operation: Detailed Walkthrough

This is the heart of Merge Sort. Given two SORTED halves, produce one sorted array.

**Merging [27, 38] and [3, 43]:**

```
Left half:   [ 27, 38 ]
Right half:  [ 3, 43 ]
Result:      [ ]

Pointers:
  L --> 27   R --> 3

STEP 1: Compare L(27) and R(3).
        3 < 27.  Take from RIGHT.  Result: [ 3 ]
        Advance R pointer.
        L --> 27   R --> 43

STEP 2: Compare L(27) and R(43).
        27 < 43.  Take from LEFT.  Result: [ 3, 27 ]
        Advance L pointer.
        L --> 38   R --> 43

STEP 3: Compare L(38) and R(43).
        38 < 43.  Take from LEFT.  Result: [ 3, 27, 38 ]
        Advance L pointer.
        L --> (end)  R --> 43

STEP 4: Left is exhausted. Take ALL remaining from RIGHT.
        Result: [ 3, 27, 38, 43 ]

DONE! Merged in 4 steps.
```

---

## Another Merge Example: [9, 82] and [10]

```
Left:   [ 9, 82 ]
Right:  [ 10 ]
Result: [ ]

L --> 9   R --> 10

STEP 1: Compare 9 and 10.  9 < 10.  Take LEFT.
        Result: [ 9 ]
        L --> 82  R --> 10

STEP 2: Compare 82 and 10.  10 < 82.  Take RIGHT.
        Result: [ 9, 10 ]
        L --> 82  R --> (end)

STEP 3: Right exhausted. Take remaining LEFT.
        Result: [ 9, 10, 82 ]
```

---

## Final Merge: [3, 27, 38, 43] and [9, 10, 82]

```
Left:   [ 3, 27, 38, 43 ]
Right:  [ 9, 10, 82 ]
Result: [ ]

L                    R
|                    |
v                    v
3  27  38  43        9  10  82

Step 1: 3 < 9    -> take 3    Result: [3]
        L=27, R=9

Step 2: 9 < 27   -> take 9    Result: [3, 9]
        L=27, R=10

Step 3: 10 < 27  -> take 10   Result: [3, 9, 10]
        L=27, R=82

Step 4: 27 < 82  -> take 27   Result: [3, 9, 10, 27]
        L=38, R=82

Step 5: 38 < 82  -> take 38   Result: [3, 9, 10, 27, 38]
        L=43, R=82

Step 6: 43 < 82  -> take 43   Result: [3, 9, 10, 27, 38, 43]
        L=end, R=82

Step 7: Left exhausted. Take remaining right (82).
        Result: [3, 9, 10, 27, 38, 43, 82]  DONE!
```

---

## Why Is It O(n log n)?

```
The split tree has log n LEVELS (each level halves the problem):

  n=8:  Level 0: [8 elements]         -> 1 subarray
        Level 1: [4][4]               -> 2 subarrays
        Level 2: [2][2][2][2]         -> 4 subarrays
        Level 3: [1][1][1][1][1][1][1][1] -> 8 subarrays (base case)
        Total levels: log2(8) = 3

At EACH LEVEL, the total merge work = O(n):
  Level 3->2: merge pairs of 1 -> total work across all merges = n
  Level 2->1: merge pairs of 2 -> total work = n
  Level 1->0: merge two halves  -> total work = n

Total work = n * log(n) levels = O(n log n)

For n = 1,000,000:
  Merge Sort:  1,000,000 * 20 = 20,000,000 operations
  Bubble Sort: 1,000,000^2   = 1,000,000,000,000 operations
  Merge Sort is 50,000x faster!
```

---

## Algorithm

```
FUNCTION mergeSort(arr, left, right):
    IF left >= right:
        RETURN                  // base case: 0 or 1 element

    mid = (left + right) / 2
    mergeSort(arr, left, mid)   // sort left half
    mergeSort(arr, mid+1, right) // sort right half
    merge(arr, left, mid, right) // combine sorted halves

FUNCTION merge(arr, left, mid, right):
    // Copy into temp arrays
    leftArr  = arr[left..mid]
    rightArr = arr[mid+1..right]

    i = 0, j = 0, k = left
    WHILE i < leftArr.length AND j < rightArr.length:
        IF leftArr[i] <= rightArr[j]:
            arr[k++] = leftArr[i++]
        ELSE:
            arr[k++] = rightArr[j++]

    // Copy any remaining elements
    WHILE i < leftArr.length:  arr[k++] = leftArr[i++]
    WHILE j < rightArr.length: arr[k++] = rightArr[j++]
```

---

## Time and Space Complexity

| Case | Time | Notes |
|------|------|-------|
| Best case | O(n log n) | Always the same — no short circuits |
| Average case | O(n log n) | Consistent performance |
| Worst case | O(n log n) | No bad cases! Unlike Quicksort |
| Space | O(n) | Needs temporary arrays for merging |

---

## Merge Sort vs Other Sorts

```
+------------------+-----------+----------+----------+--------+----------+
| Algorithm        | Best      | Average  | Worst    | Space  | Stable?  |
+------------------+-----------+----------+----------+--------+----------+
| Bubble Sort      | O(n)      | O(n^2)   | O(n^2)   | O(1)   | YES      |
| Selection Sort   | O(n^2)    | O(n^2)   | O(n^2)   | O(1)   | NO       |
| Insertion Sort   | O(n)      | O(n^2)   | O(n^2)   | O(1)   | YES      |
| Merge Sort       | O(n log n)| O(n log n)| O(n log n)| O(n) | YES      |
| Quick Sort       | O(n log n)| O(n log n)| O(n^2)  | O(log n)| NO      |
+------------------+-----------+----------+----------+--------+----------+

Merge Sort is the best choice when:
  - Stability is required (equal elements keep original order)
  - Guaranteed O(n log n) worst case is needed
  - Sorting linked lists (no random access needed)
  - External sorting (data too big to fit in RAM)

Merge Sort is less ideal when:
  - Memory is very tight (it needs O(n) extra space)
  - In-place sorting is required
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Divide and conquer: split, sort, merge               |
|     Like handing half the work to a colleague            |
|                                                          |
|  2. ALWAYS O(n log n) — no worst case surprises          |
|     Consistent, reliable performance                     |
|                                                          |
|  3. STABLE sort                                          |
|     Equal elements maintain their original relative order|
|                                                          |
|  4. Requires O(n) extra space for temporary arrays       |
|     Not in-place — a trade-off for consistent speed      |
|                                                          |
|  5. The merge step is the key innovation                 |
|     Two sorted arrays can be merged in O(n) — one pass   |
|                                                          |
|  6. Used in Java's Arrays.sort() for objects             |
|     (TimSort — a hybrid of merge and insertion sort)     |
+----------------------------------------------------------+
```
