# Adjacency List

## What Is an Adjacency List?

An **Adjacency List** stores each vertex with a list of its direct neighbors.
Instead of a big V x V grid, you only store the edges that actually exist.

Think of it like a contact list on your phone. Each person (vertex) has a list
of their friends (neighbors). You don't store a "no" for every person they are
NOT friends with — you only store who they ARE connected to.

```
Instead of a full grid (wasting space on zeros):

        A  B  C  D  E
   A  [ 0, 1, 1, 0, 0 ]   <-- only 2 meaningful entries in a row of 5
   B  [ 1, 0, 0, 1, 0 ]
   C  [ 1, 0, 0, 1, 0 ]
   D  [ 0, 1, 1, 0, 1 ]
   E  [ 0, 0, 0, 1, 0 ]

Store only the connections (much more compact):

   A: [B, C]
   B: [A, D]
   C: [A, D]
   D: [B, C, E]
   E: [D]
```

---

## Graph and Adjacency List Side by Side

```
GRAPH:                          ADJACENCY LIST:

    (0)                         0: [ 1, 4 ]
   / \                          1: [ 0, 2, 3 ]
 (1) (4)                        2: [ 1, 3 ]
  |\ |                          3: [ 1, 2, 4 ]
  | \|                          4: [ 0, 3 ]
 (2)-(3)

  Edges: 0-1, 0-4, 1-2, 1-3, 2-3, 3-4
  V = 5 vertices
  E = 6 edges

  Adjacency List stores: V + 2*E values
  = 5 + 12 = 17 values total (each undirected edge stored twice)

  Adjacency Matrix would need: V^2 = 25 cells
  (and 13 of them would be 0 — wasted space for this sparse graph)
```

---

## Reading the Adjacency List

```
To answer "who are vertex 1's neighbors?":

  adjacencyList[1] = [0, 2, 3]
                      ^  ^  ^
                      |  |  +-- connected to vertex 3
                      |  +-- connected to vertex 2
                      +-- connected to vertex 0

  Answer: vertex 1 is connected to vertices 0, 2, and 3.
  Time: just iterate the list. O(degree of vertex 1) = O(3).


To answer "is there an edge between vertex 1 and vertex 4?":

  adjacencyList[1] = [0, 2, 3]
  Scan: is 0==4? No. Is 2==4? No. Is 3==4? No. End of list.
  Answer: NO, no edge between 1 and 4.
  Time: O(degree of vertex 1).
```

---

## Directed Graph Example

```
DIRECTED GRAPH:                 ADJACENCY LIST:

    (0)--->(1)                  0: [ 1, 2 ]  <- 0 points to 1 and 2
     |      |                   1: [ 3 ]     <- 1 points to 3
     v      v                   2: [ ]       <- 2 has no outgoing edges
    (2)    (3)                  3: [ ]       <- 3 has no outgoing edges

  Only outgoing edges are stored.
  matrix[1] = [3] means "from 1, you can reach 3"
  There is NO entry showing that 0 can reach 1 in vertex 1's list!
  (That would be needed for INCOMING edges — a separate structure.)
```

---

## Weighted Graph Example

For weighted graphs, store (neighbor, weight) pairs instead of just neighbor.

```
WEIGHTED GRAPH:                 ADJACENCY LIST (with weights):

    (0)--5--(1)                 0: [ (1, 5), (2, 3) ]
     |        |                 1: [ (0, 5), (3, 7) ]
     3        7                 2: [ (0, 3), (3, 2) ]
     |        |                 3: [ (1, 7), (2, 2) ]
    (2)--2--(3)

  adjacencyList[0] = [(1,5), (2,3)]
  Meaning: from vertex 0, you can reach vertex 1 with cost 5,
                          and you can reach vertex 2 with cost 3.

In Java: Map<Integer, List<int[]>> graph or List<List<int[]>> graph
  where int[] = {neighbor, weight}
```

---

## Building an Adjacency List in Java

```java
// Method 1: Array of ArrayLists
int V = 5;
List<List<Integer>> graph = new ArrayList<>();

for (int i = 0; i < V; i++) {
    graph.add(new ArrayList<>());  // each vertex gets an empty list
}

// Add edge 0-1 (undirected)
graph.get(0).add(1);
graph.get(1).add(0);  // undirected: add both directions

// Add edge 1-2
graph.get(1).add(2);
graph.get(2).add(1);

// Add edge 1-3
graph.get(1).add(3);
graph.get(3).add(1);

// Print all neighbors of vertex 1
System.out.println("Neighbors of 1: " + graph.get(1));
// Output: Neighbors of 1: [0, 2, 3]

// Check if edge 1-4 exists
boolean hasEdge = graph.get(1).contains(4);  // false
```

