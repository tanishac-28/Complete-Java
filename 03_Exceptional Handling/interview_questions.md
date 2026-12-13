# Java Exception Handling — Interview Questions & Answers

## Part 1: Fundamentals, Exception Hierarchy & Built-in Exceptions

**Questions:** Q1–Q35  
**Level:** Beginner to Intermediate  
**Purpose:** Core Java Technical Interviews

---

## Table of Contents

1. Exception Handling Fundamentals (Q1–Q10)
2. Exception Hierarchy (Q11–Q20)
3. Checked vs Unchecked Exceptions (Q21–Q27)
4. Built-in Exceptions (Q28–Q35)

---

# Section 1: Exception Handling Fundamentals (Q1–Q10)

### Q1. What is an Exception in Java?

An **Exception** is an unwanted or unexpected event that occurs during program execution and disrupts the normal flow of instructions.

Java provides an exception-handling mechanism to handle these situations and prevent unnecessary program termination.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
        System.out.println(result);
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
\```

**Explanation:**
- Dividing an integer by zero causes `ArithmeticException`.
- The statement after the exception is not executed.
- If the exception is not handled, the main thread terminates.

**Interview Points:**
- Exceptions are represented by objects.
- Exceptions belong to the `Throwable` hierarchy.
- Java provides `try`, `catch`, `finally`, `throw`, and `throws`.

---

### Q2. Why is Exception Handling important in Java?

Exception Handling helps applications deal with unexpected situations without unnecessarily terminating the program.

**Advantages:**

1. **Prevents abnormal termination:** Handles exceptional situations when recovery is possible.
2. **Maintains program flow:** Execution can continue after a handled exception.
3. **Separates error-handling logic:** Keeps business logic cleaner.
4. **Improves debugging:** Provides exception messages and stack traces.
5. **Improves reliability:** Applications can respond appropriately to failures.
6. **Supports resource management:** Helps release files, database connections, and other resources.

**Example:**

\```java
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
\```

**Expected Output:**

\```text
Cannot divide by zero
Program continues
\```

**Important Interview Point:** Exception handling does not prevent an exception from occurring. It handles the exceptional condition after it occurs.

---

### Q3. What is the difference between an Exception and an Error?

Both `Exception` and `Error` are direct subclasses of the `Throwable` class.

| Exception | Error |
|---|---|
| Represents conditions that application code may handle. | Represents serious problems generally related to the JVM or runtime environment. |
| Often recoverable. | Generally not recoverable. |
| Can be checked or unchecked. | Always unchecked. |
| Commonly handled by application code. | Usually not handled for recovery. |
| Example: `IOException`. | Example: `OutOfMemoryError`. |

**Examples of Exceptions:**
- `ArithmeticException`
- `NullPointerException`
- `IOException`
- `NumberFormatException`

**Examples of Errors:**
- `OutOfMemoryError`
- `StackOverflowError`
- `NoClassDefFoundError`

**Interview Answer:** An Exception represents an exceptional condition that an application may handle, whereas an Error represents a serious problem that generally indicates a JVM or environment-level failure.

---

### Q4. What is the purpose of the try block in Java?

The `try` block contains code that may generate an exception.

If an exception occurs inside the try block, Java searches for a matching catch block to handle it.

**Syntax:**

\```java
try {
    // Code that may generate an exception
} catch (ExceptionType e) {
    // Exception-handling code
}
\```

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 2;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception occurred");
        }
    }
}
\```

**Expected Output:**

\```text
5
\```

**Important Points:**
- A try block cannot exist independently without an appropriate catch, finally, or try-with-resources structure.
- A try block can have multiple catch blocks.
- A try block can also be nested inside another try block.

---

### Q5. What is the purpose of the catch block?

The `catch` block handles an exception thrown from its associated try block.

It executes only when an exception matching its declared type is thrown.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed");
        }
    }
}
\```

**Expected Output:**

\```text
Division by zero is not allowed
\```

**Important Points:**
- A catch block must immediately follow its associated try block, or another catch block.
- Multiple catch blocks are allowed.
- Only the first matching catch block executes.
- If no matching catch block exists, the exception propagates to the caller.

---

### Q6. What is the purpose of the finally block?

The `finally` block contains cleanup code that normally executes whether an exception occurs or not.

It is commonly used for releasing resources and performing cleanup operations.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 2;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Exception occurred");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
\```

**Expected Output:**

\```text
5
Finally block executed
\```

**Important Points:**
- The finally block normally executes after try and catch.
- It executes whether an exception occurs or not.
- It is commonly used for cleanup.
- It is not absolutely guaranteed to execute in every possible situation, such as when the JVM terminates abruptly.
- Try-with-resources is generally preferred for managing closeable resources.

---

### Q7. What happens if an exception is not handled?

If an exception is not handled in the current method, it propagates to the calling method.

If no method in the call stack handles it, the JVM's default uncaught-exception handling mechanism reports the exception and terminates the affected thread.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
        System.out.println("Program continues");
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
\```

**Explanation:**
- An `ArithmeticException` occurs.
- No catch block handles it.
- The exception reaches the JVM's uncaught-exception handler.
- The main thread terminates.
- The next statement is not executed.

**Interview Point:** An unhandled exception does not necessarily terminate the entire JVM. It terminates the affected thread unless the application or JVM has additional handling behavior.

---

### Q8. Can we write a try block without a catch block?

**Yes.** A try block can exist without a catch block if it is followed by a finally block or uses the try-with-resources syntax.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try block");
        } finally {
            System.out.println("Inside finally block");
        }
    }
}
\```

**Expected Output:**

\```text
Inside try block
Inside finally block
\```

**Important Points:**
- A try block without catch or finally is invalid in ordinary try-catch syntax.
- A try-finally structure is valid.
- Try-with-resources can also be used without an explicit catch or finally block.

---

### Q9. Can we write multiple catch blocks for a single try block?

**Yes.** Java allows multiple catch blocks after a single try block to handle different exception types separately.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int[] nums = {10, 20, 30};
            System.out.println(nums[5]);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is invalid");
        } catch (Exception e) {
            System.out.println("General exception");
        }
    }
}
\```

**Expected Output:**

\```text
Array index is invalid
\```

**Important Points:**
- Only the first matching catch block executes.
- More specific exception types must appear before more general exception types.
- A general catch block such as `catch (Exception e)` should normally appear last.
- An unreachable catch block causes a compilation error.

---

### Q10. What is the difference between throw and throws in Java?

Both `throw` and `throws` are used in exception handling, but they serve different purposes.

| throw | throws |
|---|---|
| Used to explicitly throw an exception. | Used to declare possible exceptions in a method signature. |
| Used inside a method or block. | Used in a method or constructor declaration. |
| Followed by an exception object. | Followed by exception class names. |
| Throws one exception object at a time. | Can declare multiple exception types. |

**Example using throw:**

\```java
public class Main {
    public static void main(String[] args) {
        int age = 15;

        if (age < 18) {
            throw new IllegalArgumentException("Not eligible");
        }
    }
}
\```

**Example using throws:**

\```java
import java.io.IOException;

public class Main {
    static void readFile() throws IOException {
        throw new IOException("File could not be read");
    }

    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
\```

**Expected Output:**

\```text
File could not be read
\```

**Interview Point:** `throw` actually throws an exception object, whereas `throws` declares exceptions that a method may pass to its caller.

---

# Section 2: Exception Hierarchy (Q11–Q20)

### Q11. What is the Throwable class in Java?

`Throwable` is the root class of Java's exception-handling hierarchy.

Every object that can be thrown using the `throw` statement must be an instance of `Throwable` or one of its subclasses.

It has two direct subclasses:

1. `Exception`
2. `Error`

**Hierarchy:**

\```text
Object
  |
Throwable
  |
  |-------------------|
  |                   |
Exception            Error
  |
  |------------------------|
  |                        |
RuntimeException       Other Exceptions
\```

**Important Methods of Throwable:**

| Method | Purpose |
|---|---|
| `getMessage()` | Returns the exception message. |
| `toString()` | Returns the exception class name and message. |
| `printStackTrace()` | Prints the stack trace. |
| `getCause()` | Returns the original cause, if available. |
| `getSuppressed()` | Returns suppressed exceptions. |

**Interview Point:** `Throwable` is the superclass of both Exception and Error. It is not recommended to throw or catch Throwable broadly in normal application code.

---

### Q12. What are the two main subclasses of Throwable?

The two direct subclasses of `Throwable` are:

**1. Exception**

Represents conditions that an application may handle.

Examples:
- `IOException`
- `SQLException`
- `RuntimeException`

**2. Error**

Represents serious problems generally related to the JVM or runtime environment.

Examples:
- `OutOfMemoryError`
- `StackOverflowError`
- `NoClassDefFoundError`

**Hierarchy:**

\```text
Throwable
  |
  |------------------|
  |                  |
Exception           Error
\```

**Interview Point:** Both Exception and Error are throwable, but they represent different categories of problems.

---

### Q13. What is RuntimeException in Java?

`RuntimeException` is a subclass of `Exception`.

It represents unchecked exceptions that generally occur because of programming mistakes or invalid operations during execution.

**Common Examples:**
- `NullPointerException`
- `ArithmeticException`
- `ArrayIndexOutOfBoundsException`
- `NumberFormatException`
- `ClassCastException`
- `IllegalArgumentException`

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        String name = null;
        System.out.println(name.length());
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.NullPointerException
\```

**Important Points:**
- RuntimeException extends Exception.
- RuntimeException and its subclasses are unchecked.
- The compiler does not require them to be caught or declared.
- They usually indicate invalid operations or programming errors.

---

### Q14. Is RuntimeException a checked or unchecked exception?

`RuntimeException` is an **unchecked exception**.

The Java compiler does not force programmers to handle it using a try-catch block or declare it using throws.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
        System.out.println(result);
    }
}
\```

**Explanation:**
- The code compiles successfully.
- During execution, division by zero causes `ArithmeticException`.
- `ArithmeticException` is a subclass of RuntimeException.

**Interview Point:** All subclasses of RuntimeException are unchecked exceptions.

---

### Q15. What is the difference between Exception and RuntimeException?

| Exception | RuntimeException |
|---|---|
| It is a class directly under the `Throwable` hierarchy. | It is a subclass of `Exception`. |
| Includes checked exceptions and RuntimeException subclasses. | Represents unchecked exceptions. |
| Some subclasses require handling or declaration. | Does not require handling or declaration. |
| Example: `IOException`. | Example: `NullPointerException`. |

**Hierarchy:**

\```text
Throwable
   |
Exception
   |
   |----------------------|
   |                      |
IOException         RuntimeException
(Checked)            (Unchecked)
\```

**Interview Point:** RuntimeException is part of the Exception family, but not every Exception is a RuntimeException.

---

### Q16. Can we create our own Exception class in Java?

**Yes.** Java allows developers to create custom exceptions by extending either `Exception` or `RuntimeException`.

There are two main types:

1. **Custom Checked Exception:** Extend `Exception`.
2. **Custom Unchecked Exception:** Extend `RuntimeException`.

**Example:**

\```java
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            throw new InvalidAgeException("Age must be 18 or above");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
\```

**Expected Output:**

\```text
Age must be 18 or above
\```

**Interview Point:** Custom exceptions are useful when built-in exceptions do not clearly describe an application's business-specific failure.

---

### Q17. What is the difference between checked and unchecked exceptions in the hierarchy?

The difference depends on where the exception class belongs in the hierarchy.

**Checked Exceptions:**
- Subclasses of `Exception` other than RuntimeException and its subclasses.
- Must be caught or declared.
- Example: `IOException`.

**Unchecked Exceptions:**
- Subclasses of `RuntimeException`.
- Do not need to be caught or declared.
- Example: `NullPointerException`.

**Hierarchy:**

\```text
Throwable
   |
Exception
   |
   |--------------------------|
   |                          |
Checked Exceptions      RuntimeException
                              |
                       Unchecked Exceptions

Throwable
   |
Error
   |
Unchecked Errors
\```

**Important Point:** Error and its subclasses are also unchecked, even though they are not Exceptions.

---

### Q18. Can an Error be caught in Java?

**Yes.** Since Error extends Throwable, it can technically be caught using a catch block.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            throw new StackOverflowError("Stack problem");
        } catch (StackOverflowError e) {
            System.out.println("Error caught");
        }
    }
}
\```

**Expected Output:**

\```text
Error caught
\```

**Important Points:**
- Java technically allows catching Error.
- Catching serious JVM errors generally does not guarantee recovery.
- Application code should not normally catch Error to continue execution.
- Catching `Throwable` broadly is also generally discouraged.

---

### Q19. What is the difference between Throwable and Exception?

| Throwable | Exception |
|---|---|
| Root class of Java's throwable hierarchy. | Subclass of Throwable. |
| Has two direct subclasses: Exception and Error. | Represents exceptional conditions that application code may handle. |
| Can represent both exceptions and serious errors. | Does not include Error objects. |
| Example: `Throwable`. | Example: `IOException`. |

**Interview Answer:** Throwable is the root class for all objects that can be thrown and caught in Java. Exception is one of its subclasses and represents conditions that an application may handle.

---

### Q20. Why should we not catch Throwable in normal application code?

Catching `Throwable` is generally discouraged because it catches both Exception and Error.

This means it can catch serious JVM-related problems that an application may not be able to recover from safely.

**Example:**

\```java
try {
    // Application code
} catch (Throwable t) {
    // Broadly catches Exceptions and Errors
}
\```

**Problems:**
1. It may hide serious JVM-level failures.
2. It can make debugging difficult.
3. It may allow an application to continue in an unsafe state.
4. It makes exception handling less specific.

**Best Practice:** Catch the most specific exception type that your application can meaningfully handle.

---

# Section 3: Checked vs Unchecked Exceptions (Q21–Q27)

### Q21. What are Checked Exceptions in Java?

Checked exceptions are exceptions that the Java compiler checks at compile time.

The programmer must either:
1. Handle the exception using try-catch.
2. Declare the exception using throws.

**Examples:**
- `IOException`
- `SQLException`
- `ClassNotFoundException`
- `InterruptedException`

**Example:**

\```java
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
\```

**Important Points:**
- Checked exceptions are checked by the compiler.
- They must be caught or declared.
- They often represent conditions outside the immediate control of the program.

---
### Q22. What are Unchecked Exceptions in Java?

Unchecked exceptions are exceptions that the compiler does not force the programmer to catch or declare.

They are subclasses of `RuntimeException`.

**Examples:**
- `ArithmeticException`
- `NullPointerException`
- `NumberFormatException`
- `ClassCastException`
- `ArrayIndexOutOfBoundsException`

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30};

        System.out.println(nums[5]);
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException
\```

**Important Points:**
- The compiler does not force handling.
- They generally occur during runtime.
- They often indicate programming mistakes or invalid operations.

---

### Q23. What is the difference between Checked and Unchecked Exceptions?

| Checked Exceptions | Unchecked Exceptions |
|---|---|
| Checked by the compiler. | Not checked by the compiler for handling. |
| Must be caught or declared. | Catching or declaring is optional. |
| Subclasses of Exception excluding RuntimeException subclasses. | Subclasses of RuntimeException. |
| Often represent recoverable external conditions. | Often represent programming mistakes or invalid operations. |
| Example: IOException. | Example: NullPointerException. |

**Interview Answer:** Checked exceptions are enforced by the compiler, while unchecked exceptions are not. Checked exceptions must be caught or declared, whereas unchecked exceptions do not have this requirement.

---

### Q24. Why are Checked Exceptions checked at compile time?

Checked exceptions are checked at compile time to ensure that programmers explicitly acknowledge exceptional conditions that a method may produce.

This helps make error handling part of the method's contract.

**Example:**

\```java
import java.io.IOException;

public class Main {
    static void readData() throws IOException {
        throw new IOException("Unable to read data");
    }

    public static void main(String[] args) {
        try {
            readData();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
\```

**Expected Output:**

\```text
Unable to read data
\```

**Important Point:** The compiler checks whether checked exceptions are handled or declared. It does not check whether an exception will actually occur during execution.

---

### Q25. Does the compiler check Unchecked Exceptions?

No. The compiler does not require unchecked exceptions to be caught or declared.

However, unchecked exceptions can still occur during program execution.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        String value = null;

        System.out.println(value.length());
    }
}
\```

**Explanation:**
- The code compiles successfully.
- At runtime, accessing `length()` on a null reference causes NullPointerException.
- The compiler does not force the programmer to handle it.

**Interview Point:** Unchecked does not mean the exception cannot be detected. It means the compiler does not enforce handling or declaration.

---

### Q26. Is IOException a Checked or Unchecked Exception?

`IOException` is a **checked exception** because it extends `Exception` and is not a subclass of RuntimeException.

It commonly occurs during input and output operations.

**Examples of situations:**
- Reading a file that cannot be accessed.
- Writing data to a file when an I/O failure occurs.
- Problems while communicating through input/output streams.

**Example:**

\```java
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("data.txt");
            reader.close();
        } catch (IOException e) {
            System.out.println("I/O operation failed");
        }
    }
}
\```

**Expected Output if the file cannot be opened:**

\```text
I/O operation failed
\```

---

### Q27. Is NullPointerException Checked or Unchecked?

`NullPointerException` is an **unchecked exception** because it extends RuntimeException.

It occurs when an application tries to use a null reference in a way that requires an actual object.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        String name = null;

        System.out.println(name.length());
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.NullPointerException
\```

**Common Causes:**
- Calling a method on a null reference.
- Accessing a field through a null reference.
- Accessing an array through a null reference.
- Unboxing a null wrapper reference.

**Prevention:**
- Validate references before using them.
- Use null-safe design where appropriate.
- Avoid unnecessary null values.

---

# Section 4: Common Built-in Exceptions (Q28–Q35)

### Q28. What is ArithmeticException in Java?

`ArithmeticException` is an unchecked exception that occurs when an illegal arithmetic operation is performed.

A common example is integer division by zero.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int result = 10 / 0;
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
\```

**Important Points:**
- It extends RuntimeException.
- It is unchecked.
- Integer division by zero causes ArithmeticException.
- Floating-point division by zero does not throw ArithmeticException; it can produce Infinity or NaN.

---

### Q29. What is NullPointerException?

`NullPointerException` occurs when a program tries to use a null reference in an operation that requires an object.

It is an unchecked exception.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        String name = null;

        System.out.println(name.toUpperCase());
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.NullPointerException
\```

**Common Causes:**
- Calling methods on null references.
- Accessing instance variables through null references.
- Accessing array elements through a null array reference.
- Unboxing a null wrapper object.

**Prevention:**
- Perform null checks when necessary.
- Use appropriate object initialization.
- Use null-safe APIs and design patterns.

---

### Q30. What is ArrayIndexOutOfBoundsException?

`ArrayIndexOutOfBoundsException` occurs when a program accesses an array using an invalid index.

It is an unchecked exception.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30};

        System.out.println(nums[5]);
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException
\```

**Explanation:**
- The array contains three elements.
- Valid indexes are 0, 1, and 2.
- Index 5 is invalid.

**Prevention:**
- Check array length before accessing an index.
- Use valid loop boundaries.
- Remember that array indexing starts at zero.

---

### Q31. What is NumberFormatException?

`NumberFormatException` occurs when a string cannot be converted into the requested numeric type.

It is an unchecked exception and extends IllegalArgumentException.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        String value = "abc";

        int number = Integer.parseInt(value);
        System.out.println(number);
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.NumberFormatException
\```

**Valid Conversion Example:**

\```java
String value = "123";
int number = Integer.parseInt(value);

System.out.println(number);
\```

**Expected Output:**

\```text
123
\```

**Interview Point:** NumberFormatException is commonly caused by invalid numeric input.

---

### Q32. What is ClassCastException?

`ClassCastException` occurs when an object is cast to an incompatible type at runtime.

It is an unchecked exception.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        Object value = "Hello";

        Integer number = (Integer) value;

        System.out.println(number);
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.ClassCastException
\```

**Explanation:**
- The actual object is a String.
- The program tries to cast it to Integer.
- The cast is incompatible and fails at runtime.

**Prevention:**
- Understand inheritance and type relationships.
- Use `instanceof` when runtime type checking is necessary.
- Avoid unsafe casts.

---

### Q33. What is IllegalArgumentException?

`IllegalArgumentException` occurs when a method receives an argument that is inappropriate or invalid.

It is an unchecked exception.

**Example:**

\```java
public class Main {
    static void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }

        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        setAge(-5);
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.IllegalArgumentException: Age cannot be negative
\```

**Important Points:**
- It extends RuntimeException.
- It is used to indicate invalid method arguments.
- It is commonly used while validating input parameters.

---

### Q34. What is StringIndexOutOfBoundsException?

`StringIndexOutOfBoundsException` occurs when a program accesses a String using an invalid index.

It is an unchecked exception.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        String name = "Java";

        System.out.println(name.charAt(10));
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.StringIndexOutOfBoundsException
\```

**Explanation:**
- The String `"Java"` contains four characters.
- Valid indexes are 0, 1, 2, and 3.
- Index 10 is invalid.

**Prevention:**
- Check the String length before accessing characters.
- Use valid indexes.
- Remember that String indexing starts at zero.

---

### Q35. What is the difference between IOException and FileNotFoundException?

Both are checked exceptions related to input/output operations.

`FileNotFoundException` is a subclass of `IOException`.

| IOException | FileNotFoundException |
|---|---|
| General input/output exception. | Specific exception related to a file that cannot be found or opened. |
| Represents various I/O failures. | Represents a specific file-access failure. |
| Superclass of FileNotFoundException. | Subclass of IOException. |
| Example: An I/O operation fails. | Example: Opening a missing file. |

**Hierarchy:**

\```text
Exception
   |
IOException
   |
FileNotFoundException
\```

**Example:**

\```java
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("missing.txt");
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File was not found");
        } catch (IOException e) {
            System.out.println("Other I/O error occurred");
        }
    }
}
\```

**Expected Output if the file does not exist:**

\```text
File was not found
\```

**Important Interview Point:** FileNotFoundException must be caught before IOException because it is a subclass of IOException. Otherwise, the more specific catch block becomes unreachable.

---

# Section 5: Multiple Catch Blocks and Nested try-catch (Q36–Q45)

### Q36. What is a Multiple Catch Block in Java?

A **Multiple Catch Block** means using more than one `catch` block with a single `try` block.

It allows us to handle different types of exceptions separately.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int[] nums = {10, 20, 30};
            System.out.println(nums[5]);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        } catch (Exception e) {
            System.out.println("General exception");
        }
    }
}
\```

**Expected Output:**

\```text
Invalid array index
\```

**Explanation:**
- The array contains only three elements.
- Index 5 is invalid.
- Java throws `ArrayIndexOutOfBoundsException`.
- The matching catch block executes.

**Interview Points:**
- Multiple catch blocks can follow one try block.
- Only the first matching catch block executes.
- Remaining catch blocks are skipped.
- Specific exceptions should be caught before general exceptions.

---

### Q37. Can a Single Try Block Have Multiple Catch Blocks?

Yes. Java allows multiple catch blocks after a single try block.

Each catch block can handle a different exception type.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            String value = null;
            System.out.println(value.length());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception");
        } catch (NullPointerException e) {
            System.out.println("Null value found");
        } catch (Exception e) {
            System.out.println("General exception");
        }
    }
}
\```

**Expected Output:**

\```text
Null value found
\```

**Important Points:**
- Multiple catch blocks improve exception-specific handling.
- Only one matching catch block executes for a particular thrown exception.
- A catch block handles an exception if its declared type is compatible with the thrown exception.
- A general catch block should normally appear last.

---

### Q38. What Happens if the First Catch Block Matches an Exception?

When an exception occurs, Java checks catch blocks from top to bottom.

As soon as a matching catch block is found:

1. That catch block executes.
2. Remaining catch blocks are skipped.
3. Execution continues after the complete try-catch structure.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("First catch executed");
        } catch (Exception e) {
            System.out.println("Second catch executed");
        }

        System.out.println("Program continues");
    }
}
\```

**Expected Output:**

\```text
First catch executed
Program continues
\```

**Interview Points:**
- Java executes only the first matching catch block.
- It does not execute all matching catch blocks.
- The statements after the try-catch structure execute if the exception is handled and control flow continues normally.

---

### Q39. What is an Unreachable Catch Block?

An **Unreachable Catch Block** is a catch block that cannot execute because an earlier catch block already handles the same exception type or one of its superclasses.

Java reports a compile-time error.

**Incorrect Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (Exception e) {
            System.out.println("General exception");
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception");
        }
    }
}
\```

**Reason:**

`ArithmeticException` is a subclass of `Exception`. The earlier catch block already handles it.

**Correct Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception");
        } catch (Exception e) {
            System.out.println("General exception");
        }
    }
}
\```

**Expected Output:**

\```text
Arithmetic exception
\```

**Interview Points:**
- Subclass exceptions must appear before superclass exceptions.
- A superclass catch block can make a later subclass catch unreachable.
- Catch ordering is checked by the compiler.

---

### Q40. Can We Write a Catch Block Without a Try Block?

No. A catch block cannot exist independently.

It must be associated with a try block.

**Incorrect Example:**

\```java
public class Main {
    public static void main(String[] args) {
        catch (Exception e) {
            System.out.println("Exception handled");
        }
    }
}
\```

**Result:** Compilation error.

**Correct Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception handled");
        }
    }
}
\```

**Expected Output:**

\```text
Exception handled
\```

**Interview Point:** A catch block must follow its associated try block or another catch block.

---

### Q41. What is Nested try-catch in Java?

**Nested try-catch** means writing one try-catch structure inside another try block or catch block.

It is useful when different operations need separate exception-handling logic.

**Example:**

\```java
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
\```

**Expected Output:**

\```text
Outer try started
Inner exception handled
Outer try continues
\```

**Explanation:**
- The inner try block throws `ArithmeticException`.
- The inner catch handles it.
- The outer try continues executing.
- The outer catch does not execute.

**Interview Points:**
- Inner try-catch handles exceptions independently.
- If the inner catch handles the exception, the outer try continues.
- If the inner structure does not handle an exception, it can propagate to the outer structure.

---

### Q42. What Happens if an Inner Catch Block Does Not Handle an Exception?

If the inner catch block does not match the thrown exception, the exception propagates to the enclosing try block.

The outer catch block can then handle it.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            try {
                int result = 10 / 0;
            } catch (NullPointerException e) {
                System.out.println("Inner catch executed");
            }
        } catch (ArithmeticException e) {
            System.out.println("Outer catch executed");
        }
    }
}
\```

**Expected Output:**

\```text
Outer catch executed
\```

**Explanation:**
- Division by zero throws `ArithmeticException`.
- The inner catch handles only `NullPointerException`.
- The inner catch does not match.
- The exception propagates to the outer catch.
- The outer catch handles it.

**Interview Point:** An exception can propagate from an inner try-catch structure to an enclosing try-catch structure.

---

### Q43. Can We Write a Try-Catch Inside a Catch Block?

Yes. Java allows a try-catch structure inside another catch block.

This is useful when handling an exception requires another operation that may itself fail.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Original exception handled");

            try {
                int value = 20 / 0;
            } catch (ArithmeticException ex) {
                System.out.println("Nested exception handled");
            }
        }
    }
}
\```

**Expected Output:**

\```text
Original exception handled
Nested exception handled
\```

**Interview Points:**
- Nested try-catch structures are valid inside catch blocks.
- Each try-catch structure can handle its own exceptions.
- Excessive nesting can make code difficult to maintain.

---

### Q44. What is the Difference Between Multiple Catch and Nested Try-Catch?

| Multiple Catch | Nested Try-Catch |
|---|---|
| Multiple catch blocks follow one try block. | One try-catch structure is placed inside another. |
| Handles different exception types from the same try block. | Handles exceptions at different levels of execution. |
| Uses multiple catch blocks at the same level. | Uses nested exception-handling structures. |
| Useful for separate handling of different exception types. | Useful for independent handling of inner operations. |

**Multiple Catch Example:**

\```java
try {
    // Risky code
} catch (ArithmeticException e) {
    // Handle arithmetic exception
} catch (NullPointerException e) {
    // Handle null pointer exception
}
\```

**Nested Try-Catch Example:**

\```java
try {
    try {
        // Inner risky code
    } catch (ArithmeticException e) {
        // Inner handling
    }
} catch (Exception e) {
    // Outer handling
}
\```

**Interview Point:** Multiple catch is about handling different exception types at one level. Nested try-catch is about handling exceptions at different levels.

---

### Q45. Can We Use Finally with Nested Try-Catch?

Yes. Each try-catch structure can have its own finally block.

The inner finally block normally executes before the outer finally block when the nested structure completes.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try");

            try {
                System.out.println("Inner try");
            } finally {
                System.out.println("Inner finally");
            }

        } finally {
            System.out.println("Outer finally");
        }
    }
}
\```

**Expected Output:**

\```text
Outer try
Inner try
Inner finally
Outer finally
\```

**Interview Points:**
- Multiple finally blocks are allowed in nested structures.
- Each finally belongs to its associated try statement.
- Cleanup normally happens from the innermost structure outward.

---

# Section 6: Multi-catch and Exception Handling Rules (Q46–Q50)

### Q46. What is Multi-catch in Java?

**Multi-catch** was introduced in Java 7.

It allows multiple unrelated exception types to be handled using a single catch block with the `|` operator.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        try {
            int[] nums = {10, 20};
            System.out.println(nums[5]);
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid operation");
        }
    }
}
\```

**Expected Output:**

\```text
Invalid operation
\```

**Advantages:**
- Reduces duplicate catch-block code.
- Improves readability.
- Allows common handling for unrelated exception types.

**Syntax:**

\```java
catch (ExceptionType1 | ExceptionType2 e) {
    // Common handling
}
\```

---

### Q47. What are the Restrictions of Multi-catch?

Java has important restrictions for multi-catch.

**Rules:**

1. Exception alternatives must not have a subclass-superclass relationship.
2. The same exception type cannot be repeated.
3. The multi-catch parameter is implicitly final.
4. The exception parameter cannot be reassigned.

**Invalid Example 1:**

\```java
try {
    // Risky code
} catch (Exception | IOException e) {
    // Invalid
}
\```

**Reason:** `IOException` is a subclass of `Exception`.

**Invalid Example 2:**

\```java
try {
    // Risky code
} catch (IOException | IOException e) {
    // Invalid
}
\```

**Reason:** The same exception type is repeated.

**Valid Example:**

\```java
try {
    // Risky code
} catch (IOException | SQLException e) {
    System.out.println("Operation failed");
}
\```

**Interview Point:** Multi-catch alternatives must be unrelated types.

---

### Q48. Can We Reassign the Exception Variable in Multi-catch?

No. A multi-catch parameter is implicitly final.

Therefore, it cannot be reassigned inside the catch block.

**Invalid Example:**

\```java
try {
    // Risky code
} catch (IOException | SQLException e) {
    e = new IOException(); // Compilation error
}
\```

**Reason:** The multi-catch parameter is implicitly final.

**Valid Example:**

\```java
try {
    // Risky code
} catch (IOException | SQLException e) {
    System.out.println(e.getMessage());
}
\```

**Interview Point:** A normal catch parameter can be reassigned, but a multi-catch parameter cannot.

---

### Q49. What is the Difference Between Multiple Catch and Multi-catch?

| Multiple Catch | Multi-catch |
|---|---|
| Uses multiple catch blocks. | Uses one catch block for multiple exception types. |
| Each exception type can have separate handling logic. | All listed exception types share the same handling logic. |
| Uses separate catch blocks. | Uses the `|` operator. |
| Available before Java 7. | Introduced in Java 7. |

**Multiple Catch:**

\```java
try {
    // Risky code
} catch (IOException e) {
    System.out.println("I/O error");
} catch (SQLException e) {
    System.out.println("Database error");
}
\```

**Multi-catch:**

\```java
try {
    // Risky code
} catch (IOException | SQLException e) {
    System.out.println("Operation failed");
}
\```

**Interview Point:** Use multiple catch blocks when exception-specific handling differs. Use multi-catch when the handling logic is the same.

---

### Q50. Why Should Specific Exceptions Be Caught Before General Exceptions?

Specific exceptions must be caught before their superclass exceptions.

Otherwise, the superclass catch block handles those exceptions first, making later subclass catch blocks unreachable.

**Incorrect Example:**

\```java
try {
    // Risky code
} catch (Exception e) {
    System.out.println("General exception");
} catch (IOException e) {
    System.out.println("I/O exception");
}
\```

**Result:** Compilation error because IOException is already covered by Exception.

**Correct Example:**

\```java
try {
    // Risky code
} catch (IOException e) {
    System.out.println("I/O exception");
} catch (Exception e) {
    System.out.println("General exception");
}
\```

**Interview Points:**
- Catch subclass exceptions first.
- Catch superclass exceptions afterward.
- This avoids unreachable catch blocks.

---

# Section 7: throw, throws and Exception Propagation (Q51–Q60)

### Q51. What is the throw Keyword in Java?

The `throw` keyword is used to explicitly throw an exception object.

It is useful when a program detects an invalid condition and needs to report it.

**Example:**

\```java
public class Main {
    public static void main(String[] args) {
        int age = 15;

        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        }

        System.out.println("Eligible");
    }
}
\```

**Expected Output:**

\```text
Exception in thread "main" java.lang.IllegalArgumentException: Age must be 18 or above
\```

**Important Points:**
- `throw` is used inside a method or block.
- It is followed by an exception object.
- It transfers control to the exception-handling mechanism.
- It can throw checked or unchecked exceptions.

---

### Q52. What is the throws Keyword in Java?

The `throws` keyword is used in a method or constructor declaration to specify exceptions that may be passed to the caller.

It is especially important for checked exceptions.

**Example:**

\```java
import java.io.IOException;

public class Main {
    static void readData() throws IOException {
        throw new IOException("Unable to read data");
    }

    public static void main(String[] args) {
        try {
            readData();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
\```

**Expected Output:**

\```text
Unable to read data
\```

**Important Points:**
- `throws` appears in the method signature.
- It can declare multiple exception types.
- The caller must handle or further declare checked exceptions.
- It does not itself throw an exception.

---

### Q53. Can We Use Multiple Exceptions with throws?

Yes. A method can declare multiple exception types using commas.

**Example:**

\```java
import java.io.IOException;
import java.sql.SQLException;

public class Main {

    static void performOperation()
            throws IOException, SQLException {

        // Operation that may throw these exceptions
    }

    public static void main(String[] args) {
        try {
            performOperation();
        } catch (IOException e) {
            System.out.println("I/O error");
        } catch (SQLException e) {
            System.out.println("Database error");
        }
    }
}
\```

**Important Points:**
- Multiple exception types are separated by commas.
- The declaration does not mean all exceptions will occur.
- It communicates possible checked exceptions to callers.

---

### Q54. Can We Use throw and throws Together?

Yes. `throw` and `throws` can be used together.

`throws` declares an exception in the method signature, while `throw` actually throws the exception object.

**Example:**

\```java
import java.io.IOException;

public class Main {

    static void checkFile() throws IOException {
        throw new IOException("File is unavailable");
    }

    public static void main(String[] args) {
        try {
            checkFile();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
\```

**Expected Output:**

\```text
File is unavailable
\```

**Interview Point:** `throws` declares the possibility of an exception; `throw` performs the explicit throwing operation.

---

### Q55. What is Exception Propagation in Java?

**Exception Propagation** is the process by which an exception moves from the method where it occurred to its calling methods until a matching handler is found.

If no handler is found, the exception becomes uncaught.

**Example:**

\```java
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
            System.out.println("Exception handled in main");
        }
    }
}
\```

**Expected Output:**

\```text
Exception handled in main
\```

**Propagation Flow:**

\```text
method3()
   |
   | Exception occurs
   v
method2()
   |
   v
method1()
   |
   v
main()
   |
   v
Exception handled
\```

**Important Points:**
- Exception propagation follows the method call stack.
- It continues until a matching handler is found.
- Checked exceptions must be caught or declared.
- Unchecked exceptions can propagate without being declared.

---

# Section 7: Exception Propagation (Q55–Q60)

### Q55. What is Exception Propagation in Java?

**Exception Propagation** is the process by which an exception moves from the method where it occurs to its calling methods until a matching exception handler is found.

If the current method does not handle the exception, it is passed to its caller.

**Example:**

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
            System.out.println("Exception handled in main");
        }
    }
}
```

