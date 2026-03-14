# Introduction to Data Structures and Algorithms

## What Is This Course About?

Imagine your kitchen.

In a **messy kitchen**, pots are stacked randomly, spices are in no order, and
every time you cook you spend 10 minutes just looking for the right tool.

In an **organized kitchen**, pots hang by size, spices are alphabetical, and
everything you need is exactly where you expect it.

**Data Structures** are the organization system for your data.
**Algorithms** are the step-by-step recipes for doing something with it.

Together, they are the reason some programs run in a blink and others freeze
your computer.

---

## Why Does It Matter? A Real Example

```
PROBLEM: Find a name in 1,000,000 contacts.

+---------------------------------------------------------------+
|  Approach A: No organization (Linear Search)                  |
|                                                               |
|  [Alice][Bob][Carol]...[Zara]                                 |
|    ^                                                          |
|    Check Alice? No.                                           |
|          Check Bob? No.                                       |
|                Check Carol? No.                               |
|                        ...1,000,000 checks later...           |
|                                              Found Zara!       |
|                                                               |
|  Up to 1,000,000 comparisons.                                 |
+---------------------------------------------------------------+

+---------------------------------------------------------------+
|  Approach B: Sorted + Binary Search                           |
|                                                               |
|  Step 1: Open at middle (M).  Name > M? Search right half.   |
|  Step 2: Open at new middle. Name > M? Search right half.    |
|  Step 3: Repeat...                                            |
|                                                               |
|  [A...][G...][M...][S...][Z...]                               |
|                 ^                                             |
|              Check M? Target > M, discard left half.         |
|                         [S...][T...][U...][Z...]              |
|                             ^                                 |
|              Check S? Target < S, discard right half.        |
|  ... done in ~20 steps!                                       |
|                                                               |
|  At most 20 comparisons for 1,000,000 items.                  |
+---------------------------------------------------------------+

     That is a 50,000x speed difference!
```

The right data structure and algorithm can turn the **impossible into instant**.

---

## The Two Pillars

```
+=======================+     +==========================+
|    DATA STRUCTURES    |     |       ALGORITHMS         |
|  "How is data stored?"|     | "How is data processed?" |
+=======================+     +==========================+
|                       |     |                          |
| Array                 |     | Searching                |
| [1][2][3][4]          |     |   Linear, Binary,        |
|                       |     |   Interpolation          |
| Stack (LIFO)          |     |                          |
|   | 4 |  <- top       |     | Sorting                  |
|   | 3 |               |     |   Bubble, Merge,         |
|   | 2 |               |     |   Quick, Heap            |
|   | 1 |               |     |                          |
|                       |     | Graph Traversal          |
| Queue (FIFO)          |     |   DFS, BFS               |
| front->[A][B][C]->back|     |                          |
|                       |     | Recursion                |
| Linked List           |     |   Divide & Conquer       |
| [A]->[B]->[C]->null   |     |                          |
|                       |     | Dynamic Programming      |
| Tree                  |     |   Memoization, Tabulation|
|      [root]           |     |                          |
|     /      \          |     |                          |
|  [left]  [right]      |     |                          |
|                       |     |                          |
| Hash Table            |     |                          |
| key -> [bucket]       |     |                          |
+=======================+     +==========================+
```

---

## Course Roadmap

