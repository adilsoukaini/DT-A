# Insertion Sort Exercises

## Exercise 1: Sort Descending

Change the comparison to sort in descending order.

**Example:** `[3,1,4,1,5,9]` -> `[9,5,4,3,1,1]`

---

## Exercise 2: Sort Strings Alphabetically

Adapt insertion sort for a `String[]` using `compareTo()`.

**Example:** `["banana","apple","cherry","date"]` -> `["apple","banana","cherry","date"]`

---

## Exercise 3: Binary Insertion Sort

Use **binary search** to find the insertion position within the sorted sub-array. This reduces comparisons from O(n) to O(log n) per element.

**Note:** Total complexity is still O(n^2) because shifting is still needed. The win is in fewer comparisons.

---

## How to Run

```
cd /home/adil/DT&A/14_Insertion_Sort/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