**Expected Output:**

```text
Exception handled in main
```

**Explanation:**

1. `method3()` generates an ArithmeticException.
2. `method3()` does not handle it.
3. The exception propagates to `method2()`.
4. `method2()` also does not handle it.
5. It propagates to `method1()` and then to `main()`.
6. The catch block in `main()` handles the exception.

**Exception Propagation Flow:**

```text
method3()
   |
   | Exception occurs
   v
method2()
   |
   v
method1()
   |
   v
main()
   |
   v
Exception handled
```

**Interview Points:**

- Exception propagation follows the method call stack.
- It continues until a matching exception handler is found.
- If no handler is found, the exception becomes uncaught.
- Checked exceptions must be caught or declared.
- Unchecked exceptions do not need to be declared.

---

### Q56. Does Exception Propagation Work for Checked Exceptions?

Yes. Checked exceptions can propagate through multiple methods, but Java requires them to be caught or declared.

A method can use the `throws` keyword to pass responsibility for handling a checked exception to its caller.

**Example:**

```java
import java.io.IOException;

public class Main {

    static void method3() throws IOException {
        throw new IOException("File error");
    }

    static void method2() throws IOException {
        method3();
    }

    static void method1() throws IOException {
        method2();
    }

    public static void main(String[] args) {
        try {
            method1();
        } catch (IOException e) {
            System.out.println("Exception handled in main");
        }
    }
}
```

