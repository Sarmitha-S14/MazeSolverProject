# 🤖 Maze Solver (Robot Navigation Using BFS)

A Java-based application that finds the shortest path for a robot in a maze using the Breadth First Search (BFS) algorithm.

# 📌 Project Information

| Field | Details |
|--------|---------|
| Register Number | 711524BBT042|
| Student Name | Sarmitha S |
| Project Title | Maze Solver (Robot Navigation) |
| Domain | Data Structures and Algorithms |
| Language | Java |
| Core Concepts | BFS, Queue, OOP, 2D Arrays, Graph Traversal |

 # 📖Overview

The Maze Solver (Robot Navigation) project is a Java-based application that helps a robot find the shortest path from a starting point (S) to a destination point (E) in a maze. The maze contains obstacles represented by walls (#), and the robot must avoid them while navigating. The project uses the Breadth First Search (BFS) algorithm, which guarantees the shortest path in an unweighted grid.

# ❓Problem Statement

Finding the shortest path in a maze is a common problem in robotics and pathfinding systems. The challenge is to guide a robot from a starting position to a destination while avoiding obstacles and minimizing the number of steps.

# 🎯Objectives

- Create a maze using a 2D array.
- Represent start, end, and blocked positions.
- Implement robot navigation.
- Find the shortest path using BFS.
- Calculate total steps.
- Demonstrate Graph Traversal concepts.

 # 🏗️ System Design

### Input

S = Start Position

E = End Position

#= Obstacle/Wall

. = Open Path

### Processing

- Create the maze using a 2D array.
- Initialize the robot at the start position.
- Apply Breadth First Search (BFS).
- Explore all possible paths.
- Find the shortest path to the destination.

### Output

Shortest Path Found!

Total Steps: 9


# ✨ Features

- Maze representation using a 2D array.
- Robot navigation from start to destination.
- Obstacle avoidance.
- BFS shortest path search.
- Step count calculation.
- Object-Oriented Programming implementation.


# 💻 Technology Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| JDK 17 | Development Environment |
| VS Code | Code Editor |
| GitHub | Version Control |
| BFS | Pathfinding Algorithm |


# 📊 Data Structures Used

### 1. Two-Dimensional Array

Used to store the maze structure.

### 2. Queue

Used in BFS traversal for exploring nodes level by level.

### 3. Boolean Array

Used to track visited positions.


# 📂 Project Structure

MazeSolverProject

├── Main.java

├── Maze.java

├── Robot.java

├── MazeSolver.java

└── README.md

# 🔄 Flow Diagram

```text
START
  |
  v
Create Maze
  |
  v
Initialize Robot
  |
  v
Apply BFS
  |
  v
Destination Reached?
  |
 +------+ 
 |      |
YES     NO
 |       |
 v       v
Display  Continue
Steps    Search
 |
 v
END
```

# ⚙️ Algorithms

## Breadth First Search (BFS)

1. Start from the robot's position.
2. Add the starting node to the queue.
3. Mark the node as visited.
4. Remove a node from the queue.
5. Check whether it is the destination.
6. Explore all valid neighboring cells.
7. Ignore walls and visited cells.
8. Add valid cells to the queue.
9. Continue until the destination is found.
10. Display the shortest path length.

### Time Complexity

O(V + E)

### Space Complexity

O(V)

# 🚀 Future Enhancements

- Allow users to enter custom maze layouts.
- Visualize the maze using a graphical user interface (GUI).
- Display the complete shortest path instead of only step count.
- Support multiple robots navigating simultaneously.
- Implement advanced pathfinding algorithms such as A* Search.
- Add dynamic obstacles and real-time navigation.
- Store maze configurations in files or databases.
- Generate random mazes automatically.

# 📚 Learning Outcomes

- Learned Object-Oriented Programming concepts.
- Implemented Breadth First Search (BFS).
- Understood Graph Traversal techniques.
- Used Queue data structures.
- Developed problem-solving skills.
- Learned GitHub repository management.
- Improved Java programming skills.


# 👨‍💻 Author

**Name:** Sarmitha S

**Project:** Maze Solver (Robot Navigation)

**Language:** Java


# 📄 License

This project is developed for educational and academic purposes as part of the Low-Level Design (LLD) Mini Project coursework.
