# Dynamic Array Exercises

## Exercise 1: Remove Duplicates

**Task:** Remove all duplicate values from an ArrayList, preserving first-occurrence order.

**Example:**
```
Input:  [1, 2, 3, 2, 4, 3, 5, 1]
Output: [1, 2, 3, 4, 5]
```

**Hint:** Use a `HashSet` to track which values you've seen.

---

## Exercise 2: Rotate Right by K

**Task:** Rotate the list right by `k` positions.

**Example:**
```
Input:  [1, 2, 3, 4, 5],  k = 2
Output: [4, 5, 1, 2, 3]
```

**Hint:** Do `k % size` first to handle large k. Then move the last element to the front, k times.

---

## Exercise 3: Two Sum

**Task:** Find two indices `i` and `j` such that `arr[i] + arr[j] == target`.

**Example:**
```
Input:  [2, 7, 11, 15],  target = 9
Output: [0, 1]  (because 2 + 7 = 9)
```

---

## How to Run

```
cd /home/adil/DT&A/06_Dynamic_Arrays/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