**Expected Output:**

```text
Exception handled in main
```

**Explanation:**

1. `method3()` throws an IOException.
2. `method3()` declares it using `throws`.
3. `method2()` also declares IOException.
4. `method1()` declares IOException.
5. Finally, `main()` catches the exception.

**Important Points:**

- Checked exceptions must be caught or declared.
- Each method in the call chain must handle or declare the checked exception.
- The exception can propagate through multiple methods.
- `throws` does not handle the exception; it declares the possibility of an exception.

**Interview Answer:**

Yes, checked exceptions support exception propagation. However, every method that allows the exception to propagate must either handle it using try-catch or declare it using throws. Otherwise, the compiler reports an error.

---

### Q57. Does Exception Propagation Work for Unchecked Exceptions?

Yes. Unchecked exceptions can propagate through the method call stack without being declared using `throws`.

The compiler does not force programmers to catch or declare unchecked exceptions.

**Example:**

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
            System.out.println("Unchecked exception handled");
        }
    }
}
```

**Expected Output:**

```text
Unchecked exception handled
```

**Explanation:**

- `method3()` throws ArithmeticException.
- No method in the chain handles it.
- The exception propagates automatically.
- `main()` catches it.

**Important Points:**

- Unchecked exceptions are subclasses of RuntimeException.
- They do not need to be declared using `throws`.
- They can still be caught using try-catch.
- They propagate if not handled.

**Interview Answer:**

Yes, unchecked exceptions support exception propagation. Unlike checked exceptions, the compiler does not require them to be caught or declared. They can propagate through calling methods until a matching handler is found.

---

### Q58. What Is the Difference Between Exception Throwing and Exception Propagation?

Exception throwing and exception propagation are related but different concepts.

| Exception Throwing | Exception Propagation |
|---|---|
| An exception is generated or explicitly thrown. | An already-thrown exception moves through the call stack. |
| Can happen using the `throw` keyword or due to runtime operations. | Happens when the current method does not handle the exception. |
| Starts the exceptional control flow. | Transfers the exception to calling methods. |
| Example: `throw new IOException();` | Exception moving from method3() to method2(). |

**Example of Exception Throwing:**

```java
public class Main {
    public static void main(String[] args) {
        throw new ArithmeticException("Invalid calculation");
    }
}
```

**Expected Output:**

```text
Exception in thread "main" java.lang.ArithmeticException: Invalid calculation
```

**Example of Exception Propagation:**

```java
public class Main {

