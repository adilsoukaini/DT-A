# Linear Search

## What Is Linear Search?

Imagine you dropped your keys somewhere in your house. You have no idea where
they are. So you check every room, one by one, until you find them.

That is Linear Search. Start at the beginning, check each element one by one,
and stop when you find what you are looking for (or run out of elements).

```
Key properties:
  - Works on ANY array (sorted or unsorted)
  - No setup required
  - Simple to implement
  - But slow for large arrays: O(n)
```

---

## Step-by-Step Visual Walkthrough

**Goal: Find the value 22 in the array [64, 25, 12, 22, 11]**

```
Array:  [64] [25] [12] [22] [11]
Index:   [0]  [1]  [2]  [3]  [4]

+-----------------------------------------------+
|  STEP 1: Check index 0                        |
|                                               |
|  [64] [25] [12] [22] [11]                     |
|   ^^^                                         |
|   Is 64 == 22?  NO.  Move to next.            |
+-----------------------------------------------+

+-----------------------------------------------+
|  STEP 2: Check index 1                        |
|                                               |
|  [64] [25] [12] [22] [11]                     |
|        ^^^                                    |
|   Is 25 == 22?  NO.  Move to next.            |
+-----------------------------------------------+

+-----------------------------------------------+
|  STEP 3: Check index 2                        |
|                                               |
|  [64] [25] [12] [22] [11]                     |
|              ^^^                              |
|   Is 12 == 22?  NO.  Move to next.            |
+-----------------------------------------------+

+-----------------------------------------------+
|  STEP 4: Check index 3                        |
|                                               |
|  [64] [25] [12] [22] [11]                     |
|                   ^^^                         |
|   Is 22 == 22?  YES!  Return index 3.         |
+-----------------------------------------------+

Result: Found 22 at index 3.  (took 4 checks)
```

---

## What If the Target Is NOT in the Array?

**Goal: Find 99 in [64, 25, 12, 22, 11]**

```
[64] [25] [12] [22] [11]
 ^^^
 Is 64 == 99? No.

[64] [25] [12] [22] [11]
      ^^^
      Is 25 == 99? No.

[64] [25] [12] [22] [11]
           ^^^
           Is 12 == 99? No.

[64] [25] [12] [22] [11]
                ^^^
                Is 22 == 99? No.

[64] [25] [12] [22] [11]
                     ^^^
                     Is 11 == 99? No.

Reached the end.  Return -1 (not found).
Checked ALL 5 elements.
```

---

## The Algorithm (Pseudocode)

```
FUNCTION linearSearch(array, target):
    FOR i = 0 TO length(array) - 1:
        IF array[i] == target:
            RETURN i            <-- found! return index
    RETURN -1                   <-- not found
```

```java
// Java implementation
public static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;    // found at index i
        }
    }
    return -1;           // not found
}
```

---

## Three Cases

```
BEST CASE:
  Target is the FIRST element.
  [22] [25] [12] [64] [11]   target = 22
   ^^^
   Found immediately! Only 1 check.
   Time: O(1)

AVERAGE CASE:
  Target is somewhere in the MIDDLE.
  Check about half the elements on average.
  Time: O(n/2) = O(n)

WORST CASE:
  Target is the LAST element, OR not in array at all.
  [64] [25] [12] [22] [11]   target = 11
                       ^^^
  Must check ALL n elements.
  Time: O(n)
```

---

## Time Complexity Summary

| Case | Time | Description |
|------|------|-------------|
| Best case | O(1) | Target is at index 0 |
| Average case | O(n) | Target is somewhere in the middle |
| Worst case | O(n) | Target is last, or not present at all |
| Space | O(1) | Only uses a few variables, no extra array |

---

## Linear Search vs Binary Search

```
SAME ARRAY: [11, 12, 22, 25, 64]  (sorted)   Target = 64

LINEAR SEARCH:                       BINARY SEARCH:
[11] [12] [22] [25] [64]            [11] [12] [22] [25] [64]
 ^^^                                               ^^^
 Not 64.                             mid=22, 64>22? Look right.

      [12] [22] [25] [64]                          [25] [64]
       ^^^                                              ^^^
       Not 64.                       mid=64, found! Done in 2 steps.

            [22] [25] [64]
             ^^^
             Not 64.

                  [25] [64]
                   ^^^
                   Not 64.

                        [64]
                         ^^^
                         Found! (5 steps)

LINEAR: 5 steps     BINARY: 2 steps
For n=1,000,000: Linear=up to 1,000,000 steps, Binary=at most 20 steps.
```

---

## When to Use Linear Search

```
+---------------------------------------------+
|  USE Linear Search when:                    |
|                                             |
|  - Array is UNSORTED (binary search needs   |
|    sorted data)                             |
|                                             |
|  - Array is SMALL (the simplicity is fine)  |
|                                             |
|  - You only search occasionally             |
|    (not worth sorting just for one search)  |
|                                             |
|  - You are searching in a LinkedList        |
|    (binary search needs random access)      |
+---------------------------------------------+

+---------------------------------------------+
|  DON'T USE when:                            |
|                                             |
|  - Array is large AND sorted                |
|    -> use Binary Search O(log n)            |
|                                             |
|  - You search the SAME collection many times|
|    -> sort once, then binary search forever |
|                                             |
|  - You need O(1) lookup by key              |
|    -> use a HashMap                         |
+---------------------------------------------+
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Linear search works on ANY array — no sorting needed |
|                                                          |
|  2. O(n) time — in the worst case, checks every element  |
|                                                          |
|  3. The simplest search algorithm — very easy to code    |
|                                                          |
|  4. For SORTED arrays, binary search is much better      |
|     Binary = O(log n) vs Linear = O(n)                   |
|     At n=1,000,000: 20 steps vs 1,000,000 steps          |
|                                                          |
|  5. Java's contains() on a List uses linear search       |
|     For fast lookup, use HashSet.contains() -> O(1)      |
+----------------------------------------------------------+
```
