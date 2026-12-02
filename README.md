# Learning Java

A comprehensive repository documenting my Java learning journey, covering core Java fundamentals, object-oriented programming, data structures, algorithms, database connectivity, multithreading, and practical assignments.

## Overview

This repository contains Java programs and exercises accumulated throughout my learning journey, organized by topic for easy navigation. It includes:

- **Core Java Fundamentals** - Variables, operators, conditionals, loops, patterns, methods, recursion
- **Arrays & Strings** - Array operations, string manipulation, and related problems
- **Object-Oriented Programming** - Classes, inheritance, polymorphism, abstraction, encapsulation, interfaces, lambda expressions
- **Collections Framework** - Lists, sets, maps, queues, and collection problems
- **Data Structures & Algorithms** - Searching, sorting, stacks, queues, linked lists, trees, graphs
- **Bitwise Operations** - Bit manipulation and binary operations
- **Exception Handling** - Try-catch, multiple catch blocks, custom exceptions
- **File Handling** - Reading/writing files, streams
- **Database Connectivity** - JDBC, database projects
- **Multithreading & Concurrency** - Threads, synchronization, semaphores, producer-consumer, blocking queues
- **Academic Assignments** - Coursework and practical assignments
- **Projects** - Larger practical implementations

## Repository Structure

```
Learning_Java/
├── 01_Fundamentals/
│   ├── variables/
│   ├── operators/
│   ├── conditionals/
│   ├── loops/
│   ├── patterns/
│   ├── methods/
│   ├── recursion/
│   └── basic_programs/
├── 02_Arrays/
│   ├── one_dimensional/
│   ├── multidimensional/
│   └── array_problems/
├── 03_Strings/
│   ├── string_manipulation/
│   └── string_problems/
├── 04_Object_Oriented_Programming/
│   ├── classes_and_objects/
│   ├── constructors/
│   ├── inheritance/
│   ├── polymorphism/
│   ├── abstraction/
│   ├── encapsulation/
│   ├── interfaces/
│   ├── lambda_expressions/
│   └── oop_assignments/
├── 05_Collections_Framework/
│   ├── lists/
│   ├── sets/
│   ├── maps/
│   ├── queues/
│   └── collection_problems/
├── 06_Data_Structures_and_Algorithms/
│   ├── searching/
│   ├── sorting/
│   ├── stacks/
│   ├── queues/
│   ├── linked_lists/
│   ├── trees/
│   ├── graphs/
│   └── algorithm_problems/
├── 07_Bitwise_Operations/
├── 08_Exception_Handling/
├── 09_File_Handling/
├── 10_Database_Connectivity/
│   ├── jdbc/
│   └── database_projects/
├── 11_Multithreading_and_Concurrency/
│   ├── threads/
│   ├── synchronization/
│   ├── semaphores/
│   ├── producer_consumer/
│   ├── blocking_queues/
│   └── concurrency_problems/
├── 12_Assignments/
│   ├── assignment_01/
│   ├── assignment_02/
│   ├── practicals/
│   └── miscellaneous/
├── 13_Projects/
│   ├── project_01/
│   ├── project_02/
│   └── project_03/
├── notes/
├── build/
│   └── classes/
├── .gitignore
└── README.md
```

## Topics

| Topic | Description |
|-------|-------------|
| [Java Fundamentals](01_Fundamentals/) | Basic Java syntax, operators, loops, conditions, patterns, methods, and recursion |
| [Arrays](02_Arrays/) | Array operations, one-dimensional, multidimensional, and array problems |
| [Strings](03_Strings/) | String manipulation and exercises |
| [OOP](04_Object_Oriented_Programming/) | Classes, inheritance, interfaces, polymorphism, constructors, lambda expressions |
| [Collections](05_Collections_Framework/) | Java Collections Framework - lists, sets, maps, queues |
| [DSA](06_Data_Structures_and_Algorithms/) | Data structures and algorithms - searching, sorting, stacks, etc. |
| [Bitwise Operations](07_Bitwise_Operations/) | Bit manipulation and binary operations |
| [Exception Handling](08_Exception_Handling/) | Exception handling techniques |
| [File Handling](09_File_Handling/) | File I/O operations |
| [Database Connectivity](10_Database_Connectivity/) | JDBC and database-related examples |
| [Concurrency](11_Multithreading_and_Concurrency/) | Threads, synchronization, semaphores, producer-consumer |
| [Assignments](12_Assignments/) | Academic assignments and practicals |
| [Projects](13_Projects/) | Larger practical implementations |

## Projects and Assignments

### Database Project
- **[Smart Student Management System](10_Database_Connectivity/jdbc/)** - A complete JDBC application with student registration, producer-consumer pattern, semaphore-based concurrency control, and report generation. Requires MySQL database and `mysql-connector-j-26.10.0.jar`.

### Assignments
- **[Assignment 01](12_Assignments/assignment_01/)** - ArrayList deduplication, file handling with multiple catch blocks, and other exercises
- **[Assignment 02](12_Assignments/assignment_02/)** - Even/odd number printing, Cafeteria management, abstract class exercises
- **[Practicals](12_Assignments/practicals/)** - Classwork practical exercises

## Compilation and Execution

### Compile a Single Java File

```bash
javac -d build/classes path/to/File.java
```

### Run a Compiled Class

```bash
java -cp build/classes ClassName
```

### Example: Compile and Run a Basic Program

```bash
# Compile
javac -d build/classes 01_Fundamentals/basic_programs/Main.java

# Run
java -cp build/classes Main
```

### Example: Compile and Run Files with Dependencies

```bash
# Compile multiple related files
javac -d build/classes 04_Object_Oriented_Programming/inheritance/*.java

# Run
java -cp build/classes Main
```

### Example: Compile and Run the JDBC Project

```bash
# Compile (requires mysql-connector-j-26.10.0.jar in classpath)
javac -cp "10_Database_Connectivity/jdbc/mysql-connector-j-26.10.0.jar" -d build/classes 10_Database_Connectivity/jdbc/*.java

# Run
java -cp "build/classes:10_Database_Connectivity/jdbc/mysql-connector-j-26.10.0.jar" Main
```

### Compile Multiple Interconnected Files

```bash
# Using source path
javac -sourcepath 04_Object_Oriented_Programming/inheritance -d build/classes 04_Object_Oriented_Programming/inheritance/*.java
```

## Repository Conventions

- **Source files** are stored in their respective topic directories under the numbered topic folders
- **Compiled `.class` files** are generated in `build/classes/` (excluded from Git via `.gitignore`)
- **Generated build artifacts** are ignored by Git
- **README links** provide clickable navigation to each major directory
- **Package declarations** have been removed from source files to work with the flat directory structure
- **External dependencies** (like MySQL Connector JAR) are kept in the project directories where needed

## Notes

The [`notes/`](notes/) directory contains:
- `notes.md` - Comprehensive Markdown notes covering Java basics, memory model, static vs instance members, accessibility rules, and more
- `notes.txt` - Additional text notes
- Classwork notes from various dates

## Requirements

- **Java 8+** (tested with Java 17+)
- **MySQL Server** (for JDBC project)
- **mysql-connector-j-26.10.0.jar** (included in `10_Database_Connectivity/jdbc/` for the database project)

## License

This is a personal learning repository. All code is for educational purposes.