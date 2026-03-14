# Adjacency Matrix

## What Is an Adjacency Matrix?

An **Adjacency Matrix** is a 2D grid (a table of rows and columns) used to
represent a graph. Each row and column represents a vertex. The cell at
row `i`, column `j` tells you whether there is an edge from vertex `i` to
vertex `j`.

```
Think of it like a "does A know B?" table:
  Rows  = "starting from..."
  Cols  = "...can I reach?"
  Cell  = 1 means YES (edge exists), 0 means NO (no edge)
```

---

## Graph and Its Adjacency Matrix Side by Side

**Undirected graph with 4 nodes (0, 1, 2, 3):**

```
GRAPH:                          ADJACENCY MATRIX:

    (0)---(1)                      To:
     |     |                       0  1  2  3
    (2)---(3)                  +--+-----------+
                          From:|0 | 0  1  1  0 |
  Edges:                       |1 | 1  0  0  1 |
    0-1  (0 connects to 1)     |2 | 1  0  0  1 |
    0-2  (0 connects to 2)     |3 | 0  1  1  0 |
    1-3  (1 connects to 3)     +--+-----------+
    2-3  (2 connects to 3)

  How to read: matrix[row][col]
    matrix[0][1] = 1  ->  edge 0->1 EXISTS
    matrix[0][3] = 0  ->  edge 0->3 does NOT exist
    matrix[1][0] = 1  ->  edge 1->0 EXISTS (same as 0->1 for undirected)
```

---

## How to Answer "Is There an Edge?"

```
Question: Is there an edge between vertex 1 and vertex 2?

Step 1: Go to row 1 (vertex 1 is the source)
Step 2: Go to column 2 (vertex 2 is the destination)
Step 3: Read the cell value

     To: 0  1  2  3
    +--+-----------+
    |0 | 0  1  1  0 |
    |1 | 1  0  [0] 1 |  <- row 1, col 2 = 0
    |2 | 1  0  0  1 |
    |3 | 0  1  1  0 |
    +--+-----------+

matrix[1][2] = 0  ->  NO edge between 1 and 2.

Question: Is there an edge between vertex 1 and vertex 3?

     To: 0  1  2  3
    +--+-----------+
    |1 | 1  0  0  [1] |  <- row 1, col 3 = 1
    +--+-----------+

matrix[1][3] = 1  ->  YES, edge 1-3 exists!
```

---

## Directed Graph Example

```
DIRECTED GRAPH:                 ADJACENCY MATRIX:

    (0)--->(1)                     To:  0  1  2  3
     |      |                     +--+------------+
     v      v               From: |0 | 0  1  1  0  |
    (2)    (3)                    |1 | 0  0  0  1  |
     \                            |2 | 0  0  0  0  |
      \                           |3 | 0  0  0  0  |
       v                          +--+------------+
       (3)
  (0 also connects directly to 3... let's simplify:)

Edges: 0->1, 0->2, 1->3

     To:  0  1  2  3
     +--+------------+
From:|0 | 0  1  1  0  |    0 points TO 1 and 2
     |1 | 0  0  0  1  |    1 points TO 3
     |2 | 0  0  0  0  |    2 has no outgoing edges
     |3 | 0  0  0  0  |    3 has no outgoing edges
     +--+------------+

  Notice: matrix[1][0] = 0 (no edge 1->0)
          matrix[0][1] = 1 (edge 0->1 exists)
          Directed graph: matrix is NOT necessarily symmetric!

  Undirected graph: matrix IS always symmetric
  (if matrix[i][j]=1, then matrix[j][i]=1 always)
```

---

## Weighted Graph Example

For weighted graphs, store the WEIGHT in the cell instead of 1.
Use 0 or Infinity to indicate "no edge".

```
WEIGHTED GRAPH:                 ADJACENCY MATRIX (with weights):

    (0)--5--(1)                    To:   0    1    2    3
     |        |              From: +--+---------------------+
     3        7                    |0 |  0    5    3    0   |
     |        |                    |1 |  5    0    0    7   |
    (2)--2--(3)                    |2 |  3    0    0    2   |
                                   |3 |  0    7    2    0   |
                                   +--+---------------------+

  matrix[0][1] = 5   ->  edge 0-1 has weight 5
  matrix[0][3] = 0   ->  no edge (0 means "no connection")
  matrix[2][3] = 2   ->  edge 2-3 has weight 2

  Note: using 0 for "no edge" works here since all weights are positive.
  If weights can be 0, use Integer.MAX_VALUE or -1 as "no edge" sentinel.
```

---

## Finding All Neighbors of a Vertex

To find all neighbors of vertex 1, scan the ENTIRE row 1:

