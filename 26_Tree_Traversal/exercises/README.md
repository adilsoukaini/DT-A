# Tree Traversal Exercises

## Exercise 1: All Four Traversals

Implement all four traversals: in-order, pre-order, post-order, level-order.

Expected output for the sample tree (1-7):
```
In-order:    1 2 3 4 5 6 7   (sorted!)
Pre-order:   4 2 1 3 6 5 7   (root first)
Post-order:  1 3 2 5 7 6 4   (root last)
Level-order: 4 2 6 1 3 5 7   (level by level)
```

---

## Exercise 2: Reconstruct Tree from Traversals

Given in-order `[1,2,3,4,5,6,7]` and pre-order `[4,2,1,3,6,5,7]`, you can reconstruct the tree:
- Pre-order's first element is always the root: `4`
- Find `4` in in-order: everything left `[1,2,3]` is left subtree, `[5,6,7]` is right
- Recurse on each subtree with corresponding pre-order segments

---

## Exercise 3: Iterative Pre-order

Implement pre-order traversal using an explicit stack (no recursion).

**Algorithm:**
```
push(root)
while stack not empty:
    node = pop()
    print(node)
    push(node.right)   // push right FIRST
    push(node.left)    // push left SECOND (will be processed first)
```

## How to Run

```
cd /home/adil/DT&A/26_Tree_Traversal/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
