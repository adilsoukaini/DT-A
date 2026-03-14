# Breadth First Search (BFS)

## What is BFS?

BFS explores a graph **layer by layer** — first all neighbors of the start, then their neighbors, and so on.

**Simple analogy:** Imagine dropping a stone in water. The ripples spread outward in circles — BFS explores outward like ripples, hitting every node at distance 1 before distance 2, and distance 2 before distance 3.

---

## The Graph We'll Use

```
    (0)
   /   \
 (1)   (2)
 / \      \
(3) (4)   (5)

Connections:
  0 → 1, 2
  1 → 0, 3, 4
  2 → 0, 5
  3 → 1
  4 → 1
  5 → 2
```

---

## Step-by-Step: BFS from Node 0

BFS uses a **QUEUE** (First In, First Out).

```
Step 1: Start. Enqueue 0.
  Queue:   [0]
  Visited: {0}

Step 2: Dequeue 0. Visit it. Enqueue unvisited neighbors (1, 2).
  Queue:   [1, 2]
  Visited: {0, 1, 2}
  Output:  0

Step 3: Dequeue 1. Visit it. Enqueue unvisited neighbors (3, 4).
  (0 already visited, skip)
  Queue:   [2, 3, 4]
  Visited: {0, 1, 2, 3, 4}
  Output:  0, 1

Step 4: Dequeue 2. Visit it. Enqueue unvisited neighbor (5).
  Queue:   [3, 4, 5]
  Visited: {0, 1, 2, 3, 4, 5}
  Output:  0, 1, 2

Step 5: Dequeue 3. Visit it. No unvisited neighbors.
  Queue:   [4, 5]
  Output:  0, 1, 2, 3

Step 6: Dequeue 4. Visit it. No unvisited neighbors.
  Queue:   [5]
  Output:  0, 1, 2, 3, 4

Step 7: Dequeue 5. Visit it. Queue empty - done!
  Queue:   []
  Output:  0, 1, 2, 3, 4, 5
```

**Final BFS order: 0 → 1 → 2 → 3 → 4 → 5**

---

## Visualizing the Layers

```
Distance 0 (start):
    (0) ← visited first

Distance 1 (1 hop from 0):
   /   \
 (1)   (2) ← visited second

Distance 2 (2 hops from 0):
 / \      \
(3) (4)   (5) ← visited third

BFS visits by "how many hops from start"
```

---

## BFS Finds the SHORTEST Path

Because BFS always processes nodes in order of distance from the start, the FIRST time you reach any node, it's via the shortest route.

```
Finding shortest path from 0 to 5:

     (0)
    /   \
  (1)   (2)
            \
            (5)

BFS reaches (5) via: 0 → 2 → 5  (2 hops)
NOT via:             0 → 1 → ... → 5  (longer)

Shortest path = [0, 2, 5] ✓
```

---

## BFS vs DFS — Which Explores Where?

```
Same graph:   BFS                    DFS
              (goes WIDE first)      (goes DEEP first)
  (0)
 /   \
(1)  (2)      Order: 0,1,2,3,4,5    Order: 0,1,3,4,2,5
/ \    \
(3)(4) (5)

BFS: spread out, visit each "ring" first
DFS: dive deep into one branch, then backtrack
```

---

## Queue State Visualization

```
     ENQUEUE → [_ _ _ _ _] → DEQUEUE

Start:         [0]
After visit 0: [1, 2]          add both neighbors
After visit 1: [2, 3, 4]       add 1's neighbors
After visit 2: [3, 4, 5]       add 2's neighbor
After visit 3: [4, 5]
After visit 4: [5]
After visit 5: []              done!
```

---

## Time & Space Complexity

| | Complexity | Why |
|--|-----------|-----|
| Time | O(V + E) | Visit every node and every edge |
| Space | O(V) | Queue can hold up to all nodes |

---

## When to Use BFS

- **Shortest path** in an unweighted graph (guaranteed!)
- **Social networks** — finding degrees of separation (friends of friends)
- **GPS / maps** — finding closest destination
- **Web crawling** — explore nearby pages before distant ones
- **Level-by-level tree printing**

---

## Key Takeaways

1. BFS goes **WIDE** before going deep — like ripples in water
2. Uses a **Queue** (FIFO) — first discovered = first processed
3. **Guarantees shortest path** in unweighted graphs — DFS does NOT
4. Mark nodes as visited WHEN you **enqueue** them (not when you dequeue) to avoid duplicates
5. Time: **O(V + E)** — every vertex and edge visited once
