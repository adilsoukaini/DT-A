# Interpolation Search Exercises

## Exercise 1: Implement Interpolation Search

Implement `interpolationSearch(int[] arr, int target)` using the formula:
```
pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
```

Test on uniform array `[5, 10, 15, 20, 25, 30, 35, 40, 45, 50]`.

---

## Exercise 2: Count Comparisons

Implement `countComparisons` that returns how many loop iterations are needed. Observe that uniform arrays typically require very few iterations.

---

## Exercise 3: Worst Case Analysis

Test on an exponential array `[1, 2, 4, 8, 16, 32, ...]`. Notice how the formula mis-estimates position because the data isn't uniform. This shows when **not** to use interpolation search.

---

## How to Run

```
cd /home/adil/DT&A/11_Interpolation_Search/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
