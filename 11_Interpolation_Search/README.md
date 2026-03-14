# Interpolation Search

## What Is Interpolation Search?

Imagine you are looking for the word "Zebra" in a physical dictionary.

Would you open to the MIDDLE of the book (Binary Search)? No! You would open
near the END because Z is close to the end of the alphabet.

**Interpolation Search** does exactly this — it makes a smart estimate of
WHERE the target is likely to be, based on the VALUE of the target relative
to the range of values.

```
BINARY SEARCH: always checks the MIDDLE
  Array: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]
  Target: 90
  First check: index 4 (value 50) <-- middle of array
  Target > 50, search right half.
  Next check: index 7 (value 80)
  Target > 80, search right again.
  Next check: index 8 (value 90). FOUND! (3 steps)

INTERPOLATION SEARCH: estimates WHERE to look
  Array: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]
  Target: 90
  "90 is 80% of the way through range 10 to 100"
  "Array has 10 elements, so look near index 8"
  First check: index 8 (value 90). FOUND! (1 step)
```

---

## The Formula — Explained in Plain English

```
pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])

Let's break this down:

  (target - arr[low])               <-- How far is target from the smallest value?
  ___________________               <-- Divide by the total value range
  (arr[high] - arr[low])            <-- This gives a fraction: 0.0 to 1.0

  * (high - low)                    <-- Scale that fraction to the index range
  + low                             <-- Shift to start from 'low'

EXAMPLE:
  Array: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]
  low=0, arr[low]=10, high=9, arr[high]=100, target=70

  pos = 0 + ((70 - 10) * (9 - 0)) / (100 - 10)
      = 0 + (60 * 9) / 90
      = 0 + 540 / 90
      = 0 + 6
      = 6

  Check index 6: arr[6] = 70. FOUND in 1 step!
```

---

## Step-by-Step Walkthrough

**Array: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]   Target: 30**

```
Index:  [0]  [1]  [2]  [3]  [4]  [5]  [6]  [7]  [8]  [9]
Value:   10   20   30   40   50   60   70   80   90  100

STEP 1: Calculate estimated position
  low=0, high=9
  arr[low]=10, arr[high]=100
  target=30

  pos = 0 + ((30 - 10) * (9 - 0)) / (100 - 10)
      = 0 + (20 * 9) / 90
      = 0 + 180 / 90
      = 0 + 2
      = 2

  Check index 2: arr[2] = 30 == 30. FOUND! Done in 1 step.

  The formula correctly estimated that 30 is near the START of
  the array because 30 is close to the minimum value 10.
```

**Now let's see a case where it takes multiple steps:**

**Array: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]   Target: 45**

```
Index:  [0]  [1]  [2]  [3]  [4]  [5]  [6]  [7]  [8]  [9]
Value:   10   20   30   40   50   60   70   80   90  100

STEP 1: Estimate position
  pos = 0 + ((45 - 10) * (9 - 0)) / (100 - 10)
      = 0 + (35 * 9) / 90
      = 0 + 315 / 90
      = 0 + 3.5
      = 3   (rounded down)

  Check index 3: arr[3] = 40.
  Is 40 == 45?  NO.
  Is 40 < 45?   YES.  So target is to the RIGHT.
  Update: low = 3 + 1 = 4

STEP 2: New range is indices 4 to 9
  low=4, high=9
  arr[low]=50, arr[high]=100

  pos = 4 + ((45 - 50) * (9 - 4)) / (100 - 50)
      = 4 + (-5 * 5) / 50
      = 4 + (-25) / 50
      = 4 + (-0.5)
      = 3.5  -> 3

  But wait, pos=3 is LESS than low=4. This means 45 is not in array!

  Result: return -1 (not found)
  (45 is between 40 and 50 but the array jumps from 40 to 50)
```

---

## Visualizing the "Smart Guess"

```
Uniform array: [10, 20, 30, 40, 50, 60, 70, 80, 90, 100]

Binary Search probes:          Interpolation Search probes:

For target=90:                 For target=90:
  |                              |
  |    10 20 30 40 50 60 70 80 90 100
  |    ^-----------^-----------^            Binary: 3 probes
  |                             ^           Interpolation: 1 probe
  |
  Probes: middle -> right-middle -> found

For target=15:
  Binary:        probes index 4 (50), then 1 (20), then 0 (10), then...
  Interpolation: 15 is 5.5% of range, probes near index 0 directly
```

---

## Uniform vs Skewed Distribution

Interpolation Search assumes values are EVENLY SPREAD.

```
GOOD (uniform — values evenly spaced):
  [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]    <-- diff always 1
  [10, 20, 30, 40, 50, ...]           <-- diff always 10
  [1, 100, 200, 301, 400, ...]        <-- roughly even
  -> O(log log n) performance!

BAD (skewed — values clustered):
  [1, 2, 3, 4, 5, 1000, 1001, 1002]  <-- big jump in middle
  [1, 2, 4, 8, 16, 32, 64, ...]      <-- exponential, not uniform
  -> Formula gives bad estimates
  -> Degrades to O(n) in worst case
```

---

## Binary Search vs Interpolation Search Comparison

```
+---------------------------+------------------+----------------------+
|  Property                 | Binary Search    | Interpolation Search |
+---------------------------+------------------+----------------------+
| Requires sorted array     | YES              | YES                  |
| Probe strategy            | Always MIDDLE    | Estimates position   |
| Best case                 | O(1)             | O(1)                 |
| Average case (uniform)    | O(log n)         | O(log log n)         |
| Worst case                | O(log n)         | O(n)                 |
| Works on skewed data      | YES              | Poorly               |
| Implementation complexity | Simple           | More complex         |
+---------------------------+------------------+----------------------+

For n = 1,000,000:
  Binary Search:        ~20 probes
  Interpolation Search: ~4 probes (if uniform data)
```

---

## When to Use

```
+-----------------------------------------------+
|  USE Interpolation Search when:               |
|                                               |
|  - Data is SORTED                             |
|  - Values are UNIFORMLY distributed           |
|    (evenly spaced, like sequential IDs,       |
|     dates at regular intervals, prices        |
|     in a narrow range)                        |
|  - Dataset is LARGE (benefit is significant)  |
+-----------------------------------------------+

+-----------------------------------------------+
|  DON'T use when:                              |
|                                               |
|  - Data is not sorted                         |
|  - Values are clustered or follow a power law |
|  - Dataset is small (binary search is fine)   |
|  - You are not sure about distribution        |
|    -> use binary search to be safe            |
+-----------------------------------------------+
```

---

## Time Complexity Summary

| Case | Time | When |
|------|------|------|
| Best case | O(1) | Target is estimated exactly on first try |
| Average case (uniform) | O(log log n) | Evenly distributed values |
| Worst case (skewed) | O(n) | Exponential or highly clustered data |
| Space | O(1) | Only a few variables used |

---

## Key Takeaways

```
+-------------------------------------------------------------+
|  1. Like binary search but SMARTER about where to look     |
|     Uses value of target to estimate its likely position    |
|                                                             |
|  2. Works only on SORTED arrays                             |
|                                                             |
|  3. O(log log n) average for uniform data                   |
|     For n=1,000,000: only ~4 steps vs 20 for binary!        |
|                                                             |
|  4. Can degrade to O(n) on non-uniform data                 |
|     Binary search's O(log n) is safer and more predictable  |
|                                                             |
|  5. The formula: pos = low + (target-arr[low])              |
|                           * (high-low)                      |
|                           / (arr[high]-arr[low])            |
|     Proportional estimate of where target sits in range     |
+-------------------------------------------------------------+
```
