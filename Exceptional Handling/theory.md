# Java Exception Handling — Theory Notes

# Part 1: Fundamentals

## 1. Introduction to Exception Handling

### What is Exception Handling?

Exception Handling is a mechanism in Java used to handle unexpected situations that occur during program execution.

An exception interrupts the normal flow of program execution.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
        System.out.println(result);
    }
}
```

**Output:**

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

The statement after the division is never executed.

### Why is Exception Handling Required?

- Prevents abnormal program termination when an exception can be handled.
- Maintains the normal flow of execution after handling an exception.
- Separates error-handling code from normal application logic.
- Helps developers identify and debug problems.
- Improves application reliability.

### Keywords Used in Exception Handling

| Keyword | Purpose |
|---|---|
| try | Contains code that may throw an exception. |
| catch | Handles an exception. |
| finally | Contains cleanup code that normally executes after try-catch. |
| throw | Explicitly throws an exception. |
| throws | Declares exceptions that a method may pass to its caller. |

**Important:** Exception Handling does not prevent an exception from occurring. It provides a mechanism to handle it.

---

## 2. Types of Programming Errors

Programming errors are generally classified into three categories.

### 1. Syntax Errors (Compile-time Errors)

These errors occur when Java syntax or language rules are violated.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello")
    }
}
```

**Output:**

```text
Compilation Error: ';' expected
```

The compiler detects the missing semicolon.

### 2. Runtime Errors

These occur while the program is executing.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
    }
}
```

**Output:**

```text
ArithmeticException: / by zero
```

### 3. Logical Errors

The program compiles and executes, but produces an incorrect result because the logic is wrong.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        int length = 10;
        int breadth = 5;

        int area = 2 * (length + breadth);

        System.out.println(area);
    }
}
```

**Output:**

```text
30
```

The program calculates the perimeter of a rectangle instead of its area.

The correct formula is:

```java
int area = length * breadth;
```

### Comparison

| Error Type | Detected When | Example |
|---|---|---|
| Syntax | Compilation | Missing semicolon |
| Runtime | Execution | Division by zero |
| Logical | During testing or review | Incorrect formula |

**Interview Point:** Runtime errors and Java exceptions are related concepts, but they are not interchangeable. Java can represent runtime failures through both Exception and Error objects.

---

## 3. Exception vs Error

Both Exception and Error are subclasses of the Throwable class.

### What is an Exception?

An Exception represents a condition that an application may need to handle.

Examples:

- ArithmeticException
- NullPointerException
- IOException
- NumberFormatException
- SQLException

### What is an Error?

An Error represents a serious problem generally associated with the JVM or runtime environment.

Examples:

- OutOfMemoryError
- StackOverflowError
- NoClassDefFoundError

Applications generally should not attempt to recover from serious JVM errors.

### Difference Between Exception and Error

| Exception | Error |
|---|---|
| Represents application-level exceptional conditions. | Represents serious system or JVM problems. |
| May be handled by application code. | Usually not handled by application code. |
| Includes checked and unchecked types. | Unchecked. |
| Example: IOException | Example: OutOfMemoryError |

**Important Interview Point:**

Both Exception and Error extend Throwable directly.

---

## 4. Exception Hierarchy

Java provides a built-in exception hierarchy under the Throwable class.

### Hierarchy

```text
                 Object
                    |
                Throwable
                /       \
          Exception     Error
              |           |
       RuntimeException   VirtualMachineError
          /       \          /       \
 ArithmeticException       OutOfMemoryError
 NullPointerException      StackOverflowError
```

The diagram shows selected classes, not the complete hierarchy.

### Important Classes

**1. Throwable**

- Root class for Java exceptions and errors.
- Provides methods to retrieve messages, causes, and stack traces.

**2. Exception**

- Represents conditions that applications may handle.
- Contains checked exceptions and unchecked RuntimeException subclasses.

**3. RuntimeException**

- Subclass of Exception.
- Represents unchecked exceptions.
- Compiler does not force the programmer to catch or declare these exceptions.

