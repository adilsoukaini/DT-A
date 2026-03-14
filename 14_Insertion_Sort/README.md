# Insertion Sort

## What Is Insertion Sort?

Think about how you pick up playing cards one at a time and hold them in
your hand. When you pick up a new card, you slide it into the correct
position among the cards you are already holding.

If the new card is lower than your rightmost card, you move that card over.
Keep moving cards over until you find where the new card belongs.

**Insertion Sort** works exactly this way:
- The LEFT portion of the array is your "hand" (already sorted).
- Each new element is your new card.
- You slide it left until it is in the right spot.

```
Your hand (sorted):  [2, 5, 7]
New card arrives:    [4]

Slide 4 left:
  7 > 4? Yes, move 7 right.   hand: [2, 5, _, 7]
  5 > 4? Yes, move 5 right.   hand: [2, _, 5, 7]
  2 > 4? No, stop.            hand: [2, 4, 5, 7]  <- 4 inserted!
```

---

## Full Step-by-Step Walkthrough

**Sorting: [5, 2, 4, 6, 1, 3]**

The `|` divides the SORTED left part from the UNSORTED right part.

```
Start:   [ 5 | 2, 4, 6, 1, 3 ]
  The first element (5) is trivially "sorted" by itself.
  We now insert each remaining element one by one.
```

### Step 1: Insert 2

```
Key = 2.  Compare with left neighbors and shift right if larger.

  Sorted hand:  [ 5 ]
  New card:       2

  Is 5 > 2?  YES -> shift 5 right:  [ _, 5 ]
  Reached left boundary.           Place 2 here: [ 2, 5 ]

  Before: [ 5, 2 | 4, 6, 1, 3 ]
              ^-- being inserted
  After:  [ 2, 5 | 4, 6, 1, 3 ]
  Shifts: 1
```

### Step 2: Insert 4

```
Key = 4.  Compare with sorted portion [2, 5].

  Is 5 > 4?  YES -> shift 5 right:  [ 2, _, 5 ]
  Is 2 > 4?  NO  -> stop.           Place 4 here: [ 2, 4, 5 ]

  Before: [ 2, 5, 4 | 6, 1, 3 ]
                 ^-- being inserted
  After:  [ 2, 4, 5 | 6, 1, 3 ]
  Shifts: 1
```

### Step 3: Insert 6

```
Key = 6.  Compare with sorted portion [2, 4, 5].

  Is 5 > 6?  NO  -> stop immediately. 6 is already in place!

  Before: [ 2, 4, 5, 6 | 1, 3 ]
                     ^-- 6 stays
  After:  [ 2, 4, 5, 6 | 1, 3 ]
  Shifts: 0 (already in correct position)
```

### Step 4: Insert 1

```
Key = 1.  Compare with sorted portion [2, 4, 5, 6].

  Is 6 > 1?  YES -> shift 6 right
  Is 5 > 1?  YES -> shift 5 right
  Is 4 > 1?  YES -> shift 4 right
  Is 2 > 1?  YES -> shift 2 right
  Reached boundary. Place 1 at index 0.

  Before: [ 2, 4, 5, 6, 1 | 3 ]
                        ^-- being inserted
  Shift:  [ _, 2, 4, 5, 6 | 3 ]  (all 4 shift right by 1)
  After:  [ 1, 2, 4, 5, 6 | 3 ]
  Shifts: 4 (worst case for this step)
```

### Step 5: Insert 3

```
Key = 3.  Compare with sorted portion [1, 2, 4, 5, 6].

  Is 6 > 3?  YES -> shift 6
  Is 5 > 3?  YES -> shift 5
  Is 4 > 3?  YES -> shift 4
  Is 2 > 3?  NO  -> stop.  Place 3 after 2.

  Before: [ 1, 2, 4, 5, 6, 3 ]
                           ^-- being inserted
  Shift:  [ 1, 2, _, 4, 5, 6 ]
  After:  [ 1, 2, 3, 4, 5, 6 ]
  Shifts: 3
```

### Final Result

```
[ 1, 2, 3, 4, 5, 6 ]   SORTED!

Step-by-step state:
  Start:    [ 5 | 2, 4, 6, 1, 3 ]
  Insert 2: [ 2, 5 | 4, 6, 1, 3 ]
  Insert 4: [ 2, 4, 5 | 6, 1, 3 ]
  Insert 6: [ 2, 4, 5, 6 | 1, 3 ]
  Insert 1: [ 1, 2, 4, 5, 6 | 3 ]
  Insert 3: [ 1, 2, 3, 4, 5, 6 ] DONE!
```

