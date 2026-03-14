# Bubble Sort Exercises

## Exercise 1: Sort Descending

Modify bubble sort to sort in **descending** order (largest first). Change just one comparison operator.

**Example:** `[3,1,4,1,5,9,2,6]` -> `[9,6,5,4,3,2,1,1]`

---

## Exercise 2: Count Swaps

Return the total number of swaps performed. This gives insight into how "unsorted" the input was.

**Example:** `[5,4,3,2,1]` requires 10 swaps (worst case for n=5).

---

## Exercise 3: Optimized Bubble Sort

Add an early-exit optimization: if no swaps occur in a full pass, the array is already sorted.

Return the number of passes needed. An already-sorted array should only need 1 pass.

**Example:** `[1,2,3,4,5]` -> 1 pass (no swaps -> done!)

## How to Run

```
cd /home/adil/DT&A/12_Bubble_Sort/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
