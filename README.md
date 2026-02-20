
---

# Perfect Matching — ALGO6 APNEE1

Java implementation of the perfect matching problem in a general graph, developed for the ALGO6 course (L3 Informatique).

## Project Overview

This project focuses on solving the **perfect matching problem** in a general (non necessarily bipartite) graph.

Given a graph ( G = (S, A) ), the objective is to determine whether there exists a **perfect matching**, i.e., a subset of edges such that:

* Each vertex is incident to exactly one selected edge.
* The number of selected edges is ( n/2 ), where ( n ) is the number of vertices.

If a perfect matching exists, the program outputs the list of edge numbers forming the matching.

## Approach

The implemented solution follows a brute-force strategy:

* Enumerate all subsets of edges of size ( n/2 )
* Check whether one of them forms a valid matching
* Stop when a perfect matching is found

Although correct, this approach is computationally expensive and serves as a reference implementation.

## Input Format

The program reads a graph from a file using the specified textual format:

* First line: number of vertices
* Following lines: arcs described as
  `arcNumber/origin+destination/->label`

Example:

```
8
1/1+8/->1
2/2+5/->1
3/3+6/->1
...
```

Vertex numbering in files starts at 1.

## Expected Output

* If a perfect matching is impossible (e.g., odd number of vertices):

  ```
  Couplage impossible
  ```

* If no perfect matching is found:

  ```
  Couplage non trouve
  ```

* If a perfect matching exists:

  ```
  Couplage trouve : 1,2,3,7
  ```

## Compilation and Execution

Compile:

```bash
javac *.java
```

Run:

```bash
java Couplage chemin/vers/fichier-graphe
```

Optional verification:

```bash
java Couplage exemples/graph.txt | ./verif_sortie.py
```

## Structure

* `Graphe.java` — Graph representation (adjacency lists)
* `Couplage.java` — Main program and matching algorithm
* Example graph files in `exemples/`

## Educational Objectives

* Manipulate graph data structures
* Work with combinatorial enumeration
* Implement matching validation
* Analyze algorithmic complexity
* Understand computational limits of brute-force methods

---

