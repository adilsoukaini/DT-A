# BST Exercises

## Exercise 1: Height of a BST

**Task:** Implement `height(Node node)` that returns the height of the tree.

- A single node has height 1
- An empty tree has height 0
- Height = 1 + max(height of left subtree, height of right subtree)

**Example:**
```
       [50]       <- height 3
      /    \
   [30]    [70]   <- height 2
   /  \
 [20] [40]        <- height 1
```

---

## Exercise 2: Validate a BST

**Task:** Implement `isValidBST(Node node, int min, int max)`.

Every node must satisfy `min < node.data < max`. Propagate bounds as you recurse:
- Going **left**: update `max = node.data`
- Going **right**: update `min = node.data`

**Example:**
```
Valid:         Invalid:
    5               5
   / \             / \
  3   7           1   4   <- 4 < 5, wrong side!
 / \               \
2   4               6
```

---

## Exercise 3: Lowest Common Ancestor (LCA)

**Task:** Find the deepest node that is an ancestor of both `p` and `q`.

**Key insight for BST:** Because of the ordering property:
- If both values are less than current -> LCA is in left subtree
- If both values are greater than current -> LCA is in right subtree
- Otherwise -> current node IS the LCA (it's the "split point")

**Example:**
```
Tree: 50, 30, 70, 20, 40, 60, 80

LCA(20, 40) = 30   (30 is where they split left/right)
LCA(20, 60) = 50   (50 is where 20 goes left, 60 goes right)
LCA(60, 80) = 70
```

---

## How to Run

```
cd /home/adil/DT&A/25_Binary_Search_Tree/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
javac ExerciseSolution.java && java ExerciseSolution
```