**4. Error**

- Represents serious problems.
- Compiler does not force the programmer to catch or declare errors.

### Important Methods of Throwable

| Method | Description |
|---|---|
| getMessage() | Returns the detail message. |
| toString() | Returns the exception class name and message. |
| printStackTrace() | Prints the stack trace to standard error by default. |
| getCause() | Returns the underlying cause, if present. |
| getSuppressed() | Returns suppressed exceptions. |

**Interview Point:** RuntimeException extends Exception, not Throwable directly.

---

## 5. Checked vs Unchecked Exceptions

Java exceptions are commonly classified into checked and unchecked exceptions.

### 1. Checked Exceptions

Checked exceptions are checked by the compiler.

The programmer must either:

- Handle them using try-catch.
- Declare them using throws.

**Example:**

```java
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        try {
            FileReader reader = new FileReader("data.txt");
            reader.close();
        } catch (IOException e) {
            System.out.println("File operation failed");
        }
    }
}
```

**Output if the file does not exist:**

```text
File operation failed
```

### 2. Unchecked Exceptions

Unchecked exceptions are not checked by the compiler for handling or declaration.

They are subclasses of RuntimeException.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
    }
}
```

**Output:**

```text
ArithmeticException: / by zero
```

### Difference

| Checked Exception | Unchecked Exception |
|---|---|
| Checked by compiler. | Not checked by compiler for handling or declaration. |
| Must be caught or declared. | Catching or declaring is optional. |
| Subclasses of Exception other than RuntimeException and its subclasses. | RuntimeException and its subclasses. |
| Example: IOException | Example: NullPointerException |

**Important:** The exception itself occurs at runtime. The compiler checks whether checked exceptions are handled or declared.

---

## 6. Common Built-in Exceptions

Java provides several predefined exception classes.

### Common Unchecked Exceptions

| Exception | Cause |
|---|---|
| ArithmeticException | Invalid arithmetic operation, such as integer division by zero. |
| NullPointerException | Accessing a member through a null reference. |
| ArrayIndexOutOfBoundsException | Accessing an invalid array index. |
| StringIndexOutOfBoundsException | Accessing an invalid string index. |
| NumberFormatException | Converting an invalid string into a numeric value. |
| ClassCastException | Performing an invalid type cast. |
| IllegalArgumentException | Passing an inappropriate argument to a method. |

### Common Checked Exceptions

| Exception | Cause |
|---|---|
| IOException | Input/output operation failure. |
| FileNotFoundException | Requested file cannot be found or opened. |
| SQLException | Database access or processing problem. |
| ClassNotFoundException | Required class cannot be located during explicit class loading. |
| InterruptedException | A thread is interrupted while waiting or sleeping. |

### Important Example: ArithmeticException

```java
int result = 10 / 0;
```

Integer division by zero throws ArithmeticException.

**Important:** Floating-point division by zero behaves differently.

```java
System.out.println(10.0 / 0.0);
```

**Output:**

```text
Infinity
```

---

# Part 2: Basic Exception Handling

## 7. try-catch Block

The try-catch block is used to handle exceptions that may occur during program execution.

### Syntax

```java
try {
    // Risky code
} catch (ExceptionType e) {
    // Exception handling code
}
```

### Working of try-catch

1. The JVM executes statements inside try.
2. If no exception occurs, the catch block is skipped.
3. If an exception occurs, the remaining statements in try are skipped.
4. The first compatible catch block handles the exception.
5. After successful handling, execution continues after the try-catch structure.

### Example

```java
public class Main {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues");
    }
}
```

**Output:**

```text
Cannot divide by zero
Program continues
```

### Important Points

- A try block must be followed by at least one catch block or a finally block, unless it uses try-with-resources.
- A catch block handles only compatible exception types.
- Statements after the statement that throws an exception are skipped within that try block.
- If no matching catch block exists, the exception propagates to the caller.

---

## 8. Multiple Catch Blocks

A single try block can have multiple catch blocks to handle different exception types separately.

### Syntax

```java
try {
    // Risky code
} catch (ArithmeticException e) {
    // Handle arithmetic exception
} catch (NullPointerException e) {
    // Handle null pointer exception
} catch (Exception e) {
    // Handle other exceptions
}
```

### Example

```java
public class Main {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception handled");

        } catch (NullPointerException e) {
            System.out.println("Null pointer exception handled");

        } catch (Exception e) {
            System.out.println("General exception handled");
        }
    }
}
```

**Output:**

```text
Arithmetic exception handled
```

### Catch Block Ordering

Specific exception types must appear before their superclass types.

**Invalid Example:**

```java
try {
    // Code
} catch (Exception e) {
    // General handling
} catch (ArithmeticException e) {
    // Unreachable catch
}
```

This causes a compile-time error because ArithmeticException is already covered by Exception.

**Interview Point:** Only the first compatible catch block executes.

---

## 9. Nested try-catch

A nested try-catch means placing one try-catch structure inside another try or catch block.

### Example

```java
public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Outer try started");

            try {
                int result = 10 / 0;

            } catch (ArithmeticException e) {
                System.out.println("Inner exception handled");
            }

            System.out.println("Outer try continues");

        } catch (Exception e) {
            System.out.println("Outer exception handled");
        }
    }
}
```

**Output:**

```text
Outer try started
Inner exception handled
Outer try continues
```

### How Nested try-catch Works

**Case 1: Inner catch handles the exception**

- Inner catch executes.
- Execution continues after the inner try-catch.
- Outer catch does not execute for that handled exception.

**Case 2: Inner catch cannot handle the exception**

- The exception propagates to the enclosing try.
- A matching outer catch may handle it.

### Important Points

- A try-catch can be nested inside another try block.
- A try-catch can also be nested inside a catch block.
- Nested exception handling is useful when different operations need separate handling logic.

---

## 10. Multi-catch Block and Its Restrictions

Multi-catch was introduced in Java 7.

It allows multiple unrelated exception types to be handled using a single catch block.

### Syntax

```java
try {
    // Risky code
} catch (ExceptionType1 | ExceptionType2 e) {
    // Common handling logic
}
```

### Example

```java
import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        try {
            if (args.length > 0) {
                throw new IOException("File problem");
            } else {
                throw new SQLException("Database problem");
            }

        } catch (IOException | SQLException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
```

**Output without command-line arguments:**

```text
Exception handled: Database problem
```

### Restrictions of Multi-catch

**1. Related exception types cannot be combined.**

Invalid:

```java
catch (Exception | IOException e) {
    // Compile-time error
}
```

Reason: IOException is a subclass of Exception.

**2. Multi-catch parameter is implicitly final.**

Invalid:

```java
catch (IOException | SQLException e) {
    e = new IOException(); // Compile-time error
}
```

The parameter cannot be reassigned.

**3. Exception alternatives must not have a subclass-superclass relationship.**

Valid:

```java
catch (IOException | SQLException e) {
    System.out.println(e.getMessage());
}
```

### Multiple Catch vs Multi-catch

| Multiple Catch | Multi-catch |
|---|---|
| Uses multiple catch blocks. | Uses one catch block. |
| Each block can have separate handling logic. | All alternatives share common handling logic. |
| Different messages and actions can be performed. | Same handling code is executed. |

**Interview Point:** Multi-catch reduces duplicate code when different unrelated exception types require the same handling logic.

---

# Revision Checklist

- [ ] Understand the Exception Handling mechanism.
- [ ] Differentiate syntax, runtime, and logical errors.
- [ ] Understand Exception vs Error.
- [ ] Remember the Throwable hierarchy.
- [ ] Differentiate checked and unchecked exceptions.
- [ ] Identify common built-in exceptions.
- [ ] Understand try-catch execution flow.
- [ ] Understand multiple catch blocks and catch ordering.
- [ ] Understand nested try-catch and exception propagation.
- [ ] Understand multi-catch restrictions.