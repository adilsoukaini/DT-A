# Binary Search Tree (BST)

## What is a BST?

A Binary Search Tree is a tree where every node follows one rule:
- **Left child** is always **smaller** than the parent
- **Right child** is always **larger** than the parent

This ordering makes searching incredibly fast!

---

## Visual Diagram

**Inserting: 50, 30, 70, 20, 40, 60, 80**

```
           [50]          <- root
          /    \
       [30]    [70]      <- 30 < 50 (left),  70 > 50 (right)
       /  \    /  \
    [20] [40][60] [80]   <- 20<30(left), 40>30(right), etc.
```

**Rule check:**
```
Any node:  ALL values in left subtree < node < ALL values in right subtree

      [50]
      /
   [30]   -> 30 < 50 (correct)
   /
 [20]     -> 20 < 30 < 50 (correct)
```

---

## Searching for 40

```
          [50]
         /    \
      [30]    [70]
      /  \
   [20] [40] <- target

Step 1: Check 50. 40 < 50 -> go LEFT
Step 2: Check 30. 40 > 30 -> go RIGHT
Step 3: Check 40. 40 == 40 -> FOUND!

Only 3 steps for a 7-node tree!
```

---

## Deletion Cases

```
CASE 1: Delete a LEAF (no children)
         [50]                  [50]
        /                     /
     [30]     delete(20)    [30]
     /   \        ->            \
  [20]  [40]                  [40]

CASE 2: Delete node with ONE child
         [50]                   [50]
        /                      /
     [30]     delete(30)     [40]
        \          ->
        [40]

CASE 3: Delete node with TWO children
         [50]                   [50]
        /    \  delete(30)     /    \
     [30]   [70]    ->       [40]   [70]
     /  \
  [20] [40]    Replace 30 with its IN-ORDER SUCCESSOR (40)
```

---

## Time Complexity

| Operation | Average | Worst (unbalanced) |
|-----------|---------|-------------------|
| Insert | O(log n) | O(n) |
| Search | O(log n) | O(n) |
| Delete | O(log n) | O(n) |

**Why worst case O(n)?**
```
If you insert sorted data: 1, 2, 3, 4, 5...
The tree becomes a linked list!
  [1]
    \
    [2]
      \
      [3]   <- just a chain, no balancing
        \
        [4]
```
Solution: use a **self-balancing tree** (AVL, Red-Black) for guaranteed O(log n).

---

## Key Takeaways

1. **Left < Parent < Right** — always, for every node
2. **In-order traversal** (Left->Root->Right) gives you **sorted output**
3. Fast **O(log n)** for insert/search/delete on average
4. **Rightmost** node = maximum value
5. **Leftmost** node = minimum value
