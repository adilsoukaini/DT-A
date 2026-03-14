# Priority Queues

## What Is a Priority Queue?

Imagine a hospital emergency room.

Patients arrive throughout the day. A regular queue (FIFO) would serve them
in order of arrival — but that would be dangerous. A patient with a broken
finger should NOT be treated before someone having a heart attack just because
they arrived first.

A **Priority Queue** serves elements based on **priority**, not arrival order.
The highest-priority item always comes out first.

```
REGULAR QUEUE (First In, First Out):
  Arrive: Bob(finger), Alice(heart), Carol(cold)
  Served: Bob -> Alice -> Carol    (arrival order)

PRIORITY QUEUE (Highest Priority First):
  Arrive: Bob(p=3), Alice(p=1), Carol(p=4)
  Served: Alice(p=1) -> Bob(p=3) -> Carol(p=4)
         ^-- lowest number = most urgent
```

---

## How Is It Stored? The Binary Min-Heap

Internally, a Priority Queue uses a data structure called a **Binary Min-Heap**
— a tree where every parent is SMALLER than its children.

```
        Min-Heap with values [1, 3, 2, 5, 4, 6]:

                   [ 1 ]           <-- Root is ALWAYS the smallest
                  /     \
               [ 3 ]   [ 2 ]
               / \     /
            [ 5 ][ 4 ][ 6 ]

  RULE: Every parent <= both its children.
  This means: the ROOT is always the minimum value.

  Stored in an array as:  [1, 3, 2, 5, 4, 6]
  Index:                   0  1  2  3  4  5

  Parent of index i  = (i - 1) / 2
  Left child of i    = 2*i + 1
  Right child of i   = 2*i + 2
```

---

## Operation 1: offer(x) — Adding an Element (Bubble Up)

When you add a new element, it starts at the END and then "bubbles up"
to its correct position by swapping with its parent if it is smaller.

**Example: Add 0 to the heap [1, 3, 2, 5, 4, 6]**

```
STEP 1: Place 0 at the end.

                   [ 1 ]
                  /     \
               [ 3 ]   [ 2 ]
               / \     /  \
            [ 5 ][ 4 ][ 6 ][ 0 ]  <-- 0 added here
                              ^
                          NEW NODE

STEP 2: Compare 0 with its parent [ 2 ].
        0 < 2, so SWAP them.

                   [ 1 ]
                  /     \
               [ 3 ]   [ 0 ]       <-- 0 moved up
               / \     /  \
            [ 5 ][ 4 ][ 6 ][ 2 ]   <-- 2 moved down

STEP 3: Compare 0 with its new parent [ 1 ].
        0 < 1, so SWAP them.

                   [ 0 ]           <-- 0 is now root!
                  /     \
               [ 3 ]   [ 1 ]
               / \     /  \
            [ 5 ][ 4 ][ 6 ][ 2 ]

STEP 4: 0 is at the root. No more parent. Done!
        Heap property restored.
```

Bubble-up stops when: the node is at the root, OR its parent is already smaller.

---

## Operation 2: poll() — Removing the Minimum (Bubble Down)

`poll()` always removes the ROOT (the minimum). To keep the heap valid,
we replace the root with the LAST element, then "bubble it down".

**Example: poll() from heap [0, 3, 1, 5, 4, 6, 2]**

```
STEP 1: Save the root [0] to return it.
        Move the LAST element [2] to the root position.

                   [ 2 ]           <-- last element moved to root
                  /     \
               [ 3 ]   [ 1 ]
               / \     /
            [ 5 ][ 4 ][ 6 ]
            (the old last slot is now empty)

STEP 2: Bubble down. Compare [2] with its children [3] and [1].
        Smallest child is [1]. Since 2 > 1, SWAP [2] and [1].

                   [ 1 ]           <-- 1 moved up
                  /     \
               [ 3 ]   [ 2 ]       <-- 2 moved down
               / \     /
            [ 5 ][ 4 ][ 6 ]

STEP 3: Compare [2] with its children [6]. Since 2 < 6, STOP.
        Heap property is restored!

                   [ 1 ]
                  /     \
               [ 3 ]   [ 2 ]
               / \     /
            [ 5 ][ 4 ][ 6 ]

  poll() returned: 0
```

