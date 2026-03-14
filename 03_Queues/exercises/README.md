# Queue Exercises

## Exercise 1: Hot Potato

**Task:** Simulate the Hot Potato game using a Queue.

**Rules:**
- Players sit in a circle (modeled as a queue)
- The potato is passed `count` times (move front to back `count - 1` times)
- The person at the front after count passes is **eliminated** (poll)
- Repeat until one player remains — that player wins!

**Example:**
```
Players: [Alice, Bob, Charlie, Diana, Eve], count = 4
Pass 4 times from Alice...
  Eliminated: Diana
  Eliminated: ...
  ...
Winner: (last one standing)
```

---

## Exercise 2: Generate Binary Numbers

**Task:** Print binary representations of numbers 1 through `n` using a Queue.

**Algorithm:**
```
Start: queue = ["1"]

Step 1: dequeue "1"  -> print "1",  enqueue "10", "11"
Step 2: dequeue "10" -> print "10", enqueue "100", "101"
Step 3: dequeue "11" -> print "11", enqueue "110", "111"
...
```

**Expected output for n=5:**
```
1
10
11
100
101
```

---

## Exercise 3: Reverse a Queue

**Task:** Reverse the contents of a Queue in-place using a Stack.

**Example:**
```
Input:  [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]
```

**Hint:** A Stack is LIFO — drain the queue into a stack, then drain the stack back into the queue.

---

## How to Run

```
cd /home/adil/DT&A/03_Queues/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