    static void method2() {
        int result = 10 / 0;
    }

    static void method1() {
        method2();
    }

    public static void main(String[] args) {
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Exception propagated and handled");
        }
    }
}
```

**Expected Output:**

```text
Exception propagated and handled
```

**Interview Answer:**

Exception throwing means generating or explicitly raising an exception. Exception propagation means transferring that exception to calling methods when the current method does not handle it.

---

### Q59. Can We Handle an Exception in the Calling Method?

Yes. A calling method can handle an exception generated inside the method it calls.

Exception handling does not have to happen in the same method where the exception occurs.

**Example:**

```java
public class Main {

    static void divide() {
        int result = 10 / 0;
    }

    public static void main(String[] args) {
        try {
            divide();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled by caller");
        }
    }
}
```

**Expected Output:**

```text
Exception handled by caller
```

**Explanation:**

1. `divide()` generates ArithmeticException.
2. The exception is not handled inside `divide()`.
3. It propagates to `main()`.
4. The catch block in `main()` handles it.

**Important Points:**

- A method can allow exceptions to propagate to its caller.
- The caller can handle the exception.
- This is commonly used in layered applications.
- Checked exceptions must still be caught or declared.

**Real-World Example:**

In a backend application:

- Repository layer performs a database operation.
- Service layer calls the repository.
- Controller or a global exception handler handles the failure.

This allows different application layers to have separate responsibilities.

---

### Q60. What Happens if an Exception Is Not Handled Anywhere in the Call Stack?

If no method handles an exception, it becomes an **uncaught exception**.

The uncaught exception handling mechanism processes it. By default, Java generally prints the exception name, message and stack trace.

The affected thread terminates.

**Example:**

```java
public class Main {

    static void calculate() {
        int result = 10 / 0;
    }

    public static void main(String[] args) {
        calculate();

        System.out.println("Program continues");
    }
}
```

**Expected Output:**

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

**Explanation:**

1. `calculate()` throws ArithmeticException.
2. No catch block handles it.
3. The exception propagates to `main()`.
4. No matching handler is found.
5. The main thread terminates.
6. The statement after `calculate()` does not execute.

**Important Interview Points:**

- An uncaught exception terminates the affected thread.
- The JVM generally reports the exception and stack trace.
- An uncaught exception in one thread does not automatically terminate every other thread.
- The default uncaught exception handler can be customized.

---

# Section 8: Finally Block and Execution Flow (Q61–Q70)

### Q61. What Is the finally Block in Java?

The **finally block** is used to execute cleanup code after a try-catch structure.

It normally executes whether an exception occurs or not.

**Syntax:**

```java
try {
    // Risky code
} catch (Exception e) {
    // Exception handling
} finally {
    // Cleanup code
}
```

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try");
        } catch (Exception e) {
            System.out.println("Inside catch");
        } finally {
            System.out.println("Inside finally");
        }
    }
}
```

**Expected Output:**

```text
Inside try
Inside finally
```

**Important Points:**

- Finally is commonly used for cleanup operations.
- It normally executes after try and catch.
- It can be used with or without a catch block.
- It is not guaranteed to execute if the JVM or process terminates abruptly.
- For closing resources, try-with-resources is generally preferred.

**Interview Answer:**

The finally block is used to execute cleanup code after try-catch processing. It normally executes whether an exception occurs or not, making it useful for releasing resources and performing cleanup operations.

---

### Q62. Does Finally Always Execute in Java?

No. The finally block normally executes, but there are situations where it may not execute.

**Situations Where Finally May Not Execute:**

1. JVM terminates abruptly.
2. `System.exit()` successfully terminates the JVM.
3. The process is forcibly terminated.
4. The JVM crashes.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try");
            System.exit(0);
        } finally {
            System.out.println("Inside finally");
        }
    }
}
```

**Expected Output:**

```text
Inside try
```

**Explanation:**

- `System.exit(0)` requests JVM termination.
- The JVM terminates before the finally block executes.

**Important Interview Tip:**

Never say that finally always executes.

The technically correct statement is:

**The finally block normally executes, except in situations where the JVM or process terminates abruptly before it can run.**

---

### Q63. Does Finally Execute When an Exception Occurs?

Yes. If an exception occurs and normal exception handling continues, the finally block normally executes.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception handled");
        } finally {
            System.out.println("Finally executed");
        }
    }
}
```

**Expected Output:**

```text
Exception handled
Finally executed
```

**Explanation:**

1. The try block generates ArithmeticException.
2. The matching catch block handles it.
3. The finally block executes afterward.

**Important Point:**

Finally normally executes after the matching catch block, even when an exception occurs.

---

### Q64. Does Finally Execute If There Is No Exception?

Yes. The finally block normally executes even when no exception occurs.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 2;
            System.out.println(result);
        } finally {
            System.out.println("Cleanup completed");
        }
    }
}
```

**Expected Output:**

```text
5
Cleanup completed
```

**Explanation:**

- The division operation completes successfully.
- No catch block is required.
- The finally block executes normally.

**Interview Point:**

The execution of finally does not depend on whether an exception is thrown.

---

### Q65. Can We Write Finally Without Catch?

Yes. Java allows a try-finally structure without a catch block.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Try block executed");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
```

**Expected Output:**

```text
Try block executed
Finally block executed
```

**Important Points:**

- A catch block is optional if finally is present.
- If an exception occurs, finally normally executes before the exception propagates.
- A try block must have a valid exception-handling or resource-management structure.

**Interview Answer:**

Yes, we can write finally without catch. Java allows try-finally, which is useful when cleanup code must execute even if the exception is not handled in the current method.

---

### Q66. Can We Write Multiple Finally Blocks for One Try Block?

No. A single try statement cannot have multiple finally blocks directly.

However, nested try statements can each have their own finally block.

**Incorrect Example:**

```java
try {
    // Code
} finally {
    // First finally
} finally {
    // Second finally - compilation error
}
```

**Correct Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            try {
                System.out.println("Inner try");
            } finally {
                System.out.println("Inner finally");
            }
        } finally {
            System.out.println("Outer finally");
        }
    }
}
```

**Expected Output:**

```text
Inner try
Inner finally
Outer finally
```

**Explanation:**

- The inner try has its own finally block.
- The outer try has a separate finally block.
- The inner finally executes before the outer finally.

**Interview Point:**

Multiple finally blocks are possible in nested try structures, but one try statement cannot directly have multiple finally blocks.

---

### Q67. What Happens if an Exception Occurs Inside the Finally Block?

If an exception occurs inside finally, it can propagate to the caller.

If another exception was already propagating from the try or catch block, an exception thrown by finally can replace the original exception in ordinary try-finally code.

This can hide the original failure.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } finally {
            int value = 20 / 0;
        }
    }
}
```

**Expected Output:**

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

**Explanation:**

1. The try block throws ArithmeticException.
2. Before the original exception finishes propagating, finally executes.
3. The finally block also throws ArithmeticException.
4. The exception thrown inside finally becomes the exception that propagates.
5. The original exception can be lost as the primary exception.

**Important Points:**

- An exception in finally can replace an exception from try.
- This can hide the original failure.
- Avoid throwing exceptions unnecessarily from finally.
- Try-with-resources provides suppressed-exception handling for resource-closing failures.

---

### Q68. What Happens if We Use Return Inside the Finally Block?

A return statement inside finally can override a return value from the try or catch block.

This is generally considered bad practice because it can hide exceptions and make program behavior confusing.

**Example:**

```java
public class Main {

    static int calculate() {
        try {
            return 10;
        } finally {
            return 20;
        }
    }

    public static void main(String[] args) {
        System.out.println(calculate());
    }
}
```

**Expected Output:**

```text
20
```

**Explanation:**

1. The try block attempts to return 10.
2. The finally block executes before the method completes.
3. The return statement in finally overrides the earlier return.
4. The final result is 20.

**Important Interview Points:**

- A return in finally overrides an earlier return.
- It can suppress an exception that was about to propagate.
- It makes code difficult to understand.
- Avoid return statements inside finally blocks.

**Best Practice:**

Never use return inside finally unless there is an exceptional and well-justified reason.

---

### Q69. What Is the Execution Order of Try, Catch and Finally?

The execution order depends on whether an exception occurs and whether it is handled.

**Case 1: No Exception**

Execution order:

1. Try block executes.
2. Catch block is skipped.
3. Finally block executes.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Try");
        } catch (Exception e) {
            System.out.println("Catch");
        } finally {
            System.out.println("Finally");
        }
    }
}
```

**Expected Output:**

```text
Try
Finally
```

**Case 2: Exception Occurs and Is Handled**

Execution order:

1. Try block executes until the exception occurs.
2. Remaining statements in try are skipped.
3. Matching catch block executes.
4. Finally block executes.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Before exception");

            int result = 10 / 0;

            System.out.println("After exception");
        } catch (ArithmeticException e) {
            System.out.println("Catch");
        } finally {
            System.out.println("Finally");
        }
    }
}
```

**Expected Output:**

```text
Before exception
Catch
Finally
```

**Case 3: Exception Occurs but Is Not Handled**

Execution order:

1. Try block executes until the exception occurs.
2. No matching catch block executes.
3. Finally normally executes.
4. Exception propagates to the caller.

**Example:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Try");

            int result = 10 / 0;

        } finally {
            System.out.println("Finally");
        }
    }
}
```

**Expected Output:**

```text
Try
Finally
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

**Important Interview Points:**

- Finally normally executes after try-catch processing.
- Statements after the exception inside try are skipped.
- Catch executes only when an appropriate exception is thrown.
- If no catch matches, the exception propagates after finally executes.

---

### Q70. What Is the Difference Between Finally Block and finalize() Method?

`finally` is a block used in exception handling, whereas `finalize()` was a method historically associated with garbage collection.

| finally | finalize() |
|---|---|
| It is a block used with try-catch. | It was a method of the Object class. |
| Used for cleanup during exception handling. | Historically intended for cleanup before object reclamation. |
| Normally executes after try-catch processing. | Its execution was never guaranteed. |
| Controlled by program execution flow. | Invocation depended on garbage collection. |
| It is not a method. | It was a method. |

**Example of finally:**

```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try");
        } finally {
            System.out.println("Finally executed");
        }
    }
}
```

**Expected Output:**

```text
Inside try
Finally executed
```

**Important Information About finalize():**

- `finalize()` was historically associated with garbage collection.
- Its execution was not guaranteed.
- It was deprecated in Java 9.
- It was deprecated for removal in Java 18.
- It should not be used for resource management.
- Modern Java recommends try-with-resources and explicit resource management.

**Interview Answer:**

The finally block is part of Java's exception-handling mechanism and normally executes after try-catch processing. The finalize() method was historically used for cleanup before garbage collection, but its execution was unreliable and it has been deprecated for removal. Modern Java recommends try-with-resources for resource management.

---

# Section 9: Custom Exceptions (Q71–Q75)

### Q71. What Is a Custom Exception in Java?

A **Custom Exception** is a user-defined exception created by extending an existing exception class.

Java provides built-in exceptions, but sometimes application-specific situations require our own exception types.

**Example:**

```java
class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Main {

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }

        System.out.println("Eligible");
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Expected Output:**

```text
Age must be 18 or above
```

**Explanation:**

1. `InvalidAgeException` is a custom checked exception.
2. It extends the `Exception` class.
3. The constructor calls `super(message)` to pass the message to the parent class.
4. `checkAge()` throws the exception when age is below 18.
5. The catch block handles it.

**Important Points:**

- Custom exceptions represent application-specific errors.
- They improve code readability and error classification.
- They can be checked or unchecked.
- Custom checked exceptions generally extend `Exception`.
- Custom unchecked exceptions generally extend `RuntimeException`.

---

### Q72. How Do You Create a Custom Checked Exception?

A custom checked exception is created by extending the `Exception` class, excluding its unchecked subclass `RuntimeException`.

The compiler requires callers to catch or declare it.

**Example:**

```java
class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Main {

