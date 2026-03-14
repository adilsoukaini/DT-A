# Binary Search Exercises

## Exercise 1: Find First Occurrence

**Task:** In a sorted array with duplicates, find the **first (leftmost)** index of the target.

**Key insight:** When you find the target, don't return immediately — record it and keep searching LEFT.

**Example:**
```
Array: [1, 2, 2, 2, 3, 4, 5]
findFirst(arr, 2) -> 1   (not 2 or 3, even though those also have value 2)
```

---

## Exercise 2: Search in Rotated Sorted Array

**Task:** A sorted array has been rotated. Find the target's index.

**Key insight:** When you split at `mid`, one of the two halves is always normally sorted. Use that to decide which half to search.

**Example:**
```
Original: [1, 3, 5, 7, 9, 11, 13]
Rotated:  [7, 9, 11, 13, 1, 3, 5]

Search for 1 -> index 4
Search for 11 -> index 2
Search for 99 -> -1 (not found)
```

---

## Exercise 3: Count Occurrences

**Task:** Count how many times `target` appears in a sorted array.

**Key insight:** Find the `firstIndex` and `lastIndex` using binary search. Answer = `lastIndex - firstIndex + 1`.

**Example:**
```
Array: [1, 2, 2, 2, 3, 4, 4, 5]
count(arr, 2) -> 3
count(arr, 4) -> 2
count(arr, 6) -> 0
```

---

## How to Run

```
cd /home/adil/DT&A/10_Binary_Search/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