---

## BFS and DFS Using Adjacency List

The adjacency list is the standard choice for graph traversal algorithms.

```
BFS (Breadth-First Search) using adjacency list:

  Graph:
  0: [1, 2]
  1: [0, 3]
  2: [0, 4]
  3: [1]
  4: [2]

  BFS from vertex 0:
    Queue: [0]
    Visit 0. Queue: [1, 2]   (add 0's neighbors)
    Visit 1. Queue: [2, 3]   (add 1's unvisited neighbors)
    Visit 2. Queue: [3, 4]   (add 2's unvisited neighbors)
    Visit 3. Queue: [4]      (3's only neighbor 1 already visited)
    Visit 4. Queue: []

  Order visited: 0, 1, 2, 3, 4
  This gives shortest path in terms of number of edges.
```

---

## Time Complexity

| Operation | Time | Notes |
|-----------|------|-------|
| Add edge | O(1) | Append to neighbor list |
| Remove edge | O(degree) | Must find and remove from list |
| Check if edge exists | O(degree) | Scan the neighbor list |
| Find all neighbors | O(degree) | Just iterate the list |
| Space | O(V + E) | V lists + 2E entries (undirected) |

**Degree** = number of edges on that vertex. In sparse graphs, degree is small.
In the worst case (fully connected vertex), degree = V-1.

---

## Adjacency Matrix vs Adjacency List: Full Comparison

```
+----------------------------+------------------+--------------------+
|  Property                  | Adj. Matrix      | Adj. List          |
+----------------------------+------------------+--------------------+
| Space                      | O(V^2)           | O(V + E)           |
| Edge existence check       | O(1)             | O(degree)          |
| Find all neighbors         | O(V)             | O(degree)          |
| Add edge                   | O(1)             | O(1)               |
| Remove edge                | O(1)             | O(degree)          |
| Best for                   | Dense graphs     | Sparse graphs      |
| Memory for V=1000, E=2000  | 4 MB (1M cells)  | ~24 KB (6K values) |
+----------------------------+------------------+--------------------+

"Dense" means E is close to V^2 (lots of connections).
"Sparse" means E is much less than V^2 (few connections).

Most real-world graphs are sparse -> use adjacency list.
```

---

## Concrete Memory Comparison

```
Graph with V=5, E=5 (sparse):

  ADJACENCY MATRIX: allocates 5x5 = 25 cells
  [0,1,0,0,1]
  [1,0,1,1,0]
  [0,1,0,0,0]
  [0,1,0,0,1]
  [1,0,0,1,0]
  20 of these 25 cells are 0. Mostly wasted!

  ADJACENCY LIST: stores only what exists
  0: [1, 4]      = 2 entries
  1: [0, 2, 3]   = 3 entries
  2: [1]         = 1 entry
  3: [1, 4]      = 2 entries
  4: [0, 3]      = 2 entries
  Total: 5 lists + 10 entries = 15 values.
  No wasted space!

Graph with V=5, E=10 (dense — almost fully connected):

  ADJACENCY MATRIX: still 25 cells
  Most cells are 1 now. Little waste!

  ADJACENCY LIST: still stores 5+20 = 25 values
  About the same!

  CONCLUSION: For sparse graphs, adjacency list wins by a lot.
              For dense graphs, they are about the same.
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. Stores only ACTUAL neighbors — no wasted zero cells  |
|     Space: O(V + E) vs matrix's O(V^2)                   |
|                                                          |
|  2. Most real graphs are SPARSE                          |
|     Social networks, maps, the web: use adjacency list   |
|                                                          |
|  3. Finding all neighbors is efficient                   |
|     Just iterate the list — no scanning zeros            |
|                                                          |
|  4. Edge existence check is O(degree), not O(1)          |
|     Trade-off vs matrix: use matrix if O(1) check needed |
|                                                          |
|  5. Standard choice for DFS, BFS, Dijkstra's             |
|     All graph traversal algorithms work naturally with   |
|     adjacency lists                                      |
|                                                          |
|  6. For weighted graphs: store (neighbor, weight) pairs  |
|     Each entry becomes a pair instead of a single int    |
+----------------------------------------------------------+
```
