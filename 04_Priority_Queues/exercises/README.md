# Priority Queue Exercises

## Exercise 1: Find K Smallest Elements

**Task:** Return the K smallest elements from an array.

**Algorithm:** Use a **max-heap** of size K. For each element, add it; if heap exceeds K, remove the maximum. Whatever remains is the K smallest.

**Example:**
```
Array: [7, 10, 4, 3, 20, 15],  K = 3
Output: [3, 4, 7]
```

---

## Exercise 2: Merge K Sorted Arrays

**Task:** Merge multiple sorted arrays into one sorted array efficiently.

**Algorithm:** Use a min-heap. Seed it with the first element of each array. Repeatedly poll the min, record it, and push the next element from the same array.

**Example:**
```
Input:  [1,4,7], [2,5,8], [3,6,9]
Output: [1, 2, 3, 4, 5, 6, 7, 8, 9]
```

---

## Exercise 3: Sort a Nearly-Sorted Array

**Task:** Sort an array where every element is at most `k` positions from its correct sorted position.

**Algorithm:** Use a min-heap as a sliding window of size `k+1`. The minimum of any k+1 consecutive elements must be the globally correct next element.

**Example:**
```
Input:  [6, 5, 3, 2, 8, 10, 9],  k = 3
Output: [2, 3, 5, 6, 8, 9, 10]
```

---

## How to Run

```
cd /home/adil/DT&A/04_Priority_Queues/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
