# Quick Sort Exercises

## Exercise 1: Quick Select

Find the **Kth smallest** element in **O(n) average** time using the partition logic.

Key: After partitioning, if `pivotIndex == k-1`, you found it. Otherwise recurse into only one side.

**Example:** `[7,10,4,3,20,15]`, k=3 -> 7 (the 3rd smallest value)

---

## Exercise 2: Three-Way Partition (Dutch National Flag)

Sort an array containing only 0s, 1s, and 2s in a single pass using three pointers.

**Algorithm:**
```
lo=0, mid=0, hi=n-1
while mid <= hi:
    arr[mid]==0: swap(lo,mid); lo++; mid++
    arr[mid]==1: mid++
    arr[mid]==2: swap(mid,hi); hi-- (DON'T mid++)
```

---

## Exercise 3: Randomized Quick Sort

Implement quick sort with a **random pivot** selection before each partition. Swap a random element in range [low, high] with arr[high] before partitioning.

---

## How to Run

```
cd /home/adil/DT&A/17_Quick_Sort/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
