# Exception Handling in Java

## 1. Introduction to Exception Handling

Exception handling is a mechanism in Java used to handle runtime problems so that the normal flow of a program can continue whenever possible.

An exception is an unwanted event that occurs during program execution.

### Why Exception Handling?
- Prevents unexpected program termination when an exception can be handled.
- Maintains normal program flow.
- Separates error-handling logic from normal logic.
- Helps build reliable applications.

---

## 2. Exception vs Error

Both Exception and Error are subclasses of `Throwable`.

| Exception | Error |
|---|---|
| Generally represents conditions an application may handle | Generally represents serious system or JVM problems |
| Often recoverable | Usually not recoverable |
| Can be handled using try-catch | Generally should not be caught for normal recovery |
| Example: IOException | Example: OutOfMemoryError |

### Throwable Hierarchy

```text
Object
  |
Throwable
  |
  |--- Error
  |     |--- OutOfMemoryError
  |     |--- StackOverflowError
  |     |--- VirtualMachineError
  |
  |--- Exception
        |--- IOException
        |--- SQLException
        |--- RuntimeException
              |--- NullPointerException
              |--- ArithmeticException
              |--- NumberFormatException
              |--- ClassCastException
              |--- ArrayIndexOutOfBoundsException
```

---

## 3. Checked vs Unchecked Exceptions

### Checked Exceptions

Checked exceptions are checked by the compiler.

A method must handle them using try-catch or declare them using throws.

Examples:
- IOException
- SQLException
- FileNotFoundException
- ClassNotFoundException

### Unchecked Exceptions

Unchecked exceptions are not checked by the compiler.

They are subclasses of RuntimeException.

Examples:
- NullPointerException
- ArithmeticException
- NumberFormatException
- ArrayIndexOutOfBoundsException
- ClassCastException

### Difference

| Checked | Unchecked |
|---|---|
| Compiler checks handling requirements | Compiler does not enforce handling |
| Must be caught or declared | Catching or declaring is optional |
| Subclasses of Exception excluding RuntimeException subclasses | RuntimeException and its subclasses |

---

## 4. Common Runtime Exceptions

| Exception | Cause |
|---|---|
| NullPointerException | Accessing a member through a null reference |
| ArithmeticException | Illegal integer arithmetic, such as division by zero |
| NumberFormatException | Invalid string-to-number conversion |
| ArrayIndexOutOfBoundsException | Accessing an invalid array index |
| ClassCastException | Invalid runtime type casting |

---

## 5. try-catch Block

The try-catch statement is used to handle exceptions.

### Syntax

```java
try {
    // Code that may throw an exception
}
catch (ExceptionType e) {
    // Exception handling code
}
```

- try: Contains risky code.
- catch: Handles a matching exception.
- e: Reference to the exception object.

### Important Rules

1. A try block must be followed by at least one catch or finally block.
2. Multiple catch blocks are allowed.
3. More specific exceptions must appear before their superclass.
4. Statements after the failing statement inside try are skipped.
5. Execution continues after a matching catch block.

### Useful Exception Methods

| Method | Description |
|---|---|
| getMessage() | Returns the exception message |
| toString() | Returns exception class name and message |
| printStackTrace() | Prints exception details and stack trace |

---

## 6. Nested try-catch

A try-catch block written inside another try or catch block is called nested try-catch.

It is useful when different sections of code require separate exception handling.

---

## 7. Multi-catch

Multi-catch allows multiple exception types to be handled in one catch block.

Introduced in Java 7.

### Syntax

```java
catch (IOException | SQLException e) {
    System.out.println("Operation failed");
}
```

Rules:
- Exception types must not have a subclass-superclass relationship.
- The multi-catch exception variable cannot be reassigned.
- Use it when different exceptions require the same handling logic.

---

## 8. finally Block

The finally block contains cleanup code that normally executes after try-catch processing.

### Syntax

```java
try {
    // Risky code
}
catch (Exception e) {
    // Handle exception
}
finally {
    // Cleanup code
}
```

### Important Points

1. Normally executes whether an exception occurs or not.
2. Executes even when an exception propagates without a matching catch.
3. Can be used with try without catch.
4. May not execute if the JVM terminates abruptly.
5. Avoid using return inside finally because it can override a return value or suppress an exception.

---

## 9. throw Keyword

The throw keyword explicitly throws an exception.

### Syntax

```java
throw new ArithmeticException("Invalid operation");
```

Important points:
- Used inside a method or block.
- Followed by an exception object.
- Can throw checked or unchecked exceptions.
- Only one exception object is thrown by a single throw statement.

---

## 10. throws Keyword

The throws keyword declares exceptions that a method may pass to its caller.

### Syntax

```java
void readFile() throws IOException {
    // File handling code
}
```

Important points:
- Written in the method declaration.
- Can declare multiple exception types.
- Does not handle exceptions.
- Checked exceptions must be caught or declared.

### throw vs throws