```
     To:  0  1  2  3
     +--+------------+
From:|1 | 1  0  0  1  |   <- scan this entire row
     +--+------------+

  Index 0: value=1 -> vertex 1 is connected to vertex 0
  Index 1: value=0 -> vertex 1 is NOT connected to itself
  Index 2: value=0 -> vertex 1 is NOT connected to vertex 2
  Index 3: value=1 -> vertex 1 is connected to vertex 3

  Neighbors of vertex 1: [0, 3]

  Time complexity: O(V) — must scan ALL columns, even if most are 0.
  This is expensive for sparse graphs!
```

---

## Creating an Adjacency Matrix in Java

```java
int V = 4;  // number of vertices
int[][] matrix = new int[V][V];  // all zeros by default

// Add edge between vertex 0 and vertex 1 (undirected)
matrix[0][1] = 1;
matrix[1][0] = 1;  // undirected: add both directions

// Add edge between vertex 0 and vertex 2
matrix[0][2] = 1;
matrix[2][0] = 1;

// Add edge between vertex 1 and vertex 3
matrix[1][3] = 1;
matrix[3][1] = 1;

// Check if edge exists
if (matrix[1][3] == 1) {
    System.out.println("Edge 1-3 exists!");  // prints this
}
if (matrix[1][2] == 0) {
    System.out.println("No edge 1-2.");      // prints this
}

// Print all neighbors of vertex 1
for (int j = 0; j < V; j++) {
    if (matrix[1][j] == 1) {
        System.out.println("1 is connected to " + j);
    }
}
// Output: 1 is connected to 0
//         1 is connected to 3
```

---

## Time and Space Complexity

| Operation | Time | Notes |
|-----------|------|-------|
| Add edge | O(1) | Just set matrix[i][j] = 1 |
| Remove edge | O(1) | Just set matrix[i][j] = 0 |
| Check if edge exists | O(1) | Direct cell lookup |
| Find all neighbors of v | O(V) | Must scan entire row |
| Space | O(V^2) | V x V grid always allocated |

---

## When to Use an Adjacency Matrix

```
+-----------------------------------------------+
|  USE Adjacency Matrix when:                   |
|                                               |
|  - Graph is DENSE                             |
|    (many edges, close to V^2 total)           |
|                                               |
|  - You frequently check "does edge X-Y exist?"|
|    (O(1) is perfect for this)                 |
|                                               |
|  - Graph is small (V is not too large)        |
|    V=1000 -> 1,000,000 cells (manageable)     |
|    V=100,000 -> 10^10 cells (too much!)       |
+-----------------------------------------------+

+-----------------------------------------------+
|  DON'T use when:                              |
|                                               |
|  - Graph is SPARSE (few edges)                |
|    Most cells will be 0 — wasted space        |
|                                               |
|  - V is very large                            |
|    V=10,000 -> 100,000,000 cells = ~400 MB    |
|                                               |
|  - You frequently iterate over neighbors      |
|    O(V) per vertex is inefficient when        |
|    most neighbors are empty (sparse graph)    |
+-----------------------------------------------+
```

---

## Adjacency Matrix vs Adjacency List Preview

```
Same graph with V=5, E=4 (sparse):

  Adjacency Matrix: 5x5 = 25 cells to store
    [ 0, 1, 0, 0, 0 ]
    [ 1, 0, 1, 0, 0 ]
    [ 0, 1, 0, 1, 0 ]
    [ 0, 0, 1, 0, 1 ]
    [ 0, 0, 0, 1, 0 ]
    -> 25 cells total, but only 8 are non-zero (waste!)

  Adjacency List: only stores actual edges
    0: [1]
    1: [0, 2]
    2: [1, 3]
    3: [2, 4]
    4: [3]
    -> 5 + 8 = 13 values total (more efficient)
```

---

## Key Takeaways

```
+----------------------------------------------------------+
|  1. A V x V grid: matrix[i][j] = 1 if edge i->j exists  |
|                                                          |
|  2. O(1) edge lookup — the main strength                 |
|     Just read matrix[i][j] — instant answer              |
|                                                          |
|  3. O(V^2) space — the main weakness for sparse graphs   |
|     V=1,000 = 1 million cells (most empty if sparse)     |
|                                                          |
|  4. Undirected graph: matrix is symmetric                |
|     matrix[i][j] always equals matrix[j][i]              |
|                                                          |
|  5. Finding all neighbors = scanning a full row: O(V)    |
|     Slow for sparse graphs where most entries are 0      |
|                                                          |
|  6. For weighted graphs: store weight in cell not 1      |
|     Use 0 or Infinity to mean "no edge"                  |
+----------------------------------------------------------+
```
