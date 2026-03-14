# Linked List Exercises

## Exercise 1: Find the Middle Node

**Task:** Implement `findMiddle(Node head)` using the **slow/fast pointer** technique.

**Algorithm (Two Pointers / Tortoise & Hare):**
```
slow pointer moves 1 step at a time
fast pointer moves 2 steps at a time
When fast reaches the end, slow is at the middle
```

**Example:**
```
List: 1 -> 2 -> 3 -> 4 -> 5

slow: 1  fast: 1
slow: 2  fast: 3
slow: 3  fast: 5 (end)

Middle = 3
```

---

## Exercise 2: Detect a Cycle

**Task:** Implement `hasCycle(Node head)` using **Floyd's Cycle Detection Algorithm**.

**Algorithm:**
- Two pointers: `slow` (1 step) and `fast` (2 steps)
- If there's a cycle, fast will eventually lap slow — they will meet
- If fast reaches `null`, there's no cycle

**Example:**
```
No cycle:    1 -> 2 -> 3 -> null   => false
With cycle:  1 -> 2 -> 3 -> 4
                       ^------'   => true (4 points back to 2)
```

---

## Exercise 3: Remove Nth Node From End

**Task:** Implement `removeNthFromEnd(Node head, int n)`.

**Algorithm (Two Pointers):**
- Use a `dummy` node before head
- Advance `first` pointer `n+1` steps ahead
- Move both pointers until `first` is null
- `second` is now just before the target — do `second.next = second.next.next`

**Example:**
```
List: 1 -> 2 -> 3 -> 4 -> 5,  n = 2
Remove 2nd from end (which is 4):
Result: 1 -> 2 -> 3 -> 5
```

---

## How to Run

```
cd /home/adil/DT&A/05_Linked_Lists/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
