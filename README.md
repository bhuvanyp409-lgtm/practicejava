# Practice Java

Java programs I wrote over 20 days while learning core Java and data structures.

## Topics

- Classes, inheritance, interfaces and polymorphism
- Exception handling
- Sorting
- Binary trees and binary search trees (insert, search, traversals)
- Heaps and priority queues (k-th largest and smallest)
- Graph traversal (BFS and DFS)

## Running a program

Each file is a standalone program. Open the folder in IntelliJ IDEA and run any class with a `main` method, or from a terminal:

```bash
javac -d out src/sortingd10.java
java -cp out sortingd10
```

The tree programs use the `NodeTree` class in `src/prac1day16.java`, so compile them together:

```bash
javac -d out src/prac1day16.java src/BSTday17.java
java -cp out BSTday17
```
