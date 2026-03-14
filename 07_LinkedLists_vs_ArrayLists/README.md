# LinkedLists vs ArrayLists

## What Is the Difference?

Both hold an ordered list of elements. Both implement the same `List` interface
in Java. But under the hood, they store data in completely different ways.

Think of it like two different types of parking lots:

```
ARRAYLIST = A parking garage (contiguous, numbered floors)
  You can say "Go to level 3, spot 47" and get there instantly.
  But if you want to add a car in the MIDDLE, every car after it
  must physically move one spot to make room. Slow!

LINKEDLIST = A treasure hunt (scattered, each clue leads to next)
  Each node says "I am here, and the next node is over THERE."
  To find item #47, you must follow 47 clues. Slow random access.
  But adding at the front? Just create a new clue pointing to the
  old first clue. Super fast!
```

---

## Memory Layout Diagram

```
ARRAYLIST (contiguous memory block):

Memory address: 100  101  102  103  104  105  106  107
                +----+----+----+----+----+----+----+----+
                | A  | B  | C  | D  |    |    |    |    |
                +----+----+----+----+----+----+----+----+
                 [0]  [1]  [2]  [3]  <-- indices

  Elements sit NEXT TO EACH OTHER in memory.
  To find index 2: start + 2 = address 102. INSTANT.
  Unused slots reserved for future elements.


LINKEDLIST (nodes scattered in memory):

  Memory                         Memory                Memory
  address 304                    address 891           address 047
  +--------+------+              +--------+------+     +--------+------+
  |  "A"   | 891 -+---> . . . ->|  "B"   | 047 -+---->|  "C"   | 512 -+-->...
  +--------+------+              +--------+------+     +--------+------+
   data    next ptr               data    next ptr       data    next ptr

  Head --> [A|*] --> [B|*] --> [C|*] --> [D|null]
            |          |          |
            |          |          +-- "next" pointer (memory address of next node)
            |          +-- each node is a separate object, anywhere in memory
            +-- LinkedList only stores a reference to the first node (Head)

  To reach "C": start at Head -> follow A's pointer -> follow B's pointer -> arrive at C.
  Must traverse the chain. No shortcuts.
```

---

## Operation-by-Operation Comparison

### get(index) — Random Access

```
ARRAYLIST get(2):
  [A][B][C][D]
         ^
  Jump straight to index 2. ONE step. O(1).

LINKEDLIST get(2):
  Head -> [A] -> [B] -> [C]
                         ^
  Must traverse: A -> B -> C. Three steps. O(n).
  For index 999,999: must traverse 999,999 nodes!
```

### add to FRONT

```
ARRAYLIST add("X") at front:
  BEFORE:   [A][B][C][D][ ]

  Shift D right:  [A][B][C][ ][D]
  Shift C right:  [A][B][ ][C][D]
  Shift B right:  [A][ ][B][C][D]
  Shift A right:  [ ][A][B][C][D]
  Place X:        [X][A][B][C][D]

  Every element shifts. O(n). SLOW for large lists.

LINKEDLIST addFirst("X"):
  BEFORE:  Head -> [A] -> [B] -> [C]

  Step 1: Create new node [X]
  Step 2: Point X's next to the old Head (A)
  Step 3: Update Head to point to X

  AFTER:   Head -> [X] -> [A] -> [B] -> [C]

  Only 3 pointer updates, regardless of list size. O(1). FAST!
```

### add to END

```
ARRAYLIST add("X") to end:
  [A][B][C][D][ ]
                ^-- just place X here
  AFTER: [A][B][C][D][X]
  O(1) amortized. Fast (unless resize needed).

LINKEDLIST addLast("X"):
  Head -> [A] -> [B] -> [C] -> null

  LinkedList also stores a TAIL pointer:
  Tail -----------------------------------------> [C]

  Step 1: Create [X]
  Step 2: Point [C]'s next to [X]
  Step 3: Update Tail to [X]

  Head -> [A] -> [B] -> [C] -> [X] -> null
                                ^-- Tail
  O(1). Fast.
```

### add to MIDDLE

```
Both require O(n) — but for different reasons:

ARRAYLIST: Must shift elements to make room. O(n) for shifting.
LINKEDLIST: Must traverse to find the position. O(n) for traversal.
            Then the actual link update is O(1).
```

### remove from FRONT

```
ARRAYLIST removeFirst():
  [A][B][C][D]
  Remove A -> shift B, C, D left
  [B][C][D][ ]
  O(n). Every element moves.

LINKEDLIST removeFirst():
  Head -> [A] -> [B] -> [C]
  Head now points to [B]. Done.
  Head -> [B] -> [C]
  O(1). Just update the Head pointer.
```

---

## Side-by-Side Performance Table

| Operation | ArrayList | LinkedList | Winner |
|-----------|-----------|------------|--------|
| `get(i)` random access | O(1) | O(n) | ArrayList |
| `add` to end | O(1) amortized | O(1) | Tie |
| `add` to front | O(n) | O(1) | LinkedList |
| `add` to middle | O(n) | O(n) | Tie |
| `remove` from front | O(n) | O(1) | LinkedList |
| `remove` from end | O(1) | O(1) | Tie |
| `remove` from middle | O(n) | O(n) | Tie |
| Memory per element | Less (just data) | More (data + pointer) | ArrayList |
| Cache performance | Excellent | Poor | ArrayList |
| Works as Queue | Poor | Excellent | LinkedList |

---

## When to Use Which

```
+------------------------------+------------------------------+
|  USE ARRAYLIST WHEN...       |  USE LINKEDLIST WHEN...      |
+------------------------------+------------------------------+
| You frequently READ by index | You frequently INSERT or     |
| e.g., students.get(42)       | DELETE at the FRONT          |
|                              |                              |
| You mostly add/remove from   | You are using it as a Queue  |
| the END of the list          | (addLast / removeFirst)      |
|                              |                              |
| Memory efficiency matters    | You never need random access |
|                              |                              |
| Cache performance matters    | You need a Deque             |
| (CPU cache loves contiguous  | (double-ended queue)         |
| memory)                      |                              |
+------------------------------+------------------------------+

IN DOUBT? Use ArrayList. It wins the majority of real-world cases.
```

---

## Code Example

```java
// Queue of jobs: use LinkedList!
// addLast() for enqueue   -> O(1)
// removeFirst() for dequeue -> O(1)
LinkedList<String> jobQueue = new LinkedList<>();
jobQueue.addLast("Job A");
jobQueue.addLast("Job B");
String next = jobQueue.removeFirst();  // "Job A"

// List of students sorted by grade: use ArrayList!
// get(i) to access any student -> O(1)
ArrayList<String> students = new ArrayList<>();
students.add("Alice");
students.add("Bob");
String third = students.get(2);  // instant
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. SAME interface, VERY different performance           |
|     Both are List<T> but internally worlds apart         |
|                                                          |
|  2. ArrayList = contiguous memory                        |
|     Random access O(1). Middle insert/remove O(n).       |
|                                                          |
|  3. LinkedList = chain of nodes with pointers            |
|     Front insert/remove O(1). Random access O(n).        |
|                                                          |
|  4. ArrayList uses LESS memory per element               |
|     LinkedList stores an extra "next" pointer per node   |
|                                                          |
|  5. ArrayList is cache-friendly (faster in practice)     |
|     RAM reads contiguous blocks — arrays benefit most    |
|                                                          |
|  6. Default choice: ArrayList                            |
|     Switch to LinkedList only when front ops dominate    |
+----------------------------------------------------------+
```