    static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient account balance"
            );
        }

        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args) {
        try {
            withdraw(5000, 7000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Expected Output:**

```text
Insufficient account balance
```

**Important Points:**

- A custom checked exception extends `Exception`.
- It must be caught or declared.
- It is useful when the caller is expected to handle a recoverable condition.
- The exception message can be passed through the constructor.

**Interview Answer:**

We create a custom checked exception by extending the Exception class. The compiler then requires the exception to be caught or declared using throws. It is useful for application-specific conditions that callers are expected to handle.

---

### Q73. How Do You Create a Custom Unchecked Exception?

A custom unchecked exception is created by extending the `RuntimeException` class.

The compiler does not force callers to catch or declare it.

**Example:**

```java
class InvalidProductException extends RuntimeException {

    public InvalidProductException(String message) {
        super(message);
    }
}

public class Main {

    static void checkProduct(int productId) {
        if (productId <= 0) {
            throw new InvalidProductException(
                "Invalid product ID"
            );
        }

        System.out.println("Valid product");
    }

    public static void main(String[] args) {
        try {
            checkProduct(-10);
        } catch (InvalidProductException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Expected Output:**

```text
Invalid product ID
```

**Important Points:**

- A custom unchecked exception extends `RuntimeException`.
- It does not need to be caught or declared.
- It is useful for programming errors or violated application invariants.
- It can still be handled using try-catch.

**Interview Answer:**

A custom unchecked exception is created by extending RuntimeException. Unlike checked exceptions, the compiler does not require it to be caught or declared. It is commonly used for invalid arguments and violated business or programming rules.

---

### Q74. What Is the Difference Between Custom Checked and Custom Unchecked Exceptions?

| Custom Checked Exception | Custom Unchecked Exception |
|---|---|
| Extends `Exception`. | Extends `RuntimeException`. |
| Compiler requires handling or declaration. | Compiler does not require handling or declaration. |
| Suitable for conditions callers may reasonably recover from. | Suitable for programming errors or violated invariants. |
| Requires `try-catch` or `throws`. | Can propagate without declaration. |
| Example: `InsufficientBalanceException`. | Example: `InvalidProductException`. |

**Code Structure:**

**Custom Checked Exception:**

```java
class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}
```

**Custom Unchecked Exception:**

```java
class MyException extends RuntimeException {
    MyException(String message) {
        super(message);
    }
}
```

**Interview Point:**

The main difference is compiler enforcement. Checked exceptions must be caught or declared, whereas unchecked exceptions do not have this requirement.

---

### Q75. Why Do We Use Custom Exceptions in Real-World Applications?

Custom exceptions help represent specific application failures instead of using generic exceptions for every situation.

**Example:**

In an e-commerce application, we may create:

- `ProductNotFoundException`
- `InsufficientStockException`
- `InvalidCouponException`
- `PaymentFailedException`
- `UserNotFoundException`

**Example Code:**

```java
class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class Main {

    static void findProduct(int productId) {
        if (productId != 101) {
            throw new ProductNotFoundException(
                "Product not found: " + productId
            );
        }

        System.out.println("Product found");
    }

    public static void main(String[] args) {
        try {
            findProduct(999);
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Expected Output:**

```text
Product not found: 999
```

**Advantages:**

1. Improves code readability.
2. Makes errors easier to identify.
3. Separates different application failure conditions.
4. Supports centralized exception handling.
5. Makes debugging and maintenance easier.

**Backend Development Connection:**

In Spring Boot, custom exceptions can be handled centrally using `@ControllerAdvice` and `@ExceptionHandler`.

---

# Section 10: Exception Chaining and Rethrowing (Q76–Q79)

### Q76. What Is Exception Chaining in Java?

**Exception Chaining** is the process of associating one exception with another exception that caused it.

It helps preserve the original cause of a failure when a lower-level exception is converted into a higher-level exception.

**Example:**

```java
public class Main {

    static void processData() {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            throw new RuntimeException(
                "Unable to process data", e
            );
        }
    }

    public static void main(String[] args) {
        try {
            processData();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getCause());
        }
    }
}
```

**Expected Output:**

```text
Unable to process data
java.lang.ArithmeticException: / by zero
```

**Explanation:**

- ArithmeticException is the original exception.
- RuntimeException is the higher-level exception.
- The original exception is passed as the cause.
- `getCause()` retrieves the original exception.

**Important Points:**

- Exception chaining preserves the original failure.
- It is useful in layered applications.
- It helps maintain debugging information.
- Constructors accepting a cause are commonly used.

---

### Q77. What Is Exception Wrapping?

**Exception Wrapping** means catching an exception and throwing another exception that represents the failure at a different abstraction level.

The original exception can be retained as the cause.

**Example:**

```java
import java.io.IOException;

public class Main {

    static void readFile() {
        try {
            throw new IOException("File not found");
        } catch (IOException e) {
            throw new RuntimeException(
                "Unable to load application data", e
            );
        }
    }

    public static void main(String[] args) {
        try {
            readFile();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            System.out.println("Cause: " + e.getCause().getMessage());
        }
    }
}
```

**Expected Output:**

```text
Unable to load application data
Cause: File not found
```

**Why Is It Used?**

- To hide low-level implementation details from higher layers.
- To provide meaningful application-level errors.
- To preserve the original cause.
- To maintain a consistent exception-handling strategy.

**Real-World Example:**

A database library may throw a low-level SQL exception. A repository layer may wrap it in a more meaningful data-access exception.

**Interview Point:**

Exception wrapping changes the exception type while preserving the original exception as its cause when properly chained.

---

### Q78. What Is Rethrowing an Exception in Java?

**Rethrowing** means catching an exception and throwing it again.

It is useful when a method needs to perform some operation, such as logging, but the caller should still handle the exception.

**Example:**

```java
public class Main {

    static void process() {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Logging exception");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main");
        }
    }
}
```

**Expected Output:**

```text
Logging exception
Exception handled in main
```

**Explanation:**

1. The exception occurs inside `process()`.
2. The catch block catches it.
3. A message is printed.
4. The same exception is thrown again using `throw e`.
5. The caller handles it.

**Important Points:**

- Rethrowing allows the caller to handle the exception.
- The same exception object can be thrown again.
- Logging can be performed before rethrowing.
- Avoid logging the same exception repeatedly at every layer.

---

### Q79. What Is the Difference Between Exception Chaining, Wrapping and Rethrowing?

| Exception Chaining | Exception Wrapping | Rethrowing |
|---|---|---|
| Associates an exception with its cause. | Throws another exception around the original one. | Throws the caught exception again. |
| Preserves the original cause. | Usually changes the exception type. | Usually keeps the same exception object. |
| Uses cause-related constructors or `initCause()`. | Commonly uses a new exception with the original cause. | Uses `throw e`. |
| Useful for preserving failure history. | Useful for changing abstraction levels. | Useful for passing responsibility to callers. |

**Example:**

```java
// Chaining / Wrapping
throw new RuntimeException("Higher-level error", originalException);

// Rethrowing
throw e;
```

**Interview Answer:**

Exception chaining associates an exception with its original cause. Exception wrapping throws a new exception while preserving the original cause. Rethrowing throws the caught exception again so that another method can handle it.

---

# Section 11: Try-with-resources and Resource Management (Q80–Q83)

### Q80. What Is Try-with-resources in Java?

**Try-with-resources** is a feature introduced in Java 7 that automatically closes resources after the try block completes.

It is commonly used with files, streams, database connections and other resources implementing `AutoCloseable`.

**Example:**

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        try (BufferedReader reader =
                     new BufferedReader(new FileReader("data.txt"))) {

            System.out.println(reader.readLine());

        } catch (IOException e) {
            System.out.println("File operation failed");
        }
    }
}
```

**Expected Output (if data.txt contains Hello Java):**

```text
Hello Java
```

**Explanation:**

- The BufferedReader is declared inside the try parentheses.
- Java automatically closes it when the try statement finishes.
- The resource is closed even if an exception occurs during the try block.
- The catch block handles IOException.

**Advantages:**

1. Automatic resource management.
2. Less boilerplate code.
3. Reduces resource leaks.
4. Improves readability.
5. Handles resource-closing exceptions more safely.

**Important Point:**

The resource must implement `AutoCloseable` to be used in try-with-resources.

---

### Q81. What Is AutoCloseable in Java?

`AutoCloseable` is an interface in Java that represents a resource that can be closed automatically.

It was introduced in Java 7.

It contains the `close()` method.

**Method:**

```java
void close() throws Exception;
```

**Example:**

```java
class MyResource implements AutoCloseable {

    public void use() {
        System.out.println("Resource is being used");
    }

    @Override
    public void close() {
        System.out.println("Resource closed");
    }
}

public class Main {

    public static void main(String[] args) {
        try (MyResource resource = new MyResource()) {
            resource.use();
        }
    }
}
```

**Expected Output:**

```text
Resource is being used
Resource closed
```

**Explanation:**

- `MyResource` implements AutoCloseable.
- It provides an implementation of `close()`.
- Try-with-resources automatically calls `close()` when the try statement completes.

**Important Points:**

- AutoCloseable supports automatic resource management.
- Its `close()` method can throw Exception.
- It is used by try-with-resources.
- Resources are closed automatically in reverse declaration order.

---

### Q82. What Is the Difference Between AutoCloseable and Closeable?

Both interfaces are used for resource management, but they have some differences.

| AutoCloseable | Closeable |
|---|---|
| Introduced in Java 7. | Introduced in Java 5. |
| Present in `java.lang`. | Present in `java.io`. |
| `close()` can throw Exception. | `close()` throws IOException. |
| Used for general resource management. | Mainly used for I/O resources. |
| Its close method is not required to be idempotent by the interface contract. | Its close method is required to have no effect if the resource is already closed. |

**Relationship:**

```text
AutoCloseable
     |
     |
  Closeable
```

`Closeable` extends `AutoCloseable`.

**Interview Answer:**

AutoCloseable is a general resource-management interface introduced in Java 7. Closeable extends AutoCloseable and is mainly used for I/O resources. Their main difference is the exception declared by the close method and their resource-management contracts.

---

### Q83. What Are Suppressed Exceptions in Java?

**Suppressed Exceptions** are exceptions that occur while another exception is already being thrown.

They are especially important in try-with-resources when the main try block throws an exception and closing a resource also throws an exception.

The original exception remains primary, while the closing exception is suppressed.

**Example:**

```java
class MyResource implements AutoCloseable {

    public void use() throws Exception {
        throw new Exception("Main operation failed");
    }

    @Override
    public void close() throws Exception {
        throw new Exception("Resource closing failed");
    }
}

public class Main {

    public static void main(String[] args) {
        try (MyResource resource = new MyResource()) {
            resource.use();
        } catch (Exception e) {
            System.out.println("Main: " + e.getMessage());

            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("Suppressed: " + suppressed.getMessage());
            }
        }
    }
}
```

**Expected Output:**

```text
Main: Main operation failed
Suppressed: Resource closing failed
```

**Explanation:**

1. `use()` throws the primary exception.
2. Java attempts to close the resource.
3. `close()` also throws an exception.
4. The original exception remains primary.
5. The closing exception is attached as a suppressed exception.
6. `getSuppressed()` retrieves suppressed exceptions.

**Important Points:**

- Suppressed exceptions are available through `getSuppressed()`.
- They help preserve multiple failures.
- They are commonly associated with try-with-resources.
- They prevent a closing failure from simply replacing the primary failure.

---

# Section 12: Stack Trace and Exception Debugging (Q84–Q85)

### Q84. What Is a Stack Trace in Java?

A **Stack Trace** is a report that shows the sequence of method calls active when an exception occurred.

It helps developers identify where an exception originated and how execution reached that point.

**Example:**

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
        method1();
    }
}
```

**Expected Output (stack trace abbreviated):**

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
    at Main.method3(Main.java:4)
    at Main.method2(Main.java:8)
    at Main.method1(Main.java:12)
    at Main.main(Main.java:16)
```

**Explanation:**

- The first application stack frame generally identifies where the exception originated.
- The remaining frames show the calling methods.
- File names and line numbers help locate the problem.

**Important Points:**

- A stack trace helps debug exceptions.
- It shows the method-call sequence.
- It usually contains class names, method names and line numbers.
- `printStackTrace()` prints the stack trace.

---

# Section 12: Stack Trace and Exception Debugging (Q85)

### Q85. What Is the Difference Between getMessage(), toString() and printStackTrace()?

These are commonly used methods of the `Throwable` class in Java.

They provide different types of information about an exception.

| Method | Description | Return Type |
|---|---|---|
| `getMessage()` | Returns the detail message of the exception. | String |
| `toString()` | Returns the exception class name and message. | String |
| `printStackTrace()` | Prints the exception and its stack trace. | void |

**Example:**

```java
public class Main {

    public static void main(String[] args) {
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Message: " + e.getMessage());

            System.out.println("ToString: " + e.toString());

            e.printStackTrace();
        }
    }
}
```

**Expected Output (stack trace location may vary):**

```text
Message: / by zero
ToString: java.lang.ArithmeticException: / by zero
java.lang.ArithmeticException: / by zero
    at Main.main(Main.java:5)
```

**Explanation:**

1. `getMessage()` returns only the detail message.
2. `toString()` returns the exception class name along with its message.
3. `printStackTrace()` prints the exception and its stack trace.
4. `printStackTrace()` normally prints to standard error, so output ordering relative to standard output can vary.

**Important Interview Points:**

- `getMessage()` may return null if no detail message was provided.
- `toString()` returns a String.
- `printStackTrace()` returns void.
- All three methods are inherited from `Throwable`.

**Interview Answer:**

`getMessage()` returns the exception's detail message, `toString()` returns its class name and message, and `printStackTrace()` prints the complete stack trace to help developers debug the problem.

---

# Section 13: Exception Handling in Multithreading (Q86–Q88)

### Q86. How Does Exception Handling Work in Multithreading?

In Java multithreading, each thread has its own execution path and call stack.

An exception thrown in one thread does not automatically propagate to another thread's call stack.

If an exception remains uncaught, the affected thread terminates.

**Example:**

```java
public class Main {

    public static void main(String[] args) {

        Thread thread = new Thread(() -> {
            int result = 10 / 0;
        });

        thread.start();

        System.out.println("Main thread continues");
    }
}
```

**Possible Output:**

```text
Main thread continues
Exception in thread "Thread-0" java.lang.ArithmeticException: / by zero
```

**Note:** The relative order of output from different threads is not guaranteed.

**Explanation:**

1. The main thread creates a new thread.
2. The new thread executes its task.
3. The task throws ArithmeticException.
4. No catch block handles the exception.
5. The new thread terminates.
6. The main thread can continue independently.

**Important Points:**

- Every thread has its own call stack.
- An exception in one thread does not automatically reach another thread's catch block.
- An uncaught exception terminates the affected thread.
- Thread-specific exception handling is important in concurrent applications.

**Interview Answer:**

In Java multithreading, each thread has its own call stack. An exception thrown in one thread does not automatically propagate to another thread. If it remains uncaught, the affected thread terminates.

---

### Q87. What Is UncaughtExceptionHandler in Java?

`UncaughtExceptionHandler` is an interface used to handle exceptions that remain uncaught in a thread.

It provides a mechanism to perform custom actions when a thread terminates because of an uncaught exception.

**Example:**

```java
public class Main {

    public static void main(String[] args) {

        Thread thread = new Thread(() -> {
            int result = 10 / 0;
        });

        thread.setUncaughtExceptionHandler((t, e) -> {
            System.out.println("Thread: " + t.getName());
            System.out.println(
                "Exception: " + e.getClass().getSimpleName()
            );
        });

        thread.start();
    }
}
```

**Expected Output:**

```text
Thread: Thread-0
Exception: ArithmeticException
```

**Explanation:**

1. A new thread is created.
2. An uncaught exception handler is registered.
3. The thread throws ArithmeticException.
4. The handler receives the thread and exception.
5. The handler prints the thread name and exception type.

**Important Points:**

- It is associated with a particular thread.
- It receives the thread and uncaught exception.
- It is useful for logging and monitoring.
- It does not make the failed thread continue execution.
- A default uncaught exception handler can also be configured.

**Interview Answer:**

UncaughtExceptionHandler is an interface that provides a callback when a thread terminates due to an uncaught exception. It is commonly used for logging and monitoring thread failures.

---

### Q88. How Do You Handle Exceptions in ExecutorService?

`ExecutorService` is used to manage and execute asynchronous tasks using a thread pool.

Exception handling depends on whether we use `execute()` or `submit()`.

**1. Using execute():**

- `execute()` accepts a Runnable task.
- It does not return a Future.
- An uncaught exception from the task can reach the worker thread's uncaught-exception handling mechanism.

**2. Using submit():**

- `submit()` returns a Future.
- Exceptions from submitted tasks are captured by the Future.
- Calling `get()` throws an `ExecutionException` if the task failed.

**Example:**

```java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;

public class Main {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        Future<?> future = executor.submit(() -> {
            int result = 10 / 0;
        });

        try {
            future.get();

        } catch (ExecutionException e) {
            System.out.println("Task failed");

            System.out.println(
                e.getCause().getClass().getSimpleName()
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            System.out.println("Main thread interrupted");

        } finally {
            executor.shutdown();
        }
    }
}
```

**Expected Output:**

```text
Task failed
ArithmeticException
```

**Explanation:**

1. An ExecutorService is created.
2. A task is submitted using `submit()`.
3. The task throws ArithmeticException.
4. The exception is captured by the Future.
5. `future.get()` throws ExecutionException.
6. `getCause()` retrieves the original exception.
7. The executor is shut down.

**Important Points:**

- `execute()` does not return a Future.
- `submit()` returns a Future.
- Exceptions from submitted tasks are captured in the Future.
- `Future.get()` can throw `ExecutionException`.
- `Future.get()` can also throw `InterruptedException`.
- Restore the interrupted status when handling InterruptedException if the method cannot propagate it.
- Shut down the executor when it is no longer needed.

**Interview Answer:**

In ExecutorService, exceptions from tasks submitted using submit() are captured by the returned Future. When get() is called, an ExecutionException is thrown if the task failed. The original exception can be accessed using getCause().

---

# Section 14: CompletableFuture and Java Streams (Q89–Q91)

### Q89. How Do You Handle Exceptions in CompletableFuture?

`CompletableFuture` is used for asynchronous and non-blocking programming.

It provides methods to handle exceptions during asynchronous computation.

Important methods include:

1. `exceptionally()`
2. `handle()`
3. `whenComplete()`

**Example Using exceptionally():**

```java
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        CompletableFuture<Integer> future =
                CompletableFuture.supplyAsync(() -> {
                    int result = 10 / 0;
                    return result;
                });

        CompletableFuture<Integer> handled =
                future.exceptionally(e -> {
                    System.out.println("Exception handled");
                    return 0;
                });

        System.out.println(handled.join());
    }
}
```

**Expected Output:**

```text
Exception handled
0
```

**Explanation:**

1. `supplyAsync()` starts an asynchronous computation.
2. Division by zero throws ArithmeticException.
3. The future completes exceptionally.
4. `exceptionally()` handles the failure.
5. It returns 0 as a fallback result.
6. `join()` returns the recovered value.

**Difference Between Methods:**

| Method | Purpose |
|---|---|
| `exceptionally()` | Handles failure and provides a fallback result. |
| `handle()` | Processes success or failure and can transform the result. |
| `whenComplete()` | Observes success or failure without normally changing the result. |

**Important Points:**

- CompletableFuture supports asynchronous exception handling.
- `exceptionally()` is useful for recovery.
- `handle()` can process both success and failure.
- `whenComplete()` is useful for logging and monitoring.
- `join()` throws an unchecked `CompletionException` when the computation fails without recovery.

**Interview Answer:**

CompletableFuture provides exceptionally(), handle() and whenComplete() for exception handling. exceptionally() is used for recovery, handle() processes both success and failure, and whenComplete() is mainly used for observing completion.

---

### Q90. How Do You Handle Exceptions in Java Streams?

Java Streams use functional interfaces such as `Function`, `Consumer` and `Predicate`.

These standard functional interfaces do not declare checked exceptions in their abstract methods.

Therefore, checked exceptions cannot be directly thrown from ordinary stream lambdas unless they are handled or adapted.

**Example: Handling an Unchecked Exception**

```java
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> values =
                Arrays.asList("10", "20", "abc", "30");

        values.stream()
                .forEach(value -> {
                    try {
                        int number = Integer.parseInt(value);
                        System.out.println(number);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid value: " + value);
                    }
                });
    }
}
```

**Expected Output:**

```text
10
20
Invalid value: abc
30
```

**Explanation:**

- The stream processes each string.
- Valid numeric strings are converted into integers.
- `"abc"` causes NumberFormatException.
- The catch block handles the invalid value.
- Processing continues with the next element.

**Important Points:**

- Standard stream functional interfaces do not declare checked exceptions.
- Checked exceptions need to be handled or wrapped.
- Unchecked exceptions can propagate out of stream operations.
- Exception handling should not make stream pipelines unnecessarily complicated.

**Interview Answer:**

Java Stream functional interfaces generally do not declare checked exceptions. Therefore, checked exceptions must be handled inside the lambda or adapted using a suitable wrapper. Unchecked exceptions can propagate normally.

---

### Q91. What Is the Difference Between exceptionally(), handle() and whenComplete()?

These methods are used for exception handling in `CompletableFuture`.

| exceptionally() | handle() | whenComplete() |
|---|---|---|
| Handles failure. | Handles success and failure. | Observes success and failure. |
| Can provide a fallback result. | Can transform the result. | Normally preserves the original result or failure. |
| Runs when the previous stage fails. | Runs regardless of the previous stage's outcome. | Runs regardless of the previous stage's outcome. |
| Useful for recovery. | Useful for transformation and recovery. | Useful for logging and monitoring. |

**Example:**

```java
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        CompletableFuture<Integer> future =
                CompletableFuture.supplyAsync(() -> 10 / 0);

        // Recovery
        CompletableFuture<Integer> recovered =
                future.exceptionally(e -> 0);

        // Handle success or failure
        CompletableFuture<Integer> handled =
                future.handle((result, error) -> {
                    if (error != null) {
                        return 0;
                    }
                    return result;
                });

        // Observe completion
        future.whenComplete((result, error) -> {
            if (error != null) {
                System.out.println("Task failed");
            }
        });
    }
}
```

**Important Points:**

- `exceptionally()` provides recovery from failure.
- `handle()` can transform successful or failed completion.
- `whenComplete()` is intended for observing completion.
- If a whenComplete action itself throws an exception, the dependent stage can complete exceptionally.

**Interview Answer:**

`exceptionally()` handles failures and can return a fallback value. `handle()` processes both successful and failed results and can transform them. `whenComplete()` is mainly used to observe completion, such as logging, without normally changing the result.

---

# Section 15: Exception Handling Best Practices and Design (Q92–Q100)

### Q92. What Are the Best Practices for Exception Handling in Java?

Good exception handling makes applications reliable, readable and easier to maintain.

**Important Best Practices:**

1. Catch specific exceptions instead of using generic Exception unnecessarily.
2. Never ignore exceptions silently.
3. Use meaningful exception messages.
4. Do not use exceptions for normal program flow.
5. Clean up resources properly.
6. Prefer try-with-resources for resource management.
7. Preserve the original cause when wrapping exceptions.
8. Log exceptions at an appropriate layer.
9. Avoid exposing sensitive internal details to users.
10. Do not catch and suppress exceptions without a valid reason.

**Bad Practice:**

```java
try {
    int result = 10 / 0;
} catch (Exception e) {
    // Ignoring exception
}
```

**Good Practice:**

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Invalid arithmetic operation");
}
```