| throw | throws |
|---|---|
| Explicitly throws an exception | Declares possible exceptions |
| Used inside method or block | Used in method declaration |
| Followed by exception object | Followed by exception class names |
| Throws one exception per statement | Can declare multiple exceptions |

---

## 11. Exception Propagation

Exception propagation is the process by which an exception moves up the method call stack until a matching handler is found.

Important points:
- An exception first occurs in a method.
- If not handled, it propagates to the caller.
- The process continues up the call stack.
- If no handler is found, the thread terminates due to the uncaught exception.
- Checked exceptions must be caught or declared as they propagate through method declarations.

---

## 12. Custom Exceptions

Custom exceptions are user-defined exception classes.

They are created by extending:

- Exception: Creates a checked exception.
- RuntimeException: Creates an unchecked exception.

### Checked Custom Exception

```java
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}
```

### Unchecked Custom Exception

```java
class InvalidAgeException extends RuntimeException {

    InvalidAgeException(String message) {
        super(message);
    }
}
```

---

## 13. Exception Chaining

Exception chaining is the process of associating one exception with another original cause.

It preserves the underlying reason for a failure.

Example:

```java
try {
    // Some operation
}
catch (IOException e) {
    throw new RuntimeException("Operation failed", e);
}
```

The original exception is available through getCause().

---

## 14. Try-with-resources

Try-with-resources automatically closes resources after the try block completes.

Introduced in Java 7.

### Syntax

```java
try (FileReader reader = new FileReader("data.txt")) {
    // Read file
}
catch (IOException e) {
    System.out.println(e.getMessage());
}
```

Important points:
- Resources must implement AutoCloseable.
- Resources are closed automatically.
- Closing happens even if an exception occurs.
- It reduces resource leaks and cleanup code.

---

## 15. AutoCloseable and Closeable

### AutoCloseable

- Introduced in Java 7.
- Provides the close() method.
- Used by try-with-resources.
- Its close() method can throw Exception.

### Closeable

- Extends AutoCloseable.
- Mainly designed for I/O resources.
- Its close() method declares IOException.

---

## 16. Suppressed Exceptions

Suppressed exceptions occur when an exception is thrown while another exception is already being propagated, commonly during resource closing in try-with-resources.

Important method:

```java
getSuppressed()
```

It returns the exceptions suppressed by the primary exception.

---

## 17. Stack Trace and Debugging

A stack trace provides information about where an exception occurred and the sequence of method calls leading to it.

Useful methods:

```java
e.printStackTrace();
e.getMessage();
e.toString();
```

A stack trace helps identify:
- Exception type.
- Exception message.
- Class name.
- Method name.
- Line number.
- Method call sequence.

---

## 18. Uncaught Exception Handler

An uncaught exception handler is invoked when a thread terminates because of an exception that was not caught.

Java provides:

```java
Thread.setDefaultUncaughtExceptionHandler();
```

It can be used for logging and monitoring uncaught exceptions.

---

## 19. Exception Handling in Method Overriding

When overriding a method:

1. An overriding method can declare the same checked exceptions.
2. It can declare narrower checked exceptions.
3. It cannot introduce broader checked exceptions than the overridden method.
4. It can throw unchecked exceptions without these restrictions.

---

## 20. Exception Handling in Constructors

Constructors can throw exceptions.

Important points:
- Constructors can use try-catch.
- Constructors can declare exceptions using throws.
- Checked exceptions must be caught or declared.
- Constructor chaining and exception handling require careful design.

---

## 21. Exception Handling in Threads and CompletableFuture

### Threads

Exceptions thrown by a thread do not normally propagate to the thread that started it.

An uncaught exception handler can process exceptions that remain unhandled in a thread.

### CompletableFuture

CompletableFuture provides asynchronous exception-handling methods:

| Method | Purpose |
|---|---|
| exceptionally() | Recovers from an exception |
| handle() | Processes success or failure |
| whenComplete() | Observes success or failure without replacing the result normally |

---

## 22. Best Practices

1. Catch specific exceptions instead of catching Exception everywhere.
2. Never leave catch blocks empty.
3. Do not use exceptions for normal program flow.
4. Include meaningful exception messages.
5. Preserve the original cause when wrapping exceptions.
6. Use try-with-resources for resource management.
7. Avoid catching Error for ordinary application recovery.
8. Do not expose sensitive internal details in error messages.
9. Log exceptions with useful context.
10. Create custom exceptions when they add meaningful domain-specific information.

---

## 23. Important Interview Topics

- Exception vs Error
- Checked vs Unchecked Exceptions
- try-catch-finally execution flow
- Nested try-catch
- Multi-catch
- throw vs throws
- Exception propagation
- Custom checked and unchecked exceptions
- Exception chaining
- Try-with-resources
- AutoCloseable vs Closeable
- Suppressed exceptions
- Stack trace
- Uncaught exception handler
- Exception rules in method overriding
- Exception handling in constructors
- Exception handling in multithreading
- CompletableFuture exception handling
