# Quick Sort

## What is Quick Sort?

Quick Sort picks one element as a **pivot**, then **rearranges** the array so:
- Everything **smaller** than the pivot goes to the **left**
- Everything **larger** than the pivot goes to the **right**
- The pivot itself is now in its **final correct position** — forever!

Then repeat the same process on the left side and the right side.

**Analogy:** Imagine sorting a deck of cards. Pick one card (the pivot). Put all smaller cards to its left, all bigger cards to its right. That one card is now perfectly placed. Repeat for the two piles.

---

## Visual: Full Sort of `[3, 6, 8, 10, 1, 2, 1]`

We'll use the **last element** as pivot each time.

```
ROUND 1: Pivot = 1 (last element)
  [3, 6, 8, 10, 1, 2, | 1]
                         ↑ pivot

  Walk through and put smaller items to the left:
  Nothing is < 1, so nothing moves.
  Place pivot in position:

  [1, | 3, 6, 8, 10, 1, 2]
   ↑ pivot is now LOCKED in place (index 0)

  Left side: []     (nothing smaller)
  Right side: [3, 6, 8, 10, 1, 2]

ROUND 2 (right side): Pivot = 2
  [3, 6, 8, 10, 1, | 2]
                     ↑ pivot

  1 < 2 → move to left
  [1, | 3, 6, 8, 10, 2]  → wait, let's place pivot:
  [1, 2, | 3, 6, 8, 10]
      ↑ pivot LOCKED

  Left:  [1]
  Right: [3, 6, 8, 10]

...and so on, each round locking one more element in place...

Final sorted: [1, 1, 2, 3, 6, 8, 10]
```

---

## The Partition Step (Heart of Quick Sort)

This is how we sort around the pivot. Let's trace it carefully.

```
Array: [5, 3, 8, 1, 9]    pivot = 9 (last)

i = -1  (marks the boundary of "small items")
j scans from left to right:

  j=0: arr[0]=5. 5 < 9? YES → i++ (i=0), swap arr[0] with arr[0]
       [5, 3, 8, 1, 9]   (no visual change)
        ↑i

  j=1: arr[1]=3. 3 < 9? YES → i++ (i=1), swap arr[1] with arr[1]
       [5, 3, 8, 1, 9]   (no visual change)
           ↑i

  j=2: arr[2]=8. 8 < 9? YES → i++ (i=2), swap arr[2] with arr[2]
       [5, 3, 8, 1, 9]   (no visual change)
              ↑i

  j=3: arr[3]=1. 1 < 9? YES → i++ (i=3), swap arr[3] with arr[3]
       [5, 3, 8, 1, 9]   (no visual change)
                 ↑i

Done scanning. Place pivot: swap arr[i+1] with arr[4]:
  swap arr[4] with arr[4]  (already in place)
  [5, 3, 8, 1, 9]  ← pivot (9) stays at end, it's the MAX

---

Better example — Array: [7, 2, 1, 6, 8, 3]   pivot = 3

i = -1

  j=0: arr[0]=7. 7 < 3? NO  → skip
  j=1: arr[1]=2. 2 < 3? YES → i++=0, swap arr[0]↔arr[1]
       [2, 7, 1, 6, 8, 3]    ← 2 moved to left side
        ↑i
  j=2: arr[2]=1. 1 < 3? YES → i++=1, swap arr[1]↔arr[2]
       [2, 1, 7, 6, 8, 3]    ← 1 moved to left side
           ↑i
  j=3: arr[3]=6. 6 < 3? NO  → skip
  j=4: arr[4]=8. 8 < 3? NO  → skip

Done. Place pivot: swap arr[i+1]=arr[2] with arr[5] (pivot):
  [2, 1, 3, 6, 8, 7]
          ↑ PIVOT LOCKED! (index 2)

Left side  [2, 1]  → sort this
Right side [6, 8, 7] → sort this
```

---

## The Full Recursion Tree

```
[7, 2, 1, 6, 8, 3]
         ↓ pivot=3
   [2,1]  [3]  [6,8,7]
      ↓ pivot=1    ↓ pivot=7
  [1][2]      [6][7][8]

Final: [1, 2, 3, 6, 7, 8]
```

---

## Time Complexity

```
BEST CASE: Pivot always splits array in half
  Level 1:  1 array of size n         → n work
  Level 2:  2 arrays of size n/2      → n work
  Level 3:  4 arrays of size n/4      → n work
  ...
  log(n) levels, n work each = O(n log n) ✓

WORST CASE: Pivot is always the smallest or largest
  (happens with sorted array + last-element pivot)

  [1, 2, 3, 4, 5]  pivot=5
  []  [5]  [1,2,3,4]  → unbalanced!
          pivot=4
          []  [4]  [1,2,3]  → unbalanced again!

  n levels, n work each = O(n²) ✗

FIX: Pick pivot RANDOMLY or use median-of-three
```

---

## Time Complexity Table

| Case | Time | When |
|------|------|------|
| Best | O(n log n) | Pivot always splits evenly |
| Average | O(n log n) | Random data |
| Worst | O(n²) | Already sorted + bad pivot choice |
| Space | O(log n) | Recursion call stack |

---

## Quick Sort vs Merge Sort

```
Quick Sort:                Merge Sort:
+ Faster in practice       + Guaranteed O(n log n)
+ Works IN PLACE           + Stable sort
- Worst case O(n²)         - Needs O(n) extra memory
- Not stable               - Slightly slower in practice

Java uses Quick Sort for primitive arrays (int[], double[])
Java uses Merge Sort for object arrays (Integer[], String[])
```

---

## Key Takeaways

1. Pick a **pivot**, put smalls left, bigs right, pivot is **locked in place**
2. Repeat recursively on both sides
3. Average **O(n log n)** — very fast in practice
4. Worst case **O(n²)** — avoid by randomizing the pivot
5. **In-place** — no extra arrays needed (unlike merge sort)
