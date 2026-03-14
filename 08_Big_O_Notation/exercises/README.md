# Big-O Notation Exercises

## Exercise 1: Classify the Code

For each method in ExerciseSandbox.java, determine the Big-O complexity and write it in the comment.

**Methods to classify:**
- `constantTime(arr)` — accesses a single element
- `linearTime(arr)` — has one loop
- `quadraticTime(n)` — has two nested loops
- `logarithmicTime(n)` — divides by 2 each iteration

---

## Exercise 2: Simplify Combined Code

Two sequential loops, each O(n):
```java
for (int i = 0; i < n; i++) { ... }  // O(n)
for (int j = 0; j < n; j++) { ... }  // O(n)
```

What is the final simplified Big-O? (Hint: drop constants!)

---

## Exercise 3: Implement and Compare

Implement both `linearSearch` and `binarySearch`.

After implementing, think about:
- For n = 10: how many steps does each take in the worst case?
- For n = 1,000,000: what's the difference?

---

## Quick Reference

```
O(1)       -> No loop, direct access
O(log n)   -> Halving loop: n /= 2 or n /= 3 etc.
O(n)       -> Single loop over n elements
O(n^2)     -> Nested loop (loop inside a loop)
O(n^3)     -> Triple nested loop
```

## How to Run

```
cd /home/adil/DT&A/08_Big_O_Notation/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
