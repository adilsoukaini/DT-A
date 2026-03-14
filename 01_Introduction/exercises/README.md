# Introduction Exercises

## Exercise 1: Find Min and Max

**Task:** Implement `findMin` and `findMax` that return the smallest and largest values in an array.

**Example:**
```
Input:  [64, 25, 12, 22, 11]
Min:    11
Max:    64
```

---

## Exercise 2: Count Occurrences

**Task:** Count how many times a target value appears in an array.

**Example:**
```
Input: [1, 3, 2, 1, 4, 1, 2, 3], target = 1
Output: 3
```

---

## Exercise 3: Reverse Array In-Place

**Task:** Reverse the array without creating a new one. Use two pointers.

**Algorithm:**
```
left = 0, right = last index
while left < right:
    swap arr[left] and arr[right]
    left++
    right--
```

**Example:**
```
Input:  [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]
```

---

## How to Run

```
cd /home/adil/DT&A/01_Introduction/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
