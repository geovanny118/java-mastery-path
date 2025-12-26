# Chapter 1: Java Fundamentals 🚀

## Overview
This chapter covers the basic building blocks of the Java language. Even for experienced developers, revisiting these concepts is essential to understand how the **JVM (Java Virtual Machine)** handles execution and memory.

## Key Concepts Learned

### 1. The Entry Point (`public static void main`)
I explored the signature of the main method.
* **`String[] args`**: This is an array of sequences of characters (Strings) passed to the JVM at runtime.
* **Usage**: It is commonly used for passing configuration parameters, environment variables, or CLI commands.

### 2. Compilation vs. Execution
* **Compiler (`javac`)**: Translates `.java` source code into **Bytecode** (`.class` files).
* **Interpreter (`java`)**: The JVM executes the bytecode. This is the foundation of Java's platform independence ("Write Once, Run Anywhere").

### 3. Case Sensitivity & Syntax
Java is strictly case-sensitive. During my practice, I reinforced that `Main` and `main` are treated as different identifiers by the compiler.

## Practice Exercises

### `ExampleArgs.java`
In this exercise, I manipulated the **Run Configuration** in IntelliJ IDEA to pass arguments to the program.
* **Default behavior**: The program detects an empty array (length 0).
* **Modified behavior**: By passing `Mastery` as a program argument, I successfully triggered the logic to print the received input.

---
*Status: Completed* ✅