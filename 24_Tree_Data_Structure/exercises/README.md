# Tree Data Structure Exercises

## Exercise 1: Find Maximum Value

Find the maximum value in a binary tree using recursion.

`max = max(node.data, findMax(left), findMax(right))`

---

## Exercise 2: Sum of Leaf Nodes

Return the sum of all leaf node values only.

A leaf is a node with no children. Use recursion: if leaf, return data; otherwise return leafSum(left) + leafSum(right).

---

## Exercise 3: Mirror the Tree

Swap all left and right children recursively, effectively reflecting the tree.

Before: root.left=2, root.right=3
After:  root.left=3, root.right=2 (and all subtrees also mirrored)

## How to Run

```
cd /home/adil/DT&A/24_Tree_Data_Structure/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