---

## Visualizing the Card-Insertion Metaphor

```
Your hand after each step:

After picking up 5:   [5]
After picking up 2:   [2  5]          2 slid before 5
After picking up 4:   [2  4  5]       4 slid before 5
After picking up 6:   [2  4  5  6]    6 needs no sliding
After picking up 1:   [1  2  4  5  6] 1 slid all the way to front
After picking up 3:   [1  2  3  4  5  6] 3 found its spot

The left portion is always a sorted "hand" at every step.
```

---

## Best Case: Nearly Sorted Array

```
Array: [1, 2, 3, 4, 5]  (already sorted)

  Insert 2: Is 1 > 2? No. -> 0 shifts
  Insert 3: Is 2 > 3? No. -> 0 shifts
  Insert 4: Is 3 > 4? No. -> 0 shifts
  Insert 5: Is 4 > 5? No. -> 0 shifts

Total shifts: 0.  Only n-1 comparisons total.
Time: O(n)!

Array: [1, 2, 4, 3, 5]  (nearly sorted, only one pair out of order)

  Insert 2: 0 shifts
  Insert 4: 0 shifts
  Insert 3: shift 4 once  -> 1 shift
  Insert 5: 0 shifts

Total shifts: 1.  Nearly O(n)!

Insertion Sort is the BEST algorithm for nearly-sorted data.
```

---

## Worst Case: Reverse-Sorted Array

```
Array: [5, 4, 3, 2, 1]

  Insert 4: shift 5          -> 1 shift
  Insert 3: shift 5, 4       -> 2 shifts
  Insert 2: shift 5, 4, 3    -> 3 shifts
  Insert 1: shift 5, 4, 3, 2 -> 4 shifts

Total shifts: 1+2+3+4 = 10 = n*(n-1)/2 = O(n^2)
```

---

## Algorithm

```
FUNCTION insertionSort(array):
    n = length(array)
    FOR i = 1 TO n-1:
        key = array[i]          // the "card" to insert
        j = i - 1
        WHILE j >= 0 AND array[j] > key:
            array[j+1] = array[j]  // shift element right
            j = j - 1
        array[j+1] = key        // place card in correct spot
```

```java
// Java implementation
public static void insertionSort(int[] arr) {
    int n = arr.length;
    for (int i = 1; i < n; i++) {
        int key = arr[i];    // the card to insert
        int j = i - 1;
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];  // shift right
            j--;
        }
        arr[j + 1] = key;    // place in correct position
    }
}
```

---

## Time Complexity

| Case | Time | When |
|------|------|------|
| Best case | O(n) | Array is already sorted; no shifts needed |
| Average case | O(n^2) | Random order |
| Worst case | O(n^2) | Array is reverse-sorted; max shifts every step |
| Space | O(1) | In-place; only one extra variable (key) |

---

## Comparing the Three Simple Sorts

```
+-----------------+------------+-------+----------+--------+
| Algorithm       | Best Case  | Avg   | Worst    | Stable?|
+-----------------+------------+-------+----------+--------+
| Bubble Sort     | O(n)*      | O(n^2)| O(n^2)   | YES    |
| Selection Sort  | O(n^2)     | O(n^2)| O(n^2)   | NO     |
| Insertion Sort  | O(n)       | O(n^2)| O(n^2)   | YES    |
+-----------------+------------+-------+----------+--------+
* with swapped-flag optimization

Insertion Sort wins for nearly-sorted or small arrays.
It is used inside Java's Arrays.sort() for sub-arrays of size < 47.
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Works like inserting a playing card into your hand   |
|     Each new element finds its place in the sorted left  |
|                                                          |
|  2. O(n) for nearly-sorted data — big advantage!         |
|     Only one pass with almost no shifting needed         |
|                                                          |
|  3. O(n^2) worst case (reverse sorted)                   |
|     Maximum shifting every step                          |
|                                                          |
|  4. STABLE sort — equal elements keep relative order     |
|                                                          |
|  5. In-place — O(1) extra space                          |
|     Only needs one variable (the key being inserted)     |
|                                                          |
|  6. Online algorithm                                     |
|     Can sort a stream of data as it arrives, one item at |
|     a time, without needing all elements up front        |
+----------------------------------------------------------+
```
