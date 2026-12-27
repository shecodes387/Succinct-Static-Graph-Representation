# 📊 Succinct Static Graph Representation

Graph Creation, Query Processing & Visualization Using Java

## 📌 Overview

Succinct Static Graph Representation is a Java-based desktop application developed using Java Swing. It provides a graphical interface for creating, managing, querying, and visualizing static graphs.

The application uses BitSet-based adjacency representation to store graph connections and provides different operations to explore graph structures.

It also includes graph visualization, node selection, neighbor highlighting, degree calculation, and memory performance estimation.

## ✨ Features

- Graph Creation: Create a graph by specifying the total number of nodes.
- Edge Management: Add edges between nodes using their IDs.
- Graph Locking: Lock the graph to prevent further edge additions through the interface.
- Neighbor Query: Find all neighboring nodes of a selected node.
- Degree Calculation: Calculate the degree of a selected node.
- Memory Performance: Display an estimated memory comparison between adjacency matrix and BitSet-based representation.
- Graph Visualization: View the graph through an interactive graphical interface.
- Node Highlighting: Select a node to highlight its neighboring nodes.
- Multiple Edges: Maintain edge multiplicity information.
- Self-Loops: Support self-loop edges.
- User-Friendly Interface: Modern Java Swing GUI with gradient buttons and organized navigation panels.

## 🛠️ Technologies Used

- Programming Language: Java
- GUI Framework: Java Swing
- Graphics: Java AWT
- Data Structures:
  - BitSet
  - HashMap
  - HashSet
  - Map
  - Set
- Core Concepts:
  - Graph Representation
  - Graph Traversal and Queries
  - Object-Oriented Programming (OOP)
  - Event Handling
  - Graph Visualization
  - Memory Estimation
  - Static Graph Data Structures
- IDE: NetBeans / IntelliJ IDEA / Eclipse / VS Code

## ▶️ How to Run

**Prerequisites**

Before running the application, make sure you have:

- Java Development Kit (JDK) installed.
- Java-supported IDE or terminal.
- Java compiler (javac).

**Step 1:** Clone the Repository

Open your terminal and run:

git clone https://github.com/shecodes387/Succinct-Static-Graph-Representation.git

**Step 2:** Navigate to the Project Folder

cd Succinct-Static-Graph-Representation

**Step 3:** Compile the Java Source Code

javac -d out src/succinctstaticgraphgui/SuccinctStaticGraphGUI.java

**Step 4:** Run the Application

java -cp out succinctstaticgraphgui.SuccinctStaticGraphGUI

**Step 5:** Use the Application

1. Open Graph Creation.
2. Enter the total number of nodes.
3. Click Create Graph.
4. Enter source and destination node IDs.
5. Click Add Edge to connect nodes.
6. Click Lock Graph when graph creation is complete.
7. Open Perform Queries to explore neighbors, calculate degree, and view memory estimates.
8. Open Graph Visualization to view and interact with the graph.

## 🎯 Project Objective

The objective of this project is to demonstrate graph data structures, BitSet-based adjacency representation, graph query operations, and interactive graph visualization using Java.

It provides practical experience in implementing data structures and developing graphical desktop applications.

## 🚀 Future Improvements

- Implement a more accurate succinct graph encoding.
- Improve memory usage calculations.
- Add graph export and import functionality.
- Support dynamic graph updates.
- Improve graph layout and visualization.
- Add advanced graph algorithms such as BFS and DFS.
- Improve graph validation and error handling.

## 👩‍💻 Author

**Nida Eman**

BS Computer Science

University of Mianwali, Pakistan

---

⭐ If you find this project interesting, don't forget to star the repository!
