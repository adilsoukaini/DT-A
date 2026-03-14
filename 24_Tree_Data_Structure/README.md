# Tree Data Structure

## What Is a Tree?

A **Tree** is a hierarchical data structure that looks like an upside-down tree
in nature — one "root" at the top, with branches going downward to "leaves."

Real-world analogy: think of a company org chart. The CEO is at the top (root).
Below the CEO are Vice Presidents (children). Below each VP are managers. Below
managers are employees (leaves). Each person has exactly one boss (one parent),
and a boss can have many direct reports (many children).

```
CEO                            <- Root (no boss)
├── VP of Engineering          <- Internal node (has boss, has reports)
│   ├── Backend Manager
│   │   ├── Dev 1              <- Leaf (no direct reports)
│   │   └── Dev 2              <- Leaf
│   └── Frontend Manager
│       └── Dev 3              <- Leaf
└── VP of Marketing            <- Internal node
    ├── Social Media Lead
    └── Ad Manager             <- Leaf
```

---

## Labeled Parts of a Tree

```
                     [ 1 ]           <-- ROOT
                    /     \
                 [ 2 ]   [ 3 ]       <-- INTERNAL NODES
                 / \         \
              [ 4 ] [ 5 ]   [ 6 ]    <-- LEAVES (no children)


ROOT:       Node 1 — the top node, the starting point, has no parent.

PARENT:     Node 2 is the parent of nodes 4 and 5.
            Node 3 is the parent of node 6.

CHILDREN:   Nodes 4 and 5 are children of node 2.
            Node 6 is the only child of node 3.

LEAF:       Nodes 4, 5, 6 — they have NO children.

INTERNAL:   Nodes 1, 2, 3 — they have at least one child.

EDGE:       The line connecting a parent to a child.
            This tree has 5 edges (one per non-root node).

DEPTH of a node:
  Number of edges from the ROOT down to that node.
    Depth(1) = 0  (root is at depth 0)
    Depth(2) = 1
    Depth(3) = 1
    Depth(4) = 2
    Depth(5) = 2
    Depth(6) = 2

HEIGHT of a node:
  Number of edges on the LONGEST path from that node DOWN to a leaf.
    Height(4) = 0  (it IS a leaf)
    Height(5) = 0
    Height(6) = 0
    Height(2) = 1  (one edge down to leaf 4 or 5)
    Height(3) = 1  (one edge down to leaf 6)
    Height(1) = 2  (two edges down to leaf 4, 5, or 6)

  HEIGHT of the tree = height of the root = 2
```

---

## Binary Tree

A **Binary Tree** is a special tree where each node has AT MOST 2 children
(a left child and a right child).

```
        [ 10 ]
       /       \
    [ 5 ]     [ 15 ]
    /   \     /    \
  [ 3 ] [ 7 ][ 12 ] [ 20 ]

  Each node has 0, 1, or 2 children.
  Left child comes BEFORE the parent in value (for BST — Binary Search Tree).
  Right child comes AFTER.
  Binary Tree itself has no ordering rule.
  BST adds the rule: left < parent < right.
```

---

## Balanced vs Unbalanced Trees

The **height** of a tree determines how fast operations like search are.
A **balanced** tree has height O(log n). An **unbalanced** tree can have
height O(n) — as bad as a linked list!

```
BALANCED TREE (height = log n):
  7 nodes, height = 2

           [ 4 ]
          /     \
       [ 2 ]   [ 6 ]
       / \     / \
     [1] [3] [5] [7]

  Search for 7: 4->6->7  (2 steps)
  For n=7 nodes: log2(7) ≈ 3. Very fast!


UNBALANCED TREE (height = n):
  7 nodes, height = 6  (essentially a linked list!)

  [ 1 ]
      \
      [ 2 ]
          \
          [ 3 ]
              \
              [ 4 ]
                  \
                  [ 5 ]
                      \
                      [ 6 ]
                          \
                          [ 7 ]

  Search for 7: 1->2->3->4->5->6->7  (6 steps)
  For n=7 nodes: must go through ALL nodes. O(n). Slow!


COMPARISON for n=1,000,000 nodes:
  Balanced:   height ≈ 20. Search in 20 steps.
  Unbalanced: height = 1,000,000. Search in 1,000,000 steps.

  This is WHY balanced trees (AVL, Red-Black) exist!
```

