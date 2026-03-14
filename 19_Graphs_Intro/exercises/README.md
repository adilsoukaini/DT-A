# Graph Introduction Exercises

## Exercise 1: Count Vertices and Edges

Implement `countVertices` and `countEdges` for an adjacency list graph.

For edges: sum all adjacency list sizes and divide by 2 (each undirected edge is stored twice).

---

## Exercise 2: Vertex Degree

Return the number of edges connected to a given vertex. This is the size of its adjacency list.

---

## Exercise 3: Is the Graph Connected?

Return true if every vertex is reachable from vertex 0. Use DFS or BFS starting from 0 and count visited vertices. If visited count equals total vertices, it's connected.

## How to Run

```
cd /home/adil/DT&A/19_Graphs_Intro/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