Bubble-down stops when: no children exist, OR both children are larger.

---

## Min-Heap vs Max-Heap

```
MIN-HEAP: Parent is always SMALLER than children.
          Root = minimum element.
          poll() returns the SMALLEST.

                   [ 1 ]
                  /     \
               [ 3 ]   [ 2 ]
               / \
            [ 5 ][ 4 ]

MAX-HEAP: Parent is always LARGER than children.
          Root = maximum element.
          poll() returns the LARGEST.

                   [ 9 ]
                  /     \
               [ 7 ]   [ 8 ]
               / \
            [ 2 ][ 5 ]

In Java:
  Min-heap (default):  PriorityQueue<Integer> pq = new PriorityQueue<>();
  Max-heap:            PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
```

---

## Step-by-Step: Building a Heap by Inserting 5, 3, 8, 1

```
Start: empty heap

Insert 5:
  [ 5 ]               No parent to compare. Done.

Insert 3:
  [ 5 ]               Place 3 to the right.
  /
[ 3 ]  ... wait, let's draw it correctly:

  [ 5 ]
  /
[ 3 ]

  Compare 3 with parent 5. Since 3 < 5, SWAP.

  [ 3 ]
  /
[ 5 ]

Insert 8:
  [ 3 ]
  /   \
[ 5 ] [ 8 ]

  Compare 8 with parent 3. Since 8 > 3, NO swap. Done.

  [ 3 ]
  /   \
[ 5 ] [ 8 ]

Insert 1:
  [ 3 ]
  /   \
[ 5 ] [ 8 ]
/
[ 1 ]

  Compare 1 with parent 5. Since 1 < 5, SWAP.

  [ 3 ]
  /   \
[ 1 ] [ 8 ]
/
[ 5 ]

  Compare 1 with parent 3. Since 1 < 3, SWAP.

  [ 1 ]
  /   \
[ 3 ] [ 8 ]
/
[ 5 ]

  1 is at root. Done!
  Final heap: root = 1 (the minimum)
```

---

## Core Operations Summary

| Operation | What It Does | Time Complexity |
|-----------|-------------|-----------------|
| `offer(x)` | Add x, bubble up | O(log n) |
| `poll()` | Remove & return min, bubble down | O(log n) |
| `peek()` | See the min without removing | O(1) |
| `size()` | How many elements | O(1) |
| `isEmpty()` | Check if empty | O(1) |

**Why O(log n)?** The tree has log n levels. Bubble up/down travels at most
one path from leaf to root (or root to leaf), which is at most log n steps.

---

## Real-World Uses

```
+------------------------------------------------------+
|  Hospital ER:  Serve most critical patient first     |
|                                                      |
|  CPU Scheduler: Give CPU time to highest-priority    |
|                 process first                        |
|                                                      |
|  Dijkstra's Algorithm: Always expand the closest     |
|                        unvisited node next           |
|                                                      |
|  Event Simulation: Process events in               |
|                    chronological order               |
|                                                      |
|  Huffman Coding: Build compression trees by always   |
|                  merging the two smallest frequencies|
|                                                      |
|  K Largest Elements: Use a min-heap of size K;       |
|                      it holds the K largest seen     |
+------------------------------------------------------+
```

---

## Key Takeaways

```
+-----------------------------------------------------+
|  1. Not FIFO — priority beats arrival order         |
|                                                     |
|  2. Backed by a binary heap tree                    |
|     Visually a tree; stored as a flat array         |
|                                                     |
|  3. Insert = add at end, bubble UP     O(log n)     |
|     Remove = take root, bubble DOWN    O(log n)     |
|     Peek   = just look at root         O(1)         |
|                                                     |
|  4. Java default = MIN-heap (smallest out first)    |
|     Use Collections.reverseOrder() for max-heap     |
|                                                     |
|  5. The heap is NOT fully sorted —                  |
|     it only guarantees root is min/max              |
+-----------------------------------------------------+
```
