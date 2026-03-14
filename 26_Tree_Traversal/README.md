# Tree Traversal

## What is Tree Traversal?

Visiting every node in a tree, one by one.
The ORDER you visit them changes depending on which traversal you pick.

There are 4 ways to walk a tree. Think of it like reading a book:
- Do you read the title (root) before the chapters (children)?
- Or the chapters first, then the title?

---

## The Tree We'll Use

```
           [4]          <- root
          /   \
        [2]   [6]
        / \   / \
      [1] [3][5] [7]
```

---

## 1. In-Order (Left → Root → Right)

> "Go all the way left first, then visit me, then go right."

**Step-by-step path:**
```
Start at [4]
  → go left to [2]
    → go left to [1]
      → [1] has no left, so VISIT [1]  ← 1st
      → [1] has no right
    → back to [2], VISIT [2]           ← 2nd
    → go right to [3]
      → [3] has no left, so VISIT [3]  ← 3rd
      → [3] has no right
  → back to [4], VISIT [4]             ← 4th
  → go right to [6]
    → go left to [5]
      → VISIT [5]                      ← 5th
    → back to [6], VISIT [6]           ← 6th
    → go right to [7]
      → VISIT [7]                      ← 7th

Result: 1, 2, 3, 4, 5, 6, 7   ← SORTED! Magic for BSTs!
```

**The path on the tree:**
```
           [4]  ← visited 4th
          /   \
        [2]   [6]
  visited     visited
     2nd         6th
        / \   / \
      [1] [3][5] [7]
  visited   visited
     1st 3rd  5th 7th
```

---

## 2. Pre-Order (Root → Left → Right)

> "Visit ME first, then go left, then go right."

**Step-by-step path:**
```
Start at [4]
  → VISIT [4]           ← 1st  (visit ROOT first)
  → go left to [2]
    → VISIT [2]         ← 2nd
    → go left to [1]
      → VISIT [1]       ← 3rd
    → go right to [3]
      → VISIT [3]       ← 4th
  → go right to [6]
    → VISIT [6]         ← 5th
    → go left to [5]
      → VISIT [5]       ← 6th
    → go right to [7]
      → VISIT [7]       ← 7th

Result: 4, 2, 1, 3, 6, 5, 7
```

**Memory trick:** PRE = "before" → Root BEFORE children

---

## 3. Post-Order (Left → Right → Root)

> "Go left, go right, THEN visit me last."

**Step-by-step path:**
```
Start at [4]
  → go left to [2]
    → go left to [1]
      → VISIT [1]       ← 1st  (leaf, no children)
    → go right to [3]
      → VISIT [3]       ← 2nd  (leaf, no children)
    → VISIT [2]         ← 3rd  (after both children done)
  → go right to [6]
    → go left to [5]
      → VISIT [5]       ← 4th
    → go right to [7]
      → VISIT [7]       ← 5th
    → VISIT [6]         ← 6th
  → VISIT [4]           ← 7th  (root is always LAST)

Result: 1, 3, 2, 5, 7, 6, 4
```

**Memory trick:** POST = "after" → Root AFTER children

---

## 4. Level-Order (Row by Row)

> "Read the tree like lines on a page — row by row, left to right."

**Uses a QUEUE internally.**

```
           [4]          ← Row 1
          /   \
        [2]   [6]       ← Row 2
        / \   / \
      [1] [3][5] [7]    ← Row 3

Queue state step by step:
Start:    Queue: [4]
Visit 4 → Queue: [2, 6]
Visit 2 → Queue: [6, 1, 3]
Visit 6 → Queue: [1, 3, 5, 7]
Visit 1 → Queue: [3, 5, 7]
Visit 3 → Queue: [5, 7]
Visit 5 → Queue: [7]
Visit 7 → Queue: [] (done!)

Result: 4, 2, 6, 1, 3, 5, 7
```

---

## All Four Side by Side

```
Tree:
           [4]
          /   \
        [2]   [6]
        / \   / \
      [1] [3][5] [7]

In-Order    → 1, 2, 3, 4, 5, 6, 7   (L → Root → R)  ← sorted!
Pre-Order   → 4, 2, 1, 3, 6, 5, 7   (Root → L → R)  ← root first
Post-Order  → 1, 3, 2, 5, 7, 6, 4   (L → R → Root)  ← root last
Level-Order → 4, 2, 6, 1, 3, 5, 7   (row by row)
```

---

## When to Use Which

| Traversal | Use it when... |
|-----------|----------------|
| **In-Order** | You want BST values in sorted order |
| **Pre-Order** | You want to copy or save a tree (root before subtree) |
| **Post-Order** | You want to delete a tree, or calculate from children up |
| **Level-Order** | You want shortest path, or to print the tree row by row |

---

## Key Takeaways

1. **In-order on a BST always gives sorted output** — super useful!
2. Think of the name: Pre = before, Post = after (referring to when root is visited)
3. Level-order needs a **Queue**; the other three use **recursion** (or a Stack)
4. All 4 traversals visit every node exactly once → **O(n) time**
