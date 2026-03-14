# DFS Exercises

## Exercise 1: Count Reachable Nodes

Count how many nodes are reachable from a starting node using DFS. Return the size of the visited set after traversal.

---

## Exercise 2: Path Exists

Return true if any path exists from `start` to `end`. DFS naturally explores all possible paths.

---

## Exercise 3: Cycle Detection

Detect if an undirected graph has a cycle. A cycle exists when DFS reaches an already-visited node that is NOT the immediate parent of the current node.

**Algorithm:** DFS with a `parent` parameter. If you encounter a visited neighbor that isn't your parent, it's a back edge — a cycle!

## How to Run

```
cd /home/adil/DT&A/22_Depth_First_Search/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
