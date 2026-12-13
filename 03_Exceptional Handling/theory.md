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




# Java Exception Handling – Day 2 Theory

## Advanced Exception Handling Concepts

This document covers 10 advanced topics of Java Exception Handling for technical interviews and practical development.

---

# 1. throw vs throws

## 1.1 What is throw?

- `throw` is a Java keyword used to explicitly throw an exception.
- It is written inside a method or block.
- It is followed by an exception object.
- It transfers control to the nearest matching catch block or propagates the exception.

### Syntax

```java
throw new ArithmeticException("Invalid operation");
```

### Example

```java
public class Main {
    public static void main(String[] args) {

        int age = 15;

        if (age < 18) {
            throw new ArithmeticException("Not eligible");
        }

        System.out.println("Eligible");
    }
}
```

## 1.2 What is throws?

- `throws` is used in a method or constructor declaration.
- It declares exceptions that may be propagated by that method or constructor.
- It informs the caller that the declared exceptions may need to be handled.
- It does not handle an exception by itself.

### Syntax

```java
void readFile() throws IOException {
    // File handling code
}
```

## 1.3 Difference Between throw and throws

| throw | throws |
|---|---|
| Used to explicitly throw an exception | Used to declare possible exceptions |
| Written inside a method or block | Written in method or constructor declaration |
| Followed by an exception object | Followed by exception class names |
| Throws one exception object at a time | Can declare multiple exception types |
| Transfers control to exception handling | Places handling responsibility on the caller when applicable |

## 1.4 Can throw and throws be used together?

Yes.

```java
public class Main {

    static void checkAge(int age) throws Exception {

        if (age < 18) {
            throw new Exception("Not eligible");
        }
    }

    public static void main(String[] args) {

        try {
            checkAge(15);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

## Important Interview Points

1. `throw` explicitly throws an exception object.
2. `throws` declares exceptions in a method or constructor signature.
3. Checked exceptions must be caught or declared.
4. Unchecked exceptions do not require mandatory declaration.
5. Both keywords can be used together.

---

# 2. Advanced Exception Propagation

## 2.1 What is Exception Propagation?

Exception propagation is the process through which an exception moves from one method to its calling method until a matching catch block handles it.

If no matching catch block is found, the exception remains uncaught and reaches the thread's uncaught exception handling mechanism.

## 2.2 How Exception Propagation Works

1. An exception occurs inside a method.
2. Java checks whether a matching catch block exists.
3. If no matching catch block exists, the method terminates abnormally.
4. The exception moves to the calling method.
5. This process continues until a matching catch block is found or the exception remains uncaught.

## 2.3 Example

```java
public class Main {

    static void method3() {
        int result = 10 / 0;
    }

    static void method2() {
        method3();
    }

    static void method1() {
        method2();
    }

    public static void main(String[] args) {

        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled");
        }
    }
}
```

### Output

```text
Exception handled
```

## 2.4 Exception Propagation in Checked and Unchecked Exceptions

### Checked Exceptions

- Checked exceptions must be caught or declared using `throws`.
- If a method does not handle a checked exception, it must declare it.

### Unchecked Exceptions

- Unchecked exceptions do not require mandatory handling or declaration.
- They can propagate through method calls without using `throws`.

## 2.5 Exception Propagation in Constructors

Constructors can also declare exceptions using `throws`.

If a parent constructor declares a checked exception, the child constructor must handle or declare that exception when invoking the parent constructor.

## Important Interview Points

1. Exception propagation follows the call stack.
2. A matching catch block stops propagation.
3. Unhandled exceptions reach the thread's uncaught exception handling mechanism.
4. Checked exceptions must be caught or declared.
5. Constructors can declare exceptions.

---

# 3. Custom Checked and Unchecked Exceptions

## 3.1 What are Custom Exceptions?

Custom exceptions are user-defined exception classes created to represent application-specific error conditions.

Java allows developers to create their own exception classes by extending existing exception classes.

## 3.2 Custom Checked Exception

A custom checked exception is created by extending the `Exception` class.

### Example

```java
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}
```

### Using Custom Checked Exception

```java
public class Main {

    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
    }

    public static void main(String[] args) {

        try {
            checkAge(15);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### Output

```text
Age must be 18 or above
```

## 3.3 Custom Unchecked Exception

A custom unchecked exception is created by extending the `RuntimeException` class.

### Example

```java
class InvalidBalanceException extends RuntimeException {

    InvalidBalanceException(String message) {
        super(message);
    }
}
```

### Using Custom Unchecked Exception

```java
public class Main {

    static void withdraw(int balance) {

        if (balance < 0) {
            throw new InvalidBalanceException("Invalid balance");
        }
    }

    public static void main(String[] args) {

        withdraw(-100);
    }
}
```

## 3.4 Difference Between Custom Checked and Unchecked Exceptions

| Custom Checked Exception | Custom Unchecked Exception |
|---|---|
| Extends Exception | Extends RuntimeException |
| Checked at compile time | Not checked at compile time |
| Must be caught or declared | Catching or declaring is optional |
| Suitable for recoverable conditions | Suitable for programming errors or invalid states |

## 3.5 Role of super(message)

The `super(message)` statement calls the parent exception constructor and passes the message to it.

This allows methods such as `getMessage()` to retrieve the custom exception message.

## Important Interview Points

1. Custom checked exceptions extend `Exception`.
2. Custom unchecked exceptions extend `RuntimeException`.
3. `super(message)` passes the message to the parent constructor.
4. Custom exceptions help represent application-specific failures.
5. Use meaningful exception names and messages.

---

# 4. Exception Chaining and Wrapping

## 4.1 What is Exception Chaining?

Exception chaining is a mechanism in Java that connects one exception with another original exception.

It preserves the original cause of an error when a new exception is thrown.

## 4.2 What is Exception Wrapping?

Exception wrapping means creating a new exception and attaching the original exception as its cause.

This is useful when converting a low-level exception into a more meaningful application-level exception.

## 4.3 Example

```java
public class Main {

    public static void main(String[] args) {

        try {

            try {
                int number = Integer.parseInt("ABC");
            } catch (NumberFormatException e) {

                throw new IllegalArgumentException(
                    "Invalid input received", e
                );
            }

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
            System.out.println(e.getCause());
        }
    }
}
```

### Output

```text
Invalid input received
java.lang.NumberFormatException: For input string: "ABC"
```

## 4.4 Important Methods

| Method | Description |
|---|---|
| getCause() | Returns the original cause |
| getMessage() | Returns the exception message |
| printStackTrace() | Prints exception details and stack trace |
| initCause() | Sets the cause of an exception when permitted |

## 4.5 Wrapper Exception vs Original Exception

In the above example:

- `IllegalArgumentException` is the new or wrapper exception.
- `NumberFormatException` is the original exception.
- `getCause()` returns the original exception.

## Important Interview Points

1. Exception chaining preserves the original cause.
2. Exception wrapping creates a new exception around an existing exception.
3. `getCause()` retrieves the original cause.
4. It helps maintain useful debugging information.
5. It is commonly used in application and service layers.

---

# 5. try-with-resources

## 5.1 What is try-with-resources?

Try-with-resources is a Java feature introduced in Java 7.

It automatically closes resources after the try block finishes.

It is commonly used with:

- File handling
- Database connections
- Input and output streams
- Readers and writers

## 5.2 Syntax

```java
try (ResourceType resource = new ResourceType()) {

    // Resource operations

} catch (Exception e) {

    // Exception handling
}
```

## 5.3 Example

```java
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try (FileReader reader = new FileReader("data.txt")) {

            System.out.println("File opened");

        } catch (IOException e) {

            System.out.println("File error");
        }
    }
}
```

## 5.4 How Does It Work?

1. Resource is created inside the try parentheses.
2. Java executes the try block.
3. After execution, Java automatically closes the resource.
4. Closing happens even if an exception occurs inside the try block.

## 5.5 Multiple Resources

Multiple resources can be declared in a single try-with-resources statement.

```java
try (
    FileReader reader = new FileReader("input.txt");
    BufferedReader bufferedReader = new BufferedReader(reader)
) {

    System.out.println(bufferedReader.readLine());

} catch (IOException e) {

    System.out.println(e.getMessage());
}
```

### Important Rule

Resources are closed in reverse order of declaration.

This means the last declared resource closes first.

## 5.6 Java 9 Improvement

Java 9 allows an effectively final or final resource variable declared before the try statement to be used directly.

```java
FileReader reader = new FileReader("data.txt");

try (reader) {

    System.out.println("Reading file");

} catch (IOException e) {

    System.out.println(e.getMessage());
}
```

## Important Interview Points

1. Introduced in Java 7.
2. Automatically closes resources.
3. Resources must implement AutoCloseable.
4. Multiple resources are allowed.
5. Resources close in reverse declaration order.
6. Java 9 supports effectively final or final existing resource variables.

---

# 6. AutoCloseable vs Closeable

## 6.1 What is AutoCloseable?

`AutoCloseable` is an interface in the `java.lang` package.

It was introduced in Java 7.

It allows an object to be used as a resource in try-with-resources.

It provides the `close()` method.

## 6.2 What is Closeable?

`Closeable` is an interface in the `java.io` package.

It extends the `AutoCloseable` interface.

It is commonly implemented by I/O-related resources.

## 6.3 Difference Between AutoCloseable and Closeable

| AutoCloseable | Closeable |
|---|---|
| Present in java.lang | Present in java.io |
| Introduced in Java 7 | Introduced in Java 5 |
| Parent interface | Extends AutoCloseable |
| close() declares Exception | close() declares IOException |
| General resource management | Mainly I/O resource management |

## 6.4 Relationship

```text
          AutoCloseable
                |
                |
             Closeable
```

Every `Closeable` is an `AutoCloseable`, but every `AutoCloseable` is not necessarily a `Closeable`.

## 6.5 Example

```java
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try (FileReader reader = new FileReader("data.txt")) {

            System.out.println("Resource opened");

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}
```

`FileReader` implements `Closeable`, so it can be used with try-with-resources.

## Important Interview Points

1. AutoCloseable belongs to java.lang.
2. Closeable belongs to java.io.
3. Closeable extends AutoCloseable.
4. AutoCloseable.close() declares Exception.
5. Closeable.close() declares IOException.

---

# 7. Suppressed Exceptions

## 7.1 What are Suppressed Exceptions?

Suppressed exceptions are exceptions that occur while another exception is already being thrown.

They are especially important in try-with-resources.

If the try block throws a primary exception and resource closing also throws an exception, the closing exception is suppressed.

## 7.2 Example

```java
class MyResource implements AutoCloseable {

    public void close() throws Exception {
        throw new Exception("Close failed");
    }
}

public class Main {

    public static void main(String[] args) {

        try (MyResource resource = new MyResource()) {

            throw new Exception("Main exception");

        } catch (Exception e) {

            System.out.println("Primary: " + e.getMessage());

            for (Throwable t : e.getSuppressed()) {
                System.out.println("Suppressed: " + t.getMessage());
            }
        }
    }
}
```

### Output

```text
Primary: Main exception
Suppressed: Close failed
```

## 7.3 getSuppressed()

The `getSuppressed()` method returns an array of suppressed exceptions.

### Return Type

```java
Throwable[]
```

## 7.4 Difference Between getCause() and getSuppressed()

| getCause() | getSuppressed() |
|---|---|
| Returns the cause of an exception | Returns suppressed exceptions |
| Used in exception chaining | Used to inspect suppressed exceptions |
| Returns Throwable | Returns Throwable[] |

## 7.5 Important Cases

### Case 1: Try block throws an exception and close() also throws

- Try block exception becomes primary.
- Close exception becomes suppressed.

### Case 2: Try block succeeds but close() throws

- Close exception becomes the primary exception.
- There is no primary exception from the try block to suppress it against.

## Important Interview Points

1. Suppressed exceptions commonly occur in try-with-resources.
2. `getSuppressed()` returns Throwable[].
3. The primary exception is preserved.
4. Closing exceptions may become suppressed.
5. `getCause()` and `getSuppressed()` serve different purposes.

---

# 8. Stack Trace and Debugging

## 8.1 What is a Stack Trace?

A stack trace is a report that shows the sequence of method calls active when an exception occurred.

It helps developers identify where an exception originated and how the program reached that point.

## 8.2 What Information Does a Stack Trace Contain?

- Exception class name
- Exception message
- Class name
- Method name
- Source file name
- Line number
- Method call sequence

## 8.3 printStackTrace()

The `printStackTrace()` method prints the exception details and stack trace.

### Example

```java
public class Main {

    public static void main(String[] args) {

        try {

            int result = 10 / 0;

        } catch (ArithmeticException e) {

            e.printStackTrace();
        }
    }
}
```

## 8.4 getMessage()

The `getMessage()` method returns the exception message.

```java
catch (Exception e) {
    System.out.println(e.getMessage());
}
```

## 8.5 toString()

The `toString()` method generally returns the exception class name along with its message.

```java
catch (Exception e) {
    System.out.println(e.toString());
}
```

## 8.6 getStackTrace()

The `getStackTrace()` method returns an array of StackTraceElement objects.

```java
catch (Exception e) {

    StackTraceElement[] elements = e.getStackTrace();

    System.out.println(elements[0].getClassName());
    System.out.println(elements[0].getMethodName());
    System.out.println(elements[0].getLineNumber());
}
```

## 8.7 Important StackTraceElement Methods

| Method | Description |
|---|---|
| getClassName() | Returns class name |
| getMethodName() | Returns method name |
| getFileName() | Returns source file name |
| getLineNumber() | Returns line number |

## 8.8 Difference Between Important Methods

| Method | Return |
|---|---|
| getMessage() | String |
| toString() | String |
| getStackTrace() | StackTraceElement[] |
| printStackTrace() | void |

## Important Interview Points

1. Stack traces help debug exceptions.
2. `printStackTrace()` prints the complete stack trace.
3. `getMessage()` returns the exception message.
4. `toString()` returns class name and message.
5. `getStackTrace()` returns StackTraceElement[].

---

# 9. UncaughtExceptionHandler

## 9.1 What is UncaughtExceptionHandler?

`UncaughtExceptionHandler` is an interface in Java used to handle uncaught exceptions in threads.

It is invoked when a thread terminates because of an uncaught exception.

It allows developers to log or report unhandled exceptions.

## 9.2 Why is it Used?

- To log uncaught exceptions.
- To record thread failures.
- To improve debugging.
- To monitor unexpected thread termination.

## 9.3 Important Method

```java
void uncaughtException(Thread t, Throwable e)
```

Parameters:

- `Thread t`: The thread in which the exception occurred.
- `Throwable e`: The uncaught exception or error.

## 9.4 Thread-Level UncaughtExceptionHandler

A handler can be assigned to a specific thread using:

```java
thread.setUncaughtExceptionHandler(handler);
```

### Example

```java
public class Main {

    public static void main(String[] args) {

        Thread thread = new Thread(() -> {

            int result = 10 / 0;

        });

        thread.setUncaughtExceptionHandler((t, e) -> {

            System.out.println("Thread: " + t.getName());
            System.out.println("Exception: " + e);

        });

        thread.start();
    }
}
```

## 9.5 Default UncaughtExceptionHandler

Java also provides a default handler for uncaught exceptions.

```java
Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {

    System.out.println("Unhandled exception: " + exception);

});
```

It is a static method.

## 9.6 Types of Uncaught Exception Handling

1. Thread-level handler
2. Default uncaught exception handler
3. ThreadGroup's uncaught exception handling mechanism

### Handler Priority

1. Thread-level handler is checked first.
2. If no thread-level handler exists, the default handler is used.
3. If no default handler exists, ThreadGroup's handling mechanism applies.

## 9.7 Important Rules

- The handler is invoked for an uncaught exception.
- It does not make the failed thread continue execution.
- The thread terminates after the uncaught exception.
- The handler is mainly used for logging and reporting.

## Important Interview Points

1. UncaughtExceptionHandler is an interface.
2. It belongs to the Thread API.
3. Its method is `uncaughtException(Thread t, Throwable e)`.
4. Thread-level handlers take priority over the default handler.
5. It does not recover or restart the failed thread.

---

# 10. Exception Handling in Method Overriding and Constructors

## 10.1 Exception Handling in Method Overriding

When a child class overrides a parent class method, Java applies restrictions to checked exceptions declared by the overriding method.

The child method cannot declare a broader checked exception than the parent method.

## 10.2 Important Rules

1. Child method can declare the same checked exception.
2. Child method can declare a narrower checked exception.
3. Child method can declare no checked exception.
4. Child method cannot declare a broader checked exception.
5. Child method can declare unchecked exceptions.

## 10.3 Example: Same Checked Exception

```java
import java.io.IOException;

class Parent {

    void show() throws IOException {
    }
}

class Child extends Parent {

    @Override
    void show() throws IOException {
    }
}
```

This is allowed.

## 10.4 Example: Narrower Checked Exception

```java
import java.io.IOException;
import java.io.FileNotFoundException;

class Parent {

    void show() throws IOException {
    }
}

class Child extends Parent {

    @Override
    void show() throws FileNotFoundException {
    }
}
```

This is allowed because FileNotFoundException is a subclass of IOException.

## 10.5 Example: Broader Checked Exception

```java
import java.io.IOException;

class Parent {

    void show() throws IOException {
    }
}

class Child extends Parent {

    @Override
    void show() throws Exception {
    }
}
```

This produces a compile-time error because Exception is broader than IOException.

## 10.6 Example: No Checked Exception

```java
import java.io.IOException;

class Parent {

    void show() throws IOException {
    }
}

class Child extends Parent {

    @Override
    void show() {
    }
}
```

This is allowed.

## 10.7 Exception Handling in Constructors

Constructors can declare exceptions using `throws`.

### Example

```java
import java.io.IOException;

class Parent {

    Parent() throws IOException {
    }
}

class Child extends Parent {

    Child() throws IOException {
        super();
    }
}
```

The child constructor declares IOException because the parent constructor may throw it.

## 10.8 Important Constructor Rules

1. Constructors can declare checked exceptions.
2. Constructors cannot be overridden.
3. Constructors can be overloaded.
4. A child constructor must handle or declare checked exceptions from the parent constructor.
5. A constructor throwing an exception causes object creation to fail.

### Important Note

A constructor's call to `super()` or `this()` must be its first constructor invocation statement.

Therefore, it cannot be placed inside a try block within the constructor body.

## Important Interview Points

1. Broader checked exceptions are not allowed in overriding methods.
2. Narrower checked exceptions are allowed.
3. Overriding methods can omit checked exceptions.
4. Unchecked exceptions are not subject to the same restriction.
5. Constructors can declare exceptions.
6. Constructors cannot be overridden.
7. Parent constructor exceptions must be handled or declared by the child constructor.

---