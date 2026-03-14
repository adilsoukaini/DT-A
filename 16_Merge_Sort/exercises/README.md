# Merge Sort Exercises

## Exercise 1: Count Inversions

An **inversion** is a pair `(i, j)` where `i < j` but `arr[i] > arr[j]`.

Modify merge sort to count inversions. When merging, every time you take an element from the right subarray before finishing the left, all remaining left elements form inversions with that right element.

**Example:** `[3, 1, 2]` has 2 inversions: `(3,1)` and `(3,2)`

---

## Exercise 2: Sort Descending

Modify the merge step to build a descending result (take the larger element first).

---

## Exercise 3: Merge K Sorted Arrays

Merge multiple sorted arrays into one sorted array. Use repeated pairwise merging.

**Example:** `[1,5,9]`, `[2,6,10]`, `[3,7,11]` -> `[1,2,3,5,6,7,9,10,11]`

## How to Run

```
cd /home/adil/DT&A/16_Merge_Sort/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