```
+-------------------------------------------------------------------+
|                   YOUR LEARNING PATH                              |
+-------------------------------------------------------------------+
|                                                                   |
|  FOUNDATION                                                       |
|  +----------+  +----------+  +----------+  +----------+          |
|  |01 Intro  |->|02 Stacks |->|03 Queues |->|04 Priority|         |
|  |          |  |LIFO      |  |FIFO      |  |Queues    |          |
|  +----------+  +----------+  +----------+  +----------+          |
|                                                  |                |
|  LINEAR DATA STRUCTURES                          v                |
|  +----------+  +----------+  +----------+  +----------+          |
|  |08 Big-O  |<-|07 List   |<-|06 Dynamic|<-|05 Linked |         |
|  |Notation  |  |Compare   |  |Arrays    |  |Lists     |          |
|  +----------+  +----------+  +----------+  +----------+          |
|       |                                                           |
|  SEARCHING                                                        |
|  +----------+  +----------+  +----------+                        |
|  |09 Linear |->|10 Binary |->|11 Interp.|                        |
|  |Search    |  |Search    |  |Search    |                        |
|  +----------+  +----------+  +----------+                        |
|                                   |                               |
|  SORTING                          v                               |
|  +----------+  +----------+  +----------+  +----------+          |
|  |12 Bubble |->|13 Select.|->|14 Insert.|->|15 Recurse|          |
|  |Sort      |  |Sort      |  |Sort      |  |          |          |
|  +----------+  +----------+  +----------+  +----------+          |
|                                                  |                |
|  +----------+  +----------+                      v                |
|  |17 Quick  |<-|16 Merge  |              +----------+            |
|  |Sort      |  |Sort      |              |18 Hash   |            |
|  +----------+  +----------+              |Tables    |            |
|                                          +----------+            |
|  GRAPHS & TREES                                                   |
|  +----------+  +----------+  +----------+  +----------+          |
|  |19 Graphs |->|20 Adj.   |->|21 Adj.   |->|22-23 BFS/|         |
|  |Intro     |  |Matrix    |  |List      |  |DFS       |          |
|  +----------+  +----------+  +----------+  +----------+          |
|                                                  |                |
|  +----------+  +----------+  +----------+        v                |
|  |24 Trees  |->|25 BST    |->|26 BST    |  +----------+          |
|  |Intro     |  |Insert    |  |Remove    |  |27 Measure|          |
|  +----------+  +----------+  +----------+  |Time      |          |
|                                             +----------+          |
+-------------------------------------------------------------------+
```

---

## What You'll Learn

| # | Topic | Real-World Use | Why It Matters |
|---|-------|---------------|----------------|
| 01 | Introduction | Foundation concepts | The "why" behind everything |
| 02 | Stacks | Undo/redo, back button | LIFO ordering |
| 03 | Queues | Printer queue, checkout line | FIFO ordering |
| 04 | Priority Queues | Hospital ER, Dijkstra's algo | Ordered by importance |
| 05 | Linked Lists | Music playlists, browser history | Dynamic memory |
| 06 | Dynamic Arrays | Flexible lists in any language | Auto-resizing storage |
| 07 | LinkedList vs ArrayList | Picking the right tool | Performance trade-offs |
| 08 | Big-O Notation | Measuring efficiency | Language of algorithms |
| 09-11 | Searching | Ctrl+F, database lookup | Finding data fast |
| 12-17 | Sorting | Spreadsheet sort, rankings | Ordering data |
| 15 | Recursion | File systems, parsing | Elegant solutions |
| 18 | Hash Tables | Python dicts, Java HashMaps | Near-instant lookup |
| 19-23 | Graphs | Google Maps, social networks | Modeling relationships |
| 24-26 | Trees | File folders, HTML DOM | Hierarchical data |
| 27 | Execution Time | Benchmarking | Prove your code is fast |

---

## The Big Picture: How They Connect

```
           "I need to store data"
                    |
         +----------+---------+
         |                    |
    Need order?          Need key->value?
         |                    |
        YES                  YES
         |                    |
   +-----+-----+         +----+----+
   |           |         |        |
  Array    LinkedList  HashMap  TreeMap
   |           |
 Need sort?  Need fast
   |         front ops?
  YES          YES
   |            |
MergeSort    Queue /
QuickSort    Deque


           "I need to find data"
                    |
         +----------+---------+
         |                    |
    Data sorted?          Know the key?
         |                    |
        YES                  YES
         |                    |
   BinarySearch           HashMap.get()
   O(log n)               O(1)
         |
   Very uniform?
         |
        YES
         |
   InterpolationSearch
   O(log log n)
```

---

## Key Takeaways

```
+--------------------------------------------------+
|  THE 4 THINGS TO REMEMBER                        |
|                                                  |
|  1. Data structure choice MATTERS                |
|     Wrong choice = 50,000x slower                |
|                                                  |
|  2. Every algorithm has a cost                   |
|     Measured with Big-O notation                 |
|                                                  |
|  3. There is no single "best" structure          |
|     It depends on what operations you need       |
|                                                  |
|  4. Master the basics first                      |
|     All complex things are built from simple ones|
+--------------------------------------------------+
```
