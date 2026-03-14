# Depth First Search (DFS)

## What is DFS?

DFS explores a graph by going as **deep as possible** down one path before trying another.

**Simple analogy:** Imagine you're in a maze. You always keep walking forward until you hit a dead end. Then you backtrack to the last junction and try a different path.

---

## The Graph We'll Use

```
    (0)
   /   \
 (1)   (2)
 / \      \
(3) (4)   (5)

Connections:
  0 connects to: 1, 2
  1 connects to: 0, 3, 4
  2 connects to: 0, 5
  3 connects to: 1
  4 connects to: 1
  5 connects to: 2
```

---

## Step-by-Step: DFS from Node 0

DFS uses a **STACK** (Last In, First Out).

```
Step 1: Start. Push 0.
  Stack:   [0]
  Visited: {}

Step 2: Pop 0. Visit it. Push its neighbors (2, 1).
  Stack:   [2, 1]
  Visited: {0}
  Output:  0

Step 3: Pop 1. Visit it. Push unvisited neighbors (4, 3).
  (0 is already visited, skip it)
  Stack:   [2, 4, 3]
  Visited: {0, 1}
  Output:  0, 1

Step 4: Pop 3. Visit it. No unvisited neighbors.
  Stack:   [2, 4]
  Visited: {0, 1, 3}
  Output:  0, 1, 3

Step 5: Pop 4. Visit it. No unvisited neighbors.
  Stack:   [2]
  Visited: {0, 1, 3, 4}
  Output:  0, 1, 3, 4

Step 6: Pop 2. Visit it. Push unvisited neighbor 5.
  Stack:   [5]
  Visited: {0, 1, 2, 3, 4}
  Output:  0, 1, 3, 4, 2

Step 7: Pop 5. Visit it. No unvisited neighbors.
  Stack:   [] (empty - done!)
  Visited: {0, 1, 2, 3, 4, 5}
  Output:  0, 1, 3, 4, 2, 5
```

**Final DFS order: 0 → 1 → 3 → 4 → 2 → 5**

---

## Visualizing the Path

```
    (0) ← start here
   /   \
 (1)   (2) ← comes AFTER going deep into the left branch
 / \      \
(3) (4)   (5)
 ↑   ↑      ↑
 go deep first before trying (2)
```

DFS dives deep into `0 → 1 → 3` before backtracking to try `4`, then eventually `2 → 5`.

---

## Recursive Version (Simpler to Read)

```
DFS uses the CALL STACK as its stack automatically:

dfs(0) {
  visit(0)
  dfs(1) {             ← go deep left
    visit(1)
    dfs(3) {
      visit(3)
    }                  ← backtrack to 1
    dfs(4) {
      visit(4)
    }                  ← backtrack to 1
  }                    ← backtrack to 0
  dfs(2) {             ← now try right
    visit(2)
    dfs(5) {
      visit(5)
    }
  }
}
```

---

## DFS vs BFS — Which Goes Where?

```
Graph:        DFS (goes DEEP)    BFS (goes WIDE)
  (0)
 /   \
(1)  (2)      0,1,3,4,2,5        0,1,2,3,4,5
/ \    \
(3)(4) (5)    ↓ dives down        → spreads out layer by layer
```

---

## Time & Space Complexity

| | Complexity | Why |
|--|-----------|-----|
| Time | O(V + E) | V = vertices, E = edges. Visit every node and edge once |
| Space | O(V) | Visited set + stack depth |

---

## When to Use DFS

- Finding a **path** between two nodes
- Detecting **cycles** in a graph
- **Solving mazes** — go forward until stuck, then backtrack
- **Topological sort** (ordering tasks by dependencies)
- Exploring **all possibilities** (chess moves, puzzle states)

---

## Key Takeaways

1. DFS goes **DEEP** before going wide — like exploring one tunnel fully before trying another
2. Uses a **Stack** (or recursion, which uses the call stack)
3. Does NOT guarantee shortest path — it just finds A path
4. Always track **visited** nodes to avoid infinite loops in cyclic graphs
5. Time: **O(V + E)** — visits every vertex and every edge once
