||  JDK vs JRE vs JVM  ||

1. JVM (Java Virtual Machine):-

JVM stands for Java Virtual Machine.

- JVM executes Java bytecode.
- It provides runtime memory management.
- It handles garbage collection.
- It provides platform-specific execution of Java bytecode.

Important: JVM does not directly execute ".java" source code. It executes bytecode from ".class" files.

2. JRE (Java Runtime Environment):-

JRE stands for Java Runtime Environment.

It provides the environment required to run Java applications.

Conceptually, it contains:

- JVM
- Java class libraries
- Supporting runtime components

3. JDK (Java Development Kit):-

JDK stands for Java Development Kit.

It provides tools required to develop Java applications.

It includes:

- Java compiler ("javac")
- Java launcher ("java")
- Debugging and development tools
- Runtime components

4. Relationship:-

JDK provides development tools and runtime components. The runtime environment includes the JVM and supporting libraries.

5. Quick Comparison:-

Feature             |JVM            |    JRE            |    JDK
Executes bytecode   | Yes           |    Through JVM    |   Through runtime
Compiler            | No            |    No             |    Yes
Runtime libraries   | Uses them     | Yes               |    Yes
Development tools   | No            |    No             |    Yes


6. Important Interview Point:-

Modern Java distributions (including JDK 26) do not necessarily provide a separate traditional JRE installation. The JDK still provides everything needed to develop and run Java applications.




# JVM Architecture

## 1. Class Loader Subsystem

### Three Stages
1. Loading
2. Linking
3. Initialization

### Types of Class Loaders
1. Bootstrap ClassLoader
2. Platform ClassLoader
3. Application ClassLoader


# JVM Runtime Data Areas

## 1. Heap Memory
- Stores objects and arrays.
- Shared among threads.
- Managed by Garbage Collector.
- Configured using -Xms and -Xmx.

## 2. Stack Memory
- Stores method frames.
- Each thread has its own stack.
- Stores local variables and intermediate computations.
- Excessive recursion can cause StackOverflowError.

## Heap vs Stack:-

3. Method Area

- Stores class metadata and runtime constant-pool information.
- Shared among threads.
- Maintains method and field information.

4. PC Register

- Tracks the current JVM instruction for a thread.
- Each thread has its own PC Register.
- Its value is undefined during native method execution.

5. Native Method Stack

- Supports native method execution.
- Native methods are commonly declared using the "native" keyword.
- Implementation is JVM-specific.

Complete Runtime Data Areas

1. Heap
2. JVM Stack
3. Method Area
4. PC Register
5. Native Method Stack


# JVM Execution Engine

## 1. Interpreter
- Executes bytecode instructions.

## 2. JIT Compiler
- Just-In-Time Compiler.
- Compiles frequently executed code into native machine code.
- Applies runtime optimizations.

## 3. Garbage Collector
- Reclaims heap memory occupied by unreachable objects.
- Collection is not immediate or guaranteed at a specific time.


## JVM Execution Flow – How Java Code Runs

Java follows a sequence of steps to execute a program.

1. Source Code (.java)

- A programmer writes Java code in a ".java" file.
- Example: "Main.java"

2. Compilation

- The Java compiler ("javac") compiles source code.
- It converts Java source code into bytecode.
- Command:

javac Main.java

3. Bytecode (.class)

- Compilation generates a ".class" file.
- This file contains Java bytecode.
- Bytecode is platform-independent.

4. Class Loading

- The Class Loader loads required ".class" files into JVM memory.
- It loads classes when they are needed.

5. Bytecode Verification

- The Bytecode Verifier checks bytecode for validity and safety-related constraints.
- It helps prevent invalid bytecode from executing.

6. Execution Engine

The Execution Engine executes the bytecode.

Its main components include:

Interpreter

- Executes bytecode instructions.
- Executes instructions as the program runs.

JIT Compiler

- Identifies frequently executed code.
- Compiles hot code into native machine code.
- Improves execution performance.

7. Program Output

- The JVM executes the program.
- The program produces the expected output.

Complete Execution Flow

Java Source Code (.java)
↓
Java Compiler (javac)
↓
Bytecode (.class)
↓
Class Loader
↓
Bytecode Verification
↓
Execution Engine (Interpreter + JIT)
↓
Program Output

Important Commands

Compile:

javac Main.java

Run:

java Main

Important Points

- ".java" contains Java source code.
- ".class" contains Java bytecode.
- "javac" is the Java compiler.
- "java" is the Java application launcher.
- JVM executes Java bytecode.
- JIT improves performance by compiling frequently executed code into native machine code.
- Java is platform-independent because compatible JVMs can execute the same bytecode on different platforms.