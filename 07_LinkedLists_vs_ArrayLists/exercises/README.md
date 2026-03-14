# LinkedList vs ArrayList Exercises

## Exercise 1: Choose the Right Structure

For each scenario, decide whether ArrayList or LinkedList is the better choice and explain why.

**Scenarios:**
- Text editor where users frequently insert/delete characters at the cursor position
- Student records where you often look up a student by their index/ID number

---

## Exercise 2: Text Buffer Simulation

Implement a simple text buffer using a `LinkedList<Character>`.

- `typeText(buffer, text)` — append each character to the end
- `backspace(buffer, count)` — remove the last `count` characters

**Example:**
```
typeText("Hello")  -> buffer: H,e,l,l,o
backspace(2)       -> buffer: H,e,l
typeText("p!")     -> buffer: H,e,l,p,!
toString()         -> "Help!"
```

**Why LinkedList?** `addLast()` and `removeLast()` are both O(1).

---

## Exercise 3: Benchmark

Write a benchmark that times:
1. `n` insertions at index 0 for ArrayList
2. `n` `addFirst()` calls for LinkedList

Print both times. Explain why one is significantly faster.

**Expected outcome:**
- LinkedList should be much faster for front insertions
- ArrayList must shift ALL existing elements right on each insert

---

## How to Run

```
cd /home/adil/DT&A/07_LinkedLists_vs_ArrayLists/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
