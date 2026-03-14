# Adjacency Matrix Exercises

## Exercise 1: Count Edges

Sum all 1s in the matrix and divide by 2 (each undirected edge is stored in both `matrix[u][v]` and `matrix[v][u]`).

---

## Exercise 2: Path of Length 2

Check if there's a path from `u` to `v` using exactly one intermediate vertex. For every vertex `k`, check if `matrix[u][k]==1` AND `matrix[k][v]==1`.

---

## Exercise 3: Convert to Adjacency List

Print the graph as an adjacency list by reading each row: for row `i`, every column `j` where `matrix[i][j]==1` is a neighbor.

## How to Run

```
cd /home/adil/DT&A/20_Adjacency_Matrix/exercises
javac ExerciseSandbox.java && java ExerciseSandbox
```
