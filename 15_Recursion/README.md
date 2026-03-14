# Recursion

## What is Recursion?

A function that **calls itself** to solve a smaller version of the same problem.

**Analogy:** Imagine you're standing in a line of people and you want to know what position you're in. You can't see to the front. So you ask the person in front of you. They ask the person in front of them. This keeps going until the FIRST person says "I'm #1." Then everyone counts back: "I'm #2", "I'm #3", all the way back to you.

Every recursive function needs exactly **two things**:
1. **Base case** — when to STOP (like the first person saying "I'm #1")
2. **Recursive case** — call yourself with a SMALLER input

---

## Example 1: Factorial

`5! = 5 × 4 × 3 × 2 × 1 = 120`

**The pattern:**
```
5! = 5 × 4!
4! = 4 × 3!
3! = 3 × 2!
2! = 2 × 1!
1! = 1        ← BASE CASE (stop here!)
```

**Step-by-step going DOWN (making calls):**
```
factorial(5)
  └─ calls factorial(4)
       └─ calls factorial(3)
            └─ calls factorial(2)
                 └─ calls factorial(1)
                      └─ returns 1  ← BASE CASE HIT!
```

**Step-by-step going BACK UP (returning values):**
```
factorial(1) = 1
factorial(2) = 2 × 1 = 2
factorial(3) = 3 × 2 = 6
factorial(4) = 4 × 6 = 24
factorial(5) = 5 × 24 = 120  ← final answer!
```

---

## The Call Stack (What's Happening in Memory)

Each function call gets added to a **stack** in memory. When the base case is hit, the stack starts collapsing back.

```
CALLING PHASE (stack grows):
┌─────────────────────┐
│  factorial(1) = ?   │  ← top, base case next
├─────────────────────┤
│  factorial(2) = ?   │
├─────────────────────┤
│  factorial(3) = ?   │
├─────────────────────┤
│  factorial(4) = ?   │
├─────────────────────┤
│  factorial(5) = ?   │  ← bottom, started here
└─────────────────────┘

RETURNING PHASE (stack collapses):
factorial(1) returns 1
  → factorial(2) = 2×1 = 2, returns 2
    → factorial(3) = 3×2 = 6, returns 6
      → factorial(4) = 4×6 = 24, returns 24
        → factorial(5) = 5×24 = 120  ← DONE!
```

---

## Example 2: Counting Down

```
countdown(5)
  prints 5
  calls countdown(4)
    prints 4
    calls countdown(3)
      prints 3
      calls countdown(2)
        prints 2
        calls countdown(1)
          prints 1
          calls countdown(0)
            ← BASE CASE: 0, return (stop!)

Output: 5, 4, 3, 2, 1
```

---

## Example 3: Fibonacci

`fib(n) = fib(n-1) + fib(n-2)`

```
fib(5) branches like a tree:

                fib(5)
              /        \
          fib(4)       fib(3)
         /     \       /    \
      fib(3) fib(2) fib(2) fib(1)
      /   \
   fib(2) fib(1)

Base cases: fib(0)=0, fib(1)=1

Notice: fib(3) is calculated TWICE!
This is why naive recursion is O(2^n) — it repeats work.
Fix: use memoization (cache results you've already computed)
```

---

## The Two Rules of Recursion

```
Rule 1: Always have a BASE CASE
  Without it → infinite loop → StackOverflowError!

  // BROKEN (no base case):
  int broken(int n) {
      return n * broken(n-1);  // calls forever!
  }

  // FIXED:
  int fixed(int n) {
      if (n <= 1) return 1;   // ← base case!
      return n * fixed(n-1);
  }

Rule 2: Each call must get CLOSER to the base case
  If n never reaches the base case, you still overflow.
```

---

## Recursion vs Iteration

```
Factorial iteratively:              Factorial recursively:
int result = 1;                     int factorial(int n) {
for (int i = 1; i <= 5; i++) {          if (n <= 1) return 1;
    result *= i;                         return n * factorial(n-1);
}                                    }
// result = 120                      // factorial(5) = 120

Both produce the same answer.
Recursion is often shorter and more elegant.
Iteration is often faster (no call stack overhead).
```

---

## Time Complexity

| Problem | Complexity | Why |
|---------|-----------|-----|
| Factorial | O(n) | One call per number |
| Countdown | O(n) | One call per step |
| Fibonacci (naive) | O(2^n) | Branches double each level |
| Binary search (recursive) | O(log n) | Halves each call |

---

## Key Takeaways

1. **Always write the base case FIRST** — it's your exit door
2. Each call must move **closer** to the base case (smaller input)
3. Recursion uses the **call stack** — deep recursion = StackOverflowError
4. Think of recursion as: **"assume the smaller version works, use it"**
5. When you see trees or graphs → recursion is often the natural solution
