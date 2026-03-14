# Recursion Exercises

## Exercise 1: Power Function

Implement `power(base, exp)` recursively.

**Examples:** `power(2, 10) = 1024`,  `power(3, 4) = 81`

**Hint:** `base^exp = base * base^(exp-1)`, and `base^0 = 1`

---

## Exercise 2: Count Down Then Up

Print: `n, n-1, ..., 1, GO!, 1, 2, ..., n`

**Example for n=3:** `3 2 1 GO! 1 2 3`

**Hint:** Print `n` before the recursive call, and print `n` again after the recursive call returns.

---

## Exercise 3: Palindrome Check

Return `true` if the string reads the same forwards and backwards.

**Examples:** `"racecar"` -> true, `"hello"` -> false

**Algorithm:**
- Base case: length 0 or 1 -> true
- Check: first char == last char, AND middle substring is also a palindrome

---

## How to Run

```
cd /home/adil/DT&A/15_Recursion/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
