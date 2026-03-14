# Dynamic Arrays

## What Is a Dynamic Array?

Imagine you are reserving seats at a restaurant. You book a table for 4 people.
But 3 more friends show up unexpectedly. The restaurant has to move you to a
bigger table and seat everyone there.

That is exactly what a **Dynamic Array** does with memory.

A regular (static) array has a **fixed size** decided when you create it.
A **Dynamic Array** automatically grows when it runs out of space. In Java,
this is called `ArrayList<T>`.

```
STATIC ARRAY:  int[] arr = new int[4];
  +---+---+---+---+
  | 1 | 2 | 3 | 4 |    <- Full! Can't add more. Crash or error.
  +---+---+---+---+
   [0] [1] [2] [3]

DYNAMIC ARRAY:  ArrayList<Integer> list = new ArrayList<>();
  Step 1: starts with some capacity (e.g., 10 empty slots)
  Step 2: you fill it up
  Step 3: it automatically creates a bigger one and copies everything
```

---

## The Resize Operation: Step by Step

This is the key mechanism. Let's watch it happen.

```
INITIAL STATE: capacity = 4, size = 4 (FULL)

  +---+---+---+---+
  | 1 | 2 | 3 | 4 |
  +---+---+---+---+
  capacity = 4
  size     = 4
         ^^^ FULL! Now we try to add 5...


STEP 1: Create a NEW array with double the capacity (4 * 2 = 8)

  NEW ARRAY (empty):
  +---+---+---+---+---+---+---+---+
  |   |   |   |   |   |   |   |   |
  +---+---+---+---+---+---+---+---+
  capacity = 8


STEP 2: Copy all old elements into the new array

  +---+---+---+---+---+---+---+---+
  | 1 | 2 | 3 | 4 |   |   |   |   |
  +---+---+---+---+---+---+---+---+
  copied: 1, 2, 3, 4


STEP 3: Add the new element (5) in the next open slot

  +---+---+---+---+---+---+---+---+
  | 1 | 2 | 3 | 4 | 5 |   |   |   |
  +---+---+---+---+---+---+---+---+
                   ^
              new element added!
  capacity = 8
  size     = 5


STEP 4: The old array is thrown away (garbage collected).
        We now have 3 free slots before the next resize.
```

---

## How Often Does Resize Happen? (Amortized O(1))

This is the clever part. Resizing is expensive (O(n)) but it happens so
rarely that on average, each `add` operation is still O(1).

```
Let's trace adding 8 elements to an array that starts with capacity 1:

  Add 1:   [1]             size=1, cap=1  -> FULL, resize!
  Add 2:   [1][2][ ][ ]    size=2, cap=4  (copied 1 element)
  Add 3:   [1][2][3][ ]    size=3, cap=4
  Add 4:   [1][2][3][4]    size=4, cap=4  -> FULL, resize!
  Add 5:   [1][2][3][4][5][ ][ ][ ][ ]   size=5, cap=8 (copied 4)
  Add 6:   [...][6][ ][ ]  size=6, cap=8
  Add 7:   [...][7][ ]     size=7, cap=8
  Add 8:   [...][8]        size=8, cap=8  -> FULL, resize!
  Add 9:   [... cap=16 ...]               (copied 8)

  Total copies so far: 1 + 4 + 8 = 13 copies for 9 insertions.
  That is roughly 13/9 = ~1.4 copies per insertion on average.

  As n grows, average copies per insertion approaches 2 (a constant).
  Therefore: amortized O(1) per append.
```

---

## Inserting in the Middle (Shifting)

Adding to the END is cheap. Adding to the MIDDLE requires shifting.

```
Array: [1, 2, 3, 4, 5]    Goal: insert 99 at index 2

STEP 1: Make room — shift everything from index 2 onward to the RIGHT

  [1, 2, 3, 4, 5,  ]       (create space at the end first)
          |  |  |
          v  v  v
  [1, 2,  , 3, 4, 5]       (3, 4, 5 each moved one slot right)
         ^^
     gap at index 2

STEP 2: Place 99 in the gap

  [1, 2, 99, 3, 4, 5]
          ^
      inserted!

In the worst case (insert at index 0), ALL n elements must shift right.
That is O(n) time.
```

---

## Removing from the Middle (Shifting Left)

```
Array: [1, 2, 3, 4, 5]    Goal: remove element at index 1 (value 2)

STEP 1: Overwrite index 1 by shifting everything LEFT

  [1, _, 3, 4, 5]          remove 2 (leave gap)
  [1, 3, 4, 5, _]          shift 3, 4, 5 one slot left

STEP 2: Decrease size by 1. The last slot is now "empty" (ignored).

  [1, 3, 4, 5]             size = 4
```

---

## Static Array vs Dynamic Array Comparison

```
+---------------------------+------------------+---------------------+
|       Operation           |  Static Array    | Dynamic Array       |
|                           |  int[]           | ArrayList<Integer>  |
+---------------------------+------------------+---------------------+
| Size                      | Fixed at creation| Grows automatically |
| Random access get(i)      | O(1)             | O(1)                |
| Add to END                | O(1) if space    | O(1) amortized      |
| Add to MIDDLE             | O(n) shift       | O(n) shift          |
| Remove from MIDDLE        | O(n) shift       | O(n) shift          |
| Memory                    | Tight, no waste  | Some unused slots   |
| Know size upfront?        | Must know        | No need to know     |
+---------------------------+------------------+---------------------+
```

---

## Time Complexity Reference

| Operation | Time | Explanation |
|-----------|------|-------------|
| `get(i)` | O(1) | Direct index access, no searching |
| `add` to end | O(1) amortized | Occasionally O(n) for resize |
| `add` at index i | O(n) | Must shift n-i elements right |
| `remove` at index i | O(n) | Must shift n-i elements left |
| `contains(x)` | O(n) | Must scan every element |
| Resize (internal) | O(n) | Copies all n elements; rare |

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Backed by a REGULAR ARRAY internally                 |
|     When full, creates a 2x bigger array and copies over |
|                                                          |
|  2. O(1) random access: get(i) is instant                |
|     Because arrays are stored in contiguous memory       |
|                                                          |
|  3. O(n) insert/remove in middle                         |
|     Shifting is expensive — avoid if possible            |
|                                                          |
|  4. O(1) amortized append to end                         |
|     Resize is rare; its cost spreads across many adds    |
|                                                          |
|  5. Use ArrayList in Java when size is unknown           |
|     Use int[] when size is known and performance is key  |
+----------------------------------------------------------+
```