---

## Tree Height vs Node Count

```
A PERFECT binary tree (all levels completely filled):

  Height 0:  [1 node]
             [ A ]

  Height 1:  [3 nodes]
             [ A ]
            /     \
          [ B ]   [ C ]

  Height 2:  [7 nodes]
                 [ A ]
               /       \
            [ B ]     [ C ]
           /   \      /   \
         [D]   [E]  [F]   [G]

  Height 3:  [15 nodes]
  Height h:  [2^(h+1) - 1 nodes]

  Conversely: a perfect tree with n nodes has height = floor(log2(n))

  n=7   -> height=2    (log2(7) ≈ 2.8)
  n=15  -> height=3    (log2(15) ≈ 3.9)
  n=1M  -> height≈20   (log2(1,000,000) ≈ 20)
```

---

## Tree Traversals

There are three standard ways to visit every node in a binary tree:

```
Tree:         [ 4 ]
             /     \
          [ 2 ]   [ 6 ]
          / \     / \
        [1] [3] [5] [7]

IN-ORDER (Left -> Node -> Right):
  Visit: 1, 2, 3, 4, 5, 6, 7
  Result: elements in SORTED ORDER (for BST!)

PRE-ORDER (Node -> Left -> Right):
  Visit: 4, 2, 1, 3, 6, 5, 7
  Result: useful for copying/serializing a tree

POST-ORDER (Left -> Right -> Node):
  Visit: 1, 3, 2, 5, 7, 6, 4
  Result: useful for deleting a tree (delete children before parent)
```

---

## Tree Properties Table

For the example tree with nodes [1, 2, 3, 4, 5, 6]:

```
         [1]
        /   \
      [2]   [3]
      / \      \
    [4] [5]   [6]
```

| Property | How to Compute | Value |
|----------|----------------|-------|
| Height of tree | Longest path from root to leaf | 2 |
| Total node count | 1 + count(left) + count(right) | 6 |
| Leaf count | Nodes with zero children | 3 (nodes 4, 5, 6) |
| Sum of all values | Recursively sum all nodes | 1+2+3+4+5+6 = 21 |
| Depth of node 5 | Edges from root to node 5 | 2 |
| Height of node 2 | Longest path from node 2 to leaf | 1 |

---

## Types of Trees (Overview)

```
+------------------------+--------------------------------------------+
| Tree Type              | Key Property                               |
+------------------------+--------------------------------------------+
| Binary Tree            | At most 2 children per node                |
| Binary Search Tree(BST)| Left < Parent < Right (ordered)            |
| AVL Tree               | Self-balancing BST (height stays O(log n)) |
| Red-Black Tree         | Self-balancing BST (Java's TreeMap)        |
| Heap                   | Parent <= children (or >= for max-heap)    |
| Trie                   | Each edge = one character (for strings)    |
| B-Tree                 | Multi-child, used in databases and disks   |
| N-ary Tree             | Each node can have N children              |
+------------------------+--------------------------------------------+
```

---

## Time Complexity

```
For a BALANCED binary tree (height = O(log n)):
  Search:   O(log n)   -- BST: go left or right each step
  Insert:   O(log n)
  Delete:   O(log n)

For an UNBALANCED tree (height = O(n)):
  Search:   O(n)       -- must traverse the entire tree
  Insert:   O(n)
  Delete:   O(n)

For ANY tree (must visit every node):
  Count nodes:         O(n)
  Sum all values:      O(n)
  Find height:         O(n)
  In/Pre/Post-order:   O(n)
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Hierarchical structure: one root, no cycles          |
|     Every node (except root) has exactly one parent      |
|                                                          |
|  2. Key terms: root, leaf, parent, child, depth, height  |
|     Height of tree = height of root                      |
|     Depth of node  = distance from root                  |
|                                                          |
|  3. Height determines speed                              |
|     Balanced (h=log n): O(log n) search                  |
|     Unbalanced (h=n): O(n) search — as slow as a list!   |
|                                                          |
|  4. Every subtree is also a tree                         |
|     Trees are naturally recursive                        |
|     Most tree algorithms are recursive                   |
|                                                          |
|  5. Foundation for many structures                       |
|     BST, Heap, AVL, Red-Black, Trie, B-Tree              |
|     All are specialized trees with extra rules           |
+----------------------------------------------------------+
```