**Interview Answer:**

Exception-handling best practices include catching specific exceptions, avoiding empty catch blocks, using meaningful messages, preserving original causes, using try-with-resources and logging errors at appropriate layers.

---

### Q93. Why Should We Avoid Empty Catch Blocks?

An empty catch block silently ignores an exception.

This makes debugging difficult because the program hides the failure without reporting or handling it.

**Bad Example:**

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    // Empty catch block
}
```

**Problems:**

- Errors remain hidden.
- Debugging becomes difficult.
- Program behavior may become incorrect.
- Important failures may go unnoticed.

**Better Example:**

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Invalid arithmetic operation");
    e.printStackTrace();
}
```

**Important Points:**

- Catch an exception only when you can handle it meaningfully.
- You may recover from it, translate it or add useful context.
- Do not silently ignore unexpected failures.
- Logging should be appropriate and should not expose sensitive information.

**Interview Answer:**

Empty catch blocks should generally be avoided because they silently suppress errors. This makes debugging difficult and can hide important application failures.

---

### Q94. Why Should We Catch Specific Exceptions Instead of Exception?

Catching specific exceptions allows us to handle different failure conditions correctly.

A general catch block may hide programming errors and make recovery difficult.

**Bad Example:**

```java
try {
    int result = 10 / 0;
} catch (Exception e) {
    System.out.println("Something went wrong");
}
```

**Better Example:**

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Invalid arithmetic operation");
}
```

**Advantages:**

1. More precise error handling.
2. Better debugging.
3. Clearer code.
4. Easier maintenance.
5. Different recovery strategies for different failures.

**Interview Points:**

- Catch the most specific exception that you can meaningfully handle.
- Avoid broad catch blocks when they hide programming errors.
- Broad exception handling can be appropriate at application boundaries for centralized reporting or translation.

**Interview Answer:**

Specific exception handling makes code more precise and maintainable. It allows us to apply different recovery strategies for different failures instead of treating every error in the same way.

---

### Q95. Why Should We Avoid Using Exceptions for Normal Program Flow?

Exceptions are designed to represent exceptional conditions, not routine decisions.

Using exceptions for normal control flow makes code harder to understand and can add unnecessary overhead.

**Example:**

Using exception-based parsing:

```java
try {
    int number = Integer.parseInt("100");
    System.out.println(number);
} catch (NumberFormatException e) {
    System.out.println("Invalid number");
}
```

This is valid because parsing can legitimately fail.

However, repeatedly using exceptions as a substitute for ordinary checks can be poor design.

**Better Example for a Known Input Format:**

```java
public class Main {

    public static void main(String[] args) {

        String value = "100";

        if (value.matches("\\d+")) {
            int number = Integer.parseInt(value);
            System.out.println(number);
        } else {
            System.out.println("Invalid number");
        }
    }
}
```

**Expected Output:**

```text
100
```

**Important Points:**

- Exceptions should represent exceptional situations.
- Normal business decisions should generally use conditions.
- Avoid exception-driven loops and routine branching.
- Validation should match the actual input requirements.

**Interview Answer:**

Exceptions should be used for exceptional situations rather than routine decisions. Normal business logic should generally use conditions because it makes code clearer and avoids unnecessary exception handling.

---

## Q96. What is ExecutionException in Java?

`ExecutionException` is a checked exception thrown by `Future.get()` when a task submitted through an ExecutorService completes exceptionally.

It wraps the actual exception thrown by the task.

**Example:**

```java
ExecutorService executor = Executors.newSingleThreadExecutor();

