# Graphs Introduction

## What Is a Graph?

A **Graph** is a collection of **nodes** (also called vertices) connected by
**edges**. It is used to model relationships between things.

Real-world analogy: think of a social network. Each person is a node. Each
friendship is an edge connecting two people. A graph lets you answer questions
like "are these two people connected?" or "what is the shortest chain of
friendships between them?"

```
A simple graph with 5 nodes and 5 edges:

        (A)
       /   \
     (B)   (C)
     /  \     \
   (D)  (E)---(F)

  Nodes (vertices): A, B, C, D, E, F
  Edges: A-B, A-C, B-D, B-E, C-F, E-F
```

---

## Types of Graphs

### Undirected vs Directed

```
UNDIRECTED GRAPH:                  DIRECTED GRAPH (Digraph):
  Edge has NO direction.             Edge has a direction (arrow).
  If A connects to B,                A -> B does NOT mean B -> A.
  then B connects to A too.

     (A)---(B)                         (A)--->(B)
      |     |                           |      |
     (C)---(D)                          v      v
                                       (C)    (D)
                                        \     /
                                         v   v
                                          (E)

  Real-world: roads (two-way),       Real-world: Twitter follows,
  Facebook friends,                  one-way streets,
  network cables                     task dependencies,
                                     web page links
```

### Weighted vs Unweighted

```
UNWEIGHTED GRAPH:                  WEIGHTED GRAPH:
  All edges are equal.               Each edge has a cost/weight.

     (A)---(B)                          (A)--5--(B)
      |     |                            |        |
     (C)---(D)                           2        7
                                         |        |
                                        (C)--3--(D)

  Real-world: friendship              Real-world: road distances,
  (you're just friends or not)        flight costs, network latency,
                                      pipe capacities
```

### All Four Combinations

```
Undirected + Unweighted:     Undirected + Weighted:
     A---B                        A--5--B
     |   |                        |     |
     C---D                        3     7
                                  |     |
                                  C--2--D

Directed + Unweighted:       Directed + Weighted:
     A-->B                        A--5-->B
     |   |                        |      |
     v   v                        2      7
     C-->D                        v      v
                                  C--3-->D
```

---

## Key Terminology

```
      (A)
     /   \
   (B)   (C)
   / \     \
 (D) (E)---(F)

Vertex (Node):
  A, B, C, D, E, F are all vertices.

Edge:
  A-B, A-C, B-D, B-E, C-F, E-F are edges.
  This graph has 6 vertices and 6 edges.

Degree of a node:
  Number of edges attached to it.
  Degree(B) = 3  (connects to A, D, E)
  Degree(D) = 1  (connects only to B)

Path:
  A sequence of nodes connected by edges.
  A -> B -> E -> F is a path of length 3.

Cycle:
  A path that starts and ends at the same node.
  B -> E -> F -> C -> A -> B  is a cycle.

Connected Graph:
  Every node is reachable from every other node.
  The graph above IS connected (you can reach any node from any other).

Disconnected Graph:
  Some nodes are isolated (not reachable from others).
  (A)---(B)    (C)---(D)    <- two separate components

DAG (Directed Acyclic Graph):
  A directed graph with NO cycles.
  Commonly used for task dependency scheduling.
  A -> B -> D
  A -> C -> D   <- no way to return to A
```

---

## Graph Density

```
SPARSE GRAPH:                  DENSE GRAPH:
  Few edges relative             Many edges (close to
  to number of nodes.            max possible).

  (1)    (2)                     (1)---(2)
   |                             |\ /  |
  (3)   (4)                      X    X
                                 |/ \  |
  Nodes=4, Edges=1               (3)---(4)
                                 Nodes=4, Edges=6 (max)

  Max possible edges = V*(V-1)/2   (for undirected)
  Dense: edges close to that max
  Sparse: edges much less than max

  Most real graphs are SPARSE:
    Internet: billions of pages, but each page links to ~handful
    Social networks: billions of users, each has ~hundreds of friends
```

---

## Graph Representations (Preview)

Two main ways to store a graph in memory:

```
Graph:
  A---B
  |   |
  C---D

ADJACENCY MATRIX (2D array):
  Rows = source vertex
  Cols = destination vertex
  1 = edge exists, 0 = no edge

       A  B  C  D
  A  [ 0, 1, 1, 0 ]
  B  [ 1, 0, 0, 1 ]
  C  [ 1, 0, 0, 1 ]
  D  [ 0, 1, 1, 0 ]

  Space: O(V^2) — a V by V grid, regardless of edges

ADJACENCY LIST (list of neighbors):
  Each vertex stores only its direct neighbors.

  A: [B, C]
  B: [A, D]
  C: [A, D]
  D: [B, C]

  Space: O(V + E) — only stores actual connections
```

Details on these representations are in files 20 and 21.

---

## Real-World Graph Examples

```
+--------------------+-------------------+---------------------+
| Problem Domain     | Nodes             | Edges               |
+--------------------+-------------------+---------------------+
| Social Network     | Users             | Friendships         |
| Web / Internet     | Webpages          | Hyperlinks          |
| Maps / GPS         | Intersections     | Roads (weighted)    |
| Airline Routes     | Airports          | Flights (weighted)  |
| Package Manager    | Software packages | Dependencies        |
| Org Chart          | Employees         | Reports-to          |
| Electrical Circuit | Components        | Wires               |
| Recommendation     | Users & Products  | Purchases/Ratings   |
+--------------------+-------------------+---------------------+
```

---

## Common Graph Algorithms

```
+------------------------+-----------------------------------------------+
| Algorithm              | What It Does                                  |
+------------------------+-----------------------------------------------+
| DFS (Depth-First)      | Explore as deep as possible before backtrack |
| BFS (Breadth-First)    | Explore level by level (shortest path unweighted)|
| Dijkstra's             | Shortest path in weighted graph               |
| Bellman-Ford           | Shortest path with negative weights           |
| Kruskal's / Prim's     | Minimum Spanning Tree                         |
| Topological Sort       | Ordering of tasks with dependencies (DAG)     |
| Floyd-Warshall         | All-pairs shortest path                       |
+------------------------+-----------------------------------------------+
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Graph = nodes + edges. Models relationships.         |
|                                                          |
|  2. Four main types:                                     |
|     - Undirected / Directed                              |
|     - Weighted / Unweighted                              |
|     (and combinations of the above)                      |
|                                                          |
|  3. Two storage options:                                 |
|     - Adjacency Matrix: O(V^2) space, O(1) edge lookup   |
|     - Adjacency List:   O(V+E) space, better for sparse  |
|                                                          |
|  4. Most real graphs are SPARSE                          |
|     Use adjacency list by default                        |
|                                                          |
|  5. Graphs are everywhere:                               |
|     Maps, social networks, web, dependencies...          |
+----------------------------------------------------------+
```
