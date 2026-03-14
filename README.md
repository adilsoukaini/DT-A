# Data Structures and Algorithms Course

A complete, hands-on DSA course in Java. Each section contains a sandbox to experiment in, a full solution with explanations, a concept README, and exercises with solutions.

---

## How to Use This Course

Each section folder contains:

```
SectionName/
  Sandbox.java        <- Start here! Experiment and run code
  Solution.java       <- Full working implementation with explanations
  README.md           <- Concept overview with ASCII diagrams
  exercises/
    ExerciseSandbox.java  <- TODO stubs for you to implement
    ExerciseSolution.java <- Complete solutions for exercises
    README.md             <- Exercise instructions and examples
```

### Running any file:

```bash
cd /home/adil/DT&A/02_Stacks
javac Sandbox.java && java Sandbox
javac Solution.java && java Solution
```

---

## Course Sections

| # | Section | Topic | Key Concept |
|---|---------|-------|-------------|
| 01 | Introduction | Why DSA? | Data structures + algorithms = software |
| 02 | Stacks | LIFO structure | push/pop/peek, undo, brackets |
| 03 | Queues | FIFO structure | offer/poll, printer, BFS |
| 04 | Priority Queues | Ordered by priority | Min-heap, max-heap, task scheduling |
| 05 | Linked Lists | Node chains | Pointers, dynamic size |
| 06 | Dynamic Arrays | Auto-resizing array | ArrayList, doubling strategy |
| 07 | LinkedLists vs ArrayLists | Performance comparison | When to use which |
| 08 | Big-O Notation | Algorithm efficiency | O(1), O(n), O(n^2), O(log n) |
| 09 | Linear Search | Scan every element | O(n), works on unsorted |
| 10 | Binary Search | Halve search space | O(log n), requires sorted |
| 11 | Interpolation Search | Estimate position | O(log log n) for uniform data |
| 12 | Bubble Sort | Swap adjacent pairs | O(n^2), simple |
| 13 | Selection Sort | Find and place minimum | O(n^2), few swaps |
| 14 | Insertion Sort | Build sorted sub-array | O(n) best case, good for nearly sorted |
| 15 | Recursion | Self-calling functions | Base case + recursive case |
| 16 | Merge Sort | Divide and conquer | O(n log n) always, stable |
| 17 | Quick Sort | Pivot partitioning | O(n log n) average, in-place |
| 18 | Hash Tables | Key-value with hashing | O(1) average lookup |
| 19 | Graphs Intro | Nodes and edges | Directed, undirected, weighted |
| 20 | Adjacency Matrix | 2D array graph | O(1) edge check, O(V^2) space |
| 21 | Adjacency List | List of neighbors | O(V+E) space, standard choice |
| 22 | Depth First Search | Go deep first | Stack-based, cycle detection |
| 23 | Breadth First Search | Go wide first | Queue-based, shortest path |
| 24 | Tree Data Structure | Hierarchical nodes | Root, leaves, height |
| 25 | Binary Search Tree | Ordered binary tree | O(log n) search/insert |
| 26 | Tree Traversal | Visit every node | In/Pre/Post/Level order |
| 27 | Calculate Execution Time | Benchmark code | System.nanoTime(), JIT warmup |

---

## Learning Path

### Beginner (start here)
1. `01_Introduction` — understand what DSA is
2. `08_Big_O_Notation` — understand efficiency
3. `02_Stacks` + `03_Queues` — fundamental structures
4. `09_Linear_Search` — simplest algorithm

### Intermediate
5. `05_Linked_Lists` + `06_Dynamic_Arrays` — core structures
6. `10_Binary_Search` — O(log n) magic
7. `12_Bubble_Sort` through `14_Insertion_Sort` — sorting basics
8. `15_Recursion` — key technique for everything that follows

### Advanced
9. `16_Merge_Sort` + `17_Quick_Sort` — efficient sorting
10. `18_Hash_Tables` — the O(1) lookup power tool
11. `19_Graphs_Intro` through `23_BFS` — graph algorithms
12. `24_Trees` through `26_Tree_Traversal` — hierarchical structures
13. `27_Calculate_Execution_Time` — verify your understanding

---

## Big-O Quick Reference

```
O(1)       - Constant   - Array index, HashMap.get()
O(log n)   - Log        - Binary search, BST operations
O(n)       - Linear     - Linear search, array scan
O(n log n) - Linearithmic - Merge sort, Quick sort (avg)
O(n^2)     - Quadratic  - Bubble/Selection/Insertion sort
O(2^n)     - Exponential - Naive recursion (fib)
```

---

## Quick Compile and Run

```bash
# Any section:
cd /home/adil/DT&A/<section>
javac Sandbox.java && java Sandbox
javac Solution.java && java Solution

# Exercises:
cd /home/adil/DT&A/<section>/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