Future<Integer> future = executor.submit(() -> {
    throw new IllegalArgumentException("Invalid input");
});

try {
    future.get();
} catch (ExecutionException e) {
    System.out.println("Cause: " + e.getCause());
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
} finally {
    executor.shutdown();
}
```

**Expected Output:**

```text
Cause: java.lang.IllegalArgumentException: Invalid input
```

**Important Points:**
- `ExecutionException` is checked.
- It is thrown when `Future.get()` retrieves a failed task's result.
- `getCause()` provides the original exception.
- The actual exception is wrapped inside `ExecutionException`.

**Interview Point:**

ExecutionException represents a failure during asynchronous task execution. We should inspect its cause to understand the original problem.

---

## Q97. How do we handle exceptions in CompletableFuture?

`CompletableFuture` provides methods to handle exceptions in asynchronous operations.

The three important methods are:

| Method | Purpose |
|---|---|
| `exceptionally()` | Recovers from an exception and provides a fallback result |
| `handle()` | Processes both successful and exceptional results |
| `whenComplete()` | Performs an action after completion without changing the result |

### 1. exceptionally()

It handles an exception and returns a fallback value.

**Example:**

```java
CompletableFuture<Integer> future =
    CompletableFuture.supplyAsync(() -> {
        throw new RuntimeException("Something went wrong");
    }).exceptionally(e -> {
        System.out.println("Error handled");
        return 0;
    });

System.out.println(future.join());
```

**Expected Output:**

```text
Error handled
0
```

### 2. handle()

It handles both successful and failed completion.

**Example:**

```java
CompletableFuture<Integer> future =
    CompletableFuture.supplyAsync(() -> {
        throw new RuntimeException("Failed");
    }).handle((result, exception) -> {
        if (exception != null) {
            return 0;
        }
        return result;
    });

System.out.println(future.join());
```

**Expected Output:**

```text
0
```

### 3. whenComplete()

It performs an action after completion. It does not recover from an exception.

**Example:**

```java
CompletableFuture<Integer> future =
    CompletableFuture.supplyAsync(() -> 100)
        .whenComplete((result, exception) -> {
            System.out.println("Task completed");
        });

System.out.println(future.join());
```

**Expected Output:**

```text
Task completed
100
```

**Important Points:**
- `exceptionally()` is mainly used for recovery.
- `handle()` can transform successful or failed completion into another result.
- `whenComplete()` is mainly used for logging or monitoring.
- If an exception remains unhandled, joining the future can throw a `CompletionException`.

**Interview Point:**

CompletableFuture provides asynchronous exception-handling mechanisms. Choose the method according to whether you need recovery, result transformation, or a completion-side effect.

---

## Q98. What is the difference between Exception and CompletionException?

Both represent exceptional conditions, but they are commonly used in different situations.

| Exception | CompletionException |
|---|---|
| General base class for many exception types | Specialized unchecked exception |
| Used throughout Java applications | Commonly used by CompletableFuture |
| Can be checked or unchecked depending on its subclass | Unchecked |
| May represent different application failures | Represents exceptional completion of an asynchronous computation |

**Example:**

```java
CompletableFuture<Integer> future =
    CompletableFuture.supplyAsync(() -> {
        throw new IllegalArgumentException("Invalid value");
    });

try {
    future.join();
} catch (CompletionException e) {
    System.out.println(e.getCause().getClass().getSimpleName());
    System.out.println(e.getCause().getMessage());
}
```

**Expected Output:**

```text
IllegalArgumentException
Invalid value
```

**Important Points:**
- `CompletionException` extends `RuntimeException`.
- It is unchecked.
- It can wrap the original exception.
- `getCause()` helps identify the original failure.
- `join()` commonly throws `CompletionException` for exceptional completion.

**Interview Point:**

CompletionException is commonly encountered when using `CompletableFuture.join()`, whereas ExecutionException is commonly encountered when retrieving results using `Future.get()`.

---

## Q99. What are the best practices for exception handling in Java?

Exception handling should make applications reliable, maintainable, and easier to debug.

**Important Best Practices:**

1. **Catch Specific Exceptions**

   Catch the exception you actually expect instead of catching every exception.

   ```java
   try {
       int result = 10 / 0;
   } catch (ArithmeticException e) {
       System.out.println("Division by zero is not allowed.");
   }
   ```

2. **Never Swallow Exceptions**

   Avoid empty catch blocks because they hide failures.

   ```java
   // Bad practice
   try {
       riskyOperation();
   } catch (Exception e) {
       // Ignoring the exception
   }
   ```

3. **Use Meaningful Error Messages**

   Provide useful information that helps identify the problem.

4. **Use Custom Exceptions When Appropriate**

   Create custom exceptions for meaningful application-specific failures.

5. **Use Try-with-resources**

   Use try-with-resources to automatically close resources such as files and database connections.

   ```java
   try (BufferedReader reader =
            new BufferedReader(new FileReader("data.txt"))) {

       System.out.println(reader.readLine());

   } catch (IOException e) {
       System.out.println("File operation failed.");
   }
   ```

6. **Preserve the Original Cause**

   When wrapping an exception, pass the original exception as the cause.

   ```java
   throw new RuntimeException("Operation failed", e);
   ```

7. **Do Not Use Exceptions for Normal Program Flow**

   Use conditions and normal control structures for expected situations.

8. **Avoid Catching Throwable**

   Catching `Throwable` can also catch serious JVM errors that applications generally should not try to handle.

9. **Log Exceptions Properly**

   Record useful diagnostic information without exposing sensitive data.

10. **Do Not Return from Finally**

    A return statement inside `finally` can override an earlier return or hide an exception.

**Interview Point:**

Good exception handling means catching exceptions at the appropriate level, preserving their original causes, providing meaningful information, and avoiding hidden failures.

---

## Q100. What are the important principles of exception handling design?

Exception handling design focuses on deciding where, when, and how exceptions should be handled.

**Important Design Principles:**

### 1. Separation of Concerns

Business logic and exception-handling logic should remain reasonably separate.

### 2. Handle Exceptions at the Appropriate Level

Handle an exception where the application has enough information to recover or take meaningful action.

### 3. Fail Fast

Detect invalid states and inputs as early as possible instead of allowing errors to spread.

### 4. Preserve Exception Information

When translating or wrapping an exception, preserve its original cause.

### 5. Use Appropriate Exception Types

Use built-in exceptions when suitable and custom exceptions when application-specific meaning is required.

### 6. Do Not Hide Failures

Avoid empty catch blocks and meaningless fallback values that make failures invisible.

### 7. Maintain Resource Safety

Use try-with-resources to ensure resources are closed properly.

### 8. Keep Exception Messages Meaningful

Messages should explain what failed and provide useful debugging context without exposing confidential information.

### 9. Avoid Excessive Exception Handling

Do not add unnecessary try-catch blocks around every statement.

### 10. Maintain Consistent Error Handling

Applications should follow consistent rules for logging, reporting, and translating exceptions.

**Real-World Example:**

Consider a banking application.

- Invalid account number: throw an appropriate validation exception.
- Insufficient balance: report a business-specific exception.
- Database connection failure: handle or translate the database-related exception at the appropriate application layer.
- Unexpected system failure: log diagnostic information and report a safe error to the user.

**Interview Point:**

A good exception-handling design makes software predictable, maintainable, secure, and easier to debug. Exceptions should communicate failures clearly rather than hide them.

---

## Advanced Interview Preparation

This document contains topic-wise Java Exception Handling interview questions with answers, explanations, and code examples.

---

# 1. throw vs throws

### Q1. What is the difference between throw and throws?

**Answer:**

- `throw` is used to explicitly throw an exception object.
- `throws` is used to declare exceptions in a method or constructor signature.

| throw | throws |
|---|---|
| Explicitly throws an exception | Declares possible exceptions |
| Used inside method or block | Used in method or constructor declaration |
| Followed by exception object | Followed by exception class names |
| Throws one exception object at a time | Can declare multiple exception types |

### Q2. Can we use throw and throws together?

**Answer:**

Yes. `throw` can explicitly throw an exception, while `throws` declares that the method may propagate that exception.

```java
static void checkAge(int age) throws Exception {

    if (age < 18) {
        throw new Exception("Not eligible");
    }
}
```

### Q3. Can we use multiple exceptions with throws?

**Answer:**

Yes. Multiple exception types can be declared using commas.

```java
void readData() throws IOException, SQLException {
}
```

### Q4. Can we use throws with unchecked exceptions?

**Answer:**

Yes. Java allows unchecked exceptions to be declared using `throws`, although it is not mandatory.

### Q5. Does throws handle an exception?

**Answer:**

No. `throws` only declares possible exceptions. It does not handle them.

### Q6. What happens if a checked exception is thrown but not caught or declared?

**Answer:**

The compiler reports an error because checked exceptions must be caught or declared.

### Q7. Can throw be used without throws?

**Answer:**

Yes. An unchecked exception can be thrown without declaring it using `throws`.

```java
throw new ArithmeticException("Invalid calculation");
```

### Q8. Can a method declare multiple exceptions using throws?

**Answer:**

Yes.

```java
void process() throws IOException, SQLException {
}
```

### Q9. Can we throw a custom exception using throw?

**Answer:**

Yes. Custom exceptions can be thrown using the `throw` keyword.

### Q10. What is the main purpose of throws?

**Answer:**

It informs the caller about exceptions that a method or constructor may propagate and transfers the responsibility of handling checked exceptions to the caller.

---

# 2. Advanced Exception Propagation

### Q11. What is exception propagation?

**Answer:**

Exception propagation is the process through which an exception moves from the method where it occurs to its calling methods until a matching catch block handles it.

### Q12. How does exception propagation work?

**Answer:**

1. An exception occurs inside a method.
2. Java searches for a matching catch block.
3. If no matching catch exists, the method terminates abnormally.
4. The exception moves to the caller.
5. This continues until a matching handler is found or the exception remains uncaught.

### Q13. Does exception propagation work for checked exceptions?

**Answer:**

Yes, but checked exceptions must be caught or declared using `throws` at each relevant method boundary.

### Q14. Does exception propagation work for unchecked exceptions?

**Answer:**

Yes. Unchecked exceptions can propagate without mandatory catch or throws declarations.

### Q15. Can constructors throw exceptions?

**Answer:**

Yes. Constructors can declare checked exceptions using `throws`.

### Q16. What happens if no catch block handles an exception?

**Answer:**

The exception remains uncaught. The current thread terminates after the JVM invokes the applicable uncaught exception handling mechanism.

### Q17. Does finally execute during exception propagation?

**Answer:**

Yes. Under normal JVM execution, the `finally` block executes while control leaves a try/catch structure, including when an exception propagates.

### Q18. Can exception propagation stop?

**Answer:**

Yes. Propagation stops when a matching catch block handles the exception.

### Q19. Can an exception propagate from a child method to a parent method?

**Answer:**

Yes. If the child method does not handle the exception, it can propagate to its caller.

### Q20. What is the difference between exception propagation and exception handling?

**Answer:**

- Exception propagation moves an exception through the call stack.
- Exception handling processes an exception using mechanisms such as try-catch.

---

# 3. Custom Checked and Unchecked Exceptions

### Q21. What is a custom exception?

**Answer:**

A custom exception is a user-defined exception class created to represent application-specific error conditions.

### Q22. How do you create a custom checked exception?

**Answer:**

By extending the `Exception` class.

```java
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}
```

### Q23. How do you create a custom unchecked exception?

**Answer:**

By extending the `RuntimeException` class.

```java
class InvalidBalanceException extends RuntimeException {

    InvalidBalanceException(String message) {
        super(message);
    }
}
```

### Q24. What is the difference between custom checked and unchecked exceptions?

**Answer:**

| Checked | Unchecked |
|---|---|
| Extends Exception | Extends RuntimeException |
| Must be caught or declared | Catching or declaring is optional |
| Compiler checks handling | Compiler does not require handling |
| Often represents recoverable conditions | Often represents programming errors or invalid states |

### Q25. Why do we use super(message) in custom exceptions?

**Answer:**

`super(message)` calls the parent exception constructor and passes the message to it.

This allows the exception's `getMessage()` method to return that message.

### Q26. Can a custom exception have multiple constructors?

**Answer:**

Yes. Custom exception classes can have overloaded constructors.

### Q27. Can we create a custom exception without a message?

**Answer:**

Yes. A custom exception can use a no-argument constructor.

### Q28. Which class should be extended to create a custom unchecked exception?

**Answer:**

`RuntimeException`.

### Q29. Which class should be extended to create a custom checked exception?

**Answer:**

`Exception`.

### Q30. When should we create custom exceptions?

**Answer:**

When an application needs meaningful exception types for specific business rules or application-level failures.

Examples:

- InvalidAgeException
- InsufficientBalanceException
- InvalidOrderException

---

# 4. Exception Chaining and Wrapping

### Q31. What is exception chaining?

**Answer:**

Exception chaining connects one exception to another original exception by preserving the original cause.

### Q32. What is exception wrapping?

**Answer:**

Exception wrapping creates a new exception and attaches an existing exception as its cause.

### Q33. Why is exception chaining useful?

**Answer:**

It preserves the original failure information while allowing an application to expose a more meaningful exception.

### Q34. What is getCause()?

**Answer:**

`getCause()` returns the original cause of an exception.

Its return type is `Throwable`.

### Q35. What is the difference between getCause() and getMessage()?

**Answer:**

| getCause() | getMessage() |
|---|---|
| Returns the original cause | Returns the exception message |
| Return type is Throwable | Return type is String |
| Used in exception chaining | Used to retrieve error messages |

### Q36. How can we wrap an exception?

**Answer:**

By passing the original exception as the cause to a new exception constructor.

```java
catch (NumberFormatException e) {
    throw new IllegalArgumentException("Invalid input", e);
}
```

### Q37. Which exception is the wrapper in the above example?

**Answer:**

`IllegalArgumentException` is the wrapper exception.

`NumberFormatException` is the original cause.

### Q38. Can an exception have a cause?

**Answer:**

Yes. Throwable supports cause information.

### Q39. What is initCause()?

**Answer:**

`initCause()` sets the cause of an exception when its cause has not already been initialized and the exception permits it.

### Q40. What is the difference between exception chaining and suppressed exceptions?

**Answer:**

- Exception chaining represents the cause of an exception.
- Suppressed exceptions represent additional exceptions that occurred while another exception was already being propagated, commonly during resource closing.

---

# 5. try-with-resources

### Q41. What is try-with-resources?

**Answer:**

Try-with-resources is a Java feature that automatically closes resources after the try block finishes.

### Q42. In which Java version was try-with-resources introduced?

**Answer:**

Java 7.

### Q43. Which interface must a resource implement to work with try-with-resources?

**Answer:**

The resource must implement `AutoCloseable` or an interface/class that inherits its resource-closing contract, such as `Closeable`.

### Q44. What is the main advantage of try-with-resources?

**Answer:**

It automatically closes resources and reduces resource leaks and boilerplate cleanup code.

### Q45. Can we declare multiple resources in try-with-resources?

**Answer:**

Yes. Multiple resources can be declared using semicolons.

```java
try (
    FileReader reader = new FileReader("input.txt");
    BufferedReader br = new BufferedReader(reader)
) {
    System.out.println(br.readLine());
}
```

### Q46. In which order are multiple resources closed?

**Answer:**

Resources are closed in reverse order of declaration.

This follows the Last In, First Out (LIFO) principle.

### Q47. Does try-with-resources close resources if an exception occurs?

**Answer:**

Yes. Resources are automatically closed even if an exception occurs inside the try block.

### Q48. Can we use catch and finally with try-with-resources?

**Answer:**

Yes. A try-with-resources statement can be followed by catch and finally blocks.

### Q49. What is the Java 9 improvement in try-with-resources?

**Answer:**

Java 9 allows an existing final or effectively final resource variable to be referenced directly inside try-with-resources.

### Q50. Is try-with-resources better than traditional finally-based resource closing?

**Answer:**

For resources implementing AutoCloseable, try-with-resources is generally preferred because it handles automatic closing and suppressed exceptions correctly.

---

# 6. AutoCloseable vs Closeable

### Q51. What is AutoCloseable?

**Answer:**

AutoCloseable is an interface in the `java.lang` package that allows resources to be automatically closed through try-with-resources.

### Q52. What is Closeable?

**Answer:**

Closeable is an interface in the `java.io` package that extends AutoCloseable and is mainly used for I/O resources.

### Q53. What is the difference between AutoCloseable and Closeable?

**Answer:**

| AutoCloseable | Closeable |
|---|---|
| java.lang package | java.io package |
| Introduced in Java 7 | Available since Java 5 |
| close() declares Exception | close() declares IOException |
| General resource management | Mainly I/O resource management |

### Q54. Does Closeable extend AutoCloseable?

**Answer:**

Yes. Closeable extends AutoCloseable.

### Q55. Does every AutoCloseable object implement Closeable?

**Answer:**

No. Every Closeable is an AutoCloseable, but not every AutoCloseable is a Closeable.

### Q56. What is the return type of close()?

**Answer:**

`void`.

### Q57. Can we create our own AutoCloseable class?

**Answer:**

Yes. A custom class can implement AutoCloseable and define its own close() method.

### Q58. Which interface does FileReader implement?

**Answer:**

FileReader implements Closeable, making it usable with try-with-resources.

### Q59. What exception can AutoCloseable.close() declare?

**Answer:**

It can declare `Exception`.

### Q60. What exception does Closeable.close() declare?

**Answer:**

It declares `IOException`.

---

# 7. Suppressed Exceptions

### Q61. What are suppressed exceptions?

**Answer:**

Suppressed exceptions are additional exceptions that occur while another exception is already being propagated.

They commonly occur when closing resources in try-with-resources.

### Q62. When does a suppressed exception occur?

**Answer:**

When the try block throws a primary exception and resource closing also throws another exception, the closing exception becomes suppressed.

### Q63. What is getSuppressed()?

**Answer:**

`getSuppressed()` returns an array containing the suppressed exceptions associated with a Throwable.

### Q64. What is the return type of getSuppressed()?

**Answer:**

`Throwable[]`.

### Q65. What happens if both the try block and close() throw exceptions?

**Answer:**

The try block exception remains the primary exception, while the close() exception is added as a suppressed exception.

### Q66. What happens if the try block succeeds but close() throws an exception?

**Answer:**

The close() exception becomes the primary exception because there is no earlier exception to suppress it against.

### Q67. What is the difference between getCause() and getSuppressed()?

**Answer:**

| getCause() | getSuppressed() |
|---|---|
| Returns one cause | Returns an array of suppressed exceptions |
| Used in exception chaining | Used in resource-cleanup exception handling |
| Returns Throwable | Returns Throwable[] |

### Q68. Can multiple suppressed exceptions exist?

**Answer:**

Yes. Multiple resources can throw exceptions while being closed, resulting in multiple suppressed exceptions.

### Q69. Are suppressed exceptions automatically printed by printStackTrace()?

**Answer:**

Yes. The standard stack trace output includes suppressed exception information.

### Q70. Why are suppressed exceptions important?

**Answer:**

They preserve cleanup failures without replacing the original exception, making debugging more reliable.

---

# 8. Stack Trace and Debugging

### Q71. What is a stack trace?

**Answer:**

A stack trace is a report showing the sequence of method calls active when an exception occurred.

### Q72. Why is a stack trace useful?

**Answer:**

It helps developers identify:

- Where the exception occurred.
- Which method caused the problem.
- The sequence of method calls.
- The source file and line number.

### Q73. What is printStackTrace()?

**Answer:**

`printStackTrace()` prints the exception details and complete stack trace.

### Q74. What is getMessage()?

**Answer:**

`getMessage()` returns the exception message as a String.

### Q75. What is toString()?

**Answer:**

`toString()` generally returns the exception class name along with its message.

### Q76. What is getStackTrace()?

**Answer:**

`getStackTrace()` returns an array of StackTraceElement objects representing the stack trace.

### Q77. What is the return type of getStackTrace()?

**Answer:**

`StackTraceElement[]`.

### Q78. What is StackTraceElement?

**Answer:**

StackTraceElement is a class that represents an individual stack frame.

It provides information about:

- Class name
- Method name
- File name
- Line number

### Q79. What is the difference between getStackTrace() and printStackTrace()?

**Answer:**

- `getStackTrace()` returns stack trace data as an array.
- `printStackTrace()` prints the stack trace.

### Q80. What is the difference between getMessage() and toString()?

**Answer:**

- `getMessage()` returns only the exception message.
- `toString()` generally returns the exception class name and message.

---

# 9. UncaughtExceptionHandler

### Q81. What is UncaughtExceptionHandler?

**Answer:**

UncaughtExceptionHandler is an interface used to handle uncaught exceptions in Java threads.

It allows developers to log or report exceptions that were not handled by a matching catch block.

### Q82. When is UncaughtExceptionHandler invoked?

**Answer:**

It is invoked when a thread is about to terminate because of an uncaught exception.

### Q83. What is the method of UncaughtExceptionHandler?

**Answer:**

```java
void uncaughtException(Thread t, Throwable e)
```

### Q84. What are the parameters of uncaughtException()?

**Answer:**

- `Thread t`: The thread where the exception occurred.
- `Throwable e`: The uncaught exception or error.

### Q85. How do you set a handler for a specific thread?

**Answer:**

Using:

```java
thread.setUncaughtExceptionHandler(handler);
```

### Q86. What is the default uncaught exception handler?

**Answer:**

It is a handler that can be configured for threads that do not have their own uncaught exception handler.

It is set using:

```java
Thread.setDefaultUncaughtExceptionHandler(handler);
```

### Q87. Is setDefaultUncaughtExceptionHandler() a static method?

**Answer:**

Yes. It is a static method of the Thread class.

### Q88. Which handler gets priority: thread-level or default?

**Answer:**

The thread-level handler gets priority. If no thread-level handler is set, the default handler is used.

### Q89. Can UncaughtExceptionHandler restart a terminated thread?

**Answer:**

No. It is used for reporting and handling the uncaught exception notification. It does not resume the failed thread.

### Q90. What happens if no custom handler is configured?

**Answer:**

The ThreadGroup's uncaught exception handling mechanism is used, and the default behavior generally reports the exception to the standard error stream.

---

# 10. Exception Handling in Method Overriding and Constructors

### Q91. What is the rule for checked exceptions in method overriding?

**Answer:**

An overriding method cannot declare a broader checked exception than the overridden parent method.

### Q92. Can a child method declare the same checked exception as the parent method?

**Answer:**

Yes.

### Q93. Can a child method declare a narrower checked exception?

**Answer:**

Yes. A narrower checked exception is allowed.

### Q94. Can a child method declare a broader checked exception?

**Answer:**

No. It causes a compile-time error.

### Q95. Can a child method declare no checked exception when the parent method declares one?

**Answer:**

Yes. The child method is allowed to declare no checked exception.

### Q96. Can an overriding method declare an unchecked exception?

**Answer:**

Yes. The checked exception restriction does not apply to unchecked exceptions.

### Q97. Can constructors be overridden?

**Answer:**

No. Constructors are not inherited and cannot be overridden.

### Q98. Can constructors be overloaded?

**Answer:**

Yes. A class can have multiple constructors with different parameter lists.

### Q99. Can a constructor declare a checked exception?

**Answer:**

Yes. A constructor can declare checked exceptions using `throws`.

### Q100. What happens if a parent constructor declares a checked exception?

**Answer:**

A child constructor invoking the parent constructor must either handle that exception or declare it using `throws`.

### Q101. Why must super() be the first constructor invocation statement?

**Answer:**

Java requires a constructor to invoke another constructor using `this()` or `super()` before executing its other constructor-body statements.

### Q102. Can we place super() inside a try-catch block in a constructor?

**Answer:**

No. The explicit constructor invocation cannot be placed inside a try-catch block in the constructor body.

### Q103. What happens if a constructor throws an exception?

**Answer:**

Object creation fails, and the object is not successfully constructed.

### Q104. Can a parent constructor throw an unchecked exception?

**Answer:**

Yes. Constructors can throw both checked and unchecked exceptions.

### Q105. What is the most important checked exception rule in overriding?

**Answer:**

An overriding method can declare the same or a narrower checked exception, or no checked exception, but cannot declare a broader checked exception.

---

# Final Interview Revision Checklist

## Topic 1: throw vs throws
- [ ] Difference between throw and throws
- [ ] Multiple exceptions using throws
- [ ] Checked and unchecked exception declarations

## Topic 2: Exception Propagation
- [ ] Exception propagation mechanism
- [ ] Checked vs unchecked propagation
- [ ] Propagation through constructors and methods

## Topic 3: Custom Exceptions
- [ ] Custom checked exception
- [ ] Custom unchecked exception
- [ ] Role of super(message)

## Topic 4: Exception Chaining
- [ ] Exception chaining
- [ ] Exception wrapping
- [ ] getCause() and initCause()

## Topic 5: try-with-resources
- [ ] Automatic resource closing
- [ ] Multiple resources
- [ ] Reverse closing order
- [ ] Java 9 improvement

## Topic 6: AutoCloseable vs Closeable
- [ ] Package differences
- [ ] close() method
- [ ] Interface relationship

## Topic 7: Suppressed Exceptions
- [ ] Primary and suppressed exceptions
- [ ] getSuppressed()
- [ ] getCause() vs getSuppressed()

## Topic 8: Stack Trace and Debugging
- [ ] printStackTrace()
- [ ] getMessage()
- [ ] toString()
- [ ] getStackTrace()
- [ ] StackTraceElement

## Topic 9: UncaughtExceptionHandler
- [ ] Thread-level handler
- [ ] Default handler
- [ ] uncaughtException()
- [ ] Handler priority

## Topic 10: Overriding and Constructors
- [ ] Checked exception restrictions
- [ ] Narrower and broader exceptions
- [ ] Constructor exception handling
- [ ] Constructor overriding vs overloading

---

# Conclusion

This document covers 105 interview questions from the 10 advanced topics of Java Exception Handling.

These questions are designed to strengthen:

- Java fundamentals
- Advanced exception handling
- Technical interview preparation
- Debugging knowledge
- Backend development concepts