# Java Exception Handling – Output-Based Questions

## Instructions
Predict the output of each Java program before running it.

---

# Question 1: Basic try-catch

## Problem Statement
Predict the output when an ArithmeticException occurs inside a try block.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

            System.out.println("B");
        } catch (ArithmeticException e) {
            System.out.println("C");
        }

        System.out.println("D");
    }
}
```

## Expected Output
```text
A
C
D
```

## Concepts Covered
- try block
- catch block
- ArithmeticException
- Exception handling flow

---

# Question 2: Multiple Catch Blocks

## Problem Statement
Predict the output when multiple catch blocks are used.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

            System.out.println("B");
        } catch (NullPointerException e) {
            System.out.println("Null Exception");
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }

        System.out.println("Completed");
    }
}
```

## Expected Output
```text
A
Arithmetic Exception
Completed
```

## Concepts Covered
- Multiple catch blocks
- Matching catch block
- ArithmeticException
- Catch block execution

---

# Question 3: ArrayIndexOutOfBoundsException

## Problem Statement
Predict the output when an invalid array index is accessed.

## Code
```java
public class Main {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30};

        try {
            System.out.println(nums[1]);
            System.out.println(nums[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception");
        }

        System.out.println("Done");
    }
}
```

## Expected Output
```text
20
Array Exception
Done
```

## Concepts Covered
- Arrays
- Array indexing
- ArrayIndexOutOfBoundsException
- Exception handling

---

# Question 4: Normal Execution Without Exception

## Problem Statement
Predict the output when no exception occurs inside the try block.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Try Start");

            int result = 10 / 2;

            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception");
        }

        System.out.println("End");
    }
}
```

## Expected Output
```text
Try Start
Result: 5
End
```

## Concepts Covered
- Normal execution
- try block
- Skipping catch block
- Valid division

---

# Question 5: Statements After an Exception

## Problem Statement
Predict which statements execute after an exception occurs inside try.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

            System.out.println("B");
        } catch (ArithmeticException e) {
            System.out.println("C");
        }

        System.out.println("D");
    }
}
```

## Expected Output
```text
A
C
D
```

## Concepts Covered
- Exception occurrence
- Skipping remaining try statements
- Catch block execution
- Program continuation

---

# Question 6: Finally Block Execution

## Problem Statement
Predict the output when an exception is handled and a finally block is present.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

        } catch (ArithmeticException e) {
            System.out.println("B");
        } finally {
            System.out.println("C");
        }

        System.out.println("D");
    }
}
```

## Expected Output
```text
A
B
C
D
```

## Concepts Covered
- try-catch-finally
- Finally block execution
- Exception handling flow

---

# Question 7: Finally Without an Exception

## Problem Statement
Predict the output when no exception occurs but a finally block is present.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Try");
        } catch (ArithmeticException e) {
            System.out.println("Catch");
        } finally {
            System.out.println("Finally");
        }

        System.out.println("End");
    }
}
```

## Expected Output
```text
Try
Finally
End
```

## Concepts Covered
- Finally block
- Normal execution
- Skipping catch block
- Finally execution without exception

---

# Question 8: Return Statement Inside Try Block

## Problem Statement
Predict the output when a return statement is executed inside try.

## Code
```java
public class Main {
    static void display() {
        try {
            System.out.println("A");
            return;
        } finally {
            System.out.println("C");
        }
    }

    public static void main(String[] args) {
        display();
        System.out.println("B");
    }
}
```

## Expected Output
```text
A
C
B
```

## Concepts Covered
- Return statement
- Finally block execution
- Method termination
- Execution flow

---

# Question 9: Unhandled Exception With Finally

## Problem Statement
Predict the output when an exception occurs without a matching catch block.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

        } finally {
            System.out.println("B");
        }

        System.out.println("C");
    }
}
```

## Expected Output
```text
A
B
```

Runtime Exception: ArithmeticException is propagated. Statement C is not executed.

## Concepts Covered
- Unhandled exception
- Finally block execution
- Exception propagation
- Program termination

---

# Question 10: Nested Try-Catch

## Problem Statement
Predict the output when a try-catch block is nested inside another try block.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            try {
                System.out.println("B");

                int denominator = 0;
                int result = 10 / denominator;

            } catch (ArithmeticException e) {
                System.out.println("C");
            }

            System.out.println("D");

        } catch (Exception e) {
            System.out.println("E");
        }
    }
}
```

## Expected Output
```text
A
B
C
D
```

## Concepts Covered
- Nested try-catch
- Inner catch block
- Outer catch block
- Exception handling flow

---

# Question 11: Nested Try-Finally

## Problem Statement
Predict the output when nested try-finally blocks are used.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Start");

            try {
                System.out.println("Middle");
            } finally {
                System.out.println("Finally");
            }

        } finally {
            System.out.println("End");
        }
    }
}
```

## Expected Output
```text
Start
Middle
Finally
End
```

## Concepts Covered
- Nested try-finally
- Finally execution order
- Inner finally block
- Outer finally block

---

# Question 12: Exception Propagation

## Problem Statement
Predict the output when an exception generated inside a method is handled by its calling method.

## Code
```java
public class Main {
    static void calculate() {
        System.out.println("B");

        int denominator = 0;
        int result = 10 / denominator;
    }

    public static void main(String[] args) {
        System.out.println("A");

        try {
            calculate();
        } catch (ArithmeticException e) {
            System.out.println("C");
        }

        System.out.println("D");
    }
}
```

## Expected Output
```text
A
B
C
D
```

## Concepts Covered
- Exception propagation
- Method calling
- Call stack
- Exception handling in calling method

---

# Question 13: Exception Generated Inside Catch Block

## Problem Statement
Predict the output when another exception occurs inside a catch block.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

        } catch (ArithmeticException e) {
            int[] nums = {10, 20};

            System.out.println(nums[5]);

            System.out.println("B");
        }

        System.out.println("C");
    }
}
```

## Expected Output
```text
A
```

Runtime Exception: ArrayIndexOutOfBoundsException is propagated. Statements B and C are not executed.

## Concepts Covered
- Exception inside catch block
- Multiple exceptions
- Exception propagation
- Unhandled exception

---

# Question 14: Return Statement Inside Finally Block

## Problem Statement
Predict the output when a return statement is used inside a finally block.

## Code
```java
public class Main {
    static int calculate() {
        try {
            System.out.println("A");
            return 10;
        } finally {
            System.out.println("B");
            return 20;
        }
    }

    public static void main(String[] args) {
        System.out.println(calculate());
    }
}
```

## Expected Output
```text
A
B
20
```

## Concepts Covered
- Return statement
- Finally block
- Return value overriding
- Method execution

---

# Question 15: Exception With Return Statement

## Problem Statement
Predict the output when an exception occurs inside a try block that also contains a finally block.

## Code
```java
public class Main {
    static void calculate() {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

            return;

        } finally {
            System.out.println("C");
        }
    }

    public static void main(String[] args) {
        calculate();
        System.out.println("D");
    }
}
```

## Expected Output
```text
A
C
```

Runtime Exception: ArithmeticException is propagated. The return statement is not reached, and D is not printed.

## Concepts Covered
- Exception with return
- Finally block execution
- Unhandled exception
- Method termination

---

# Question 16: Exception Handling in Multiple Methods

## Problem Statement
Predict the output when an exception is generated in one method and handled in another method.

## Code
```java
public class Main {
    static void first() {
        System.out.println("A");
        second();
    }

    static void second() {
        System.out.println("B");

        int denominator = 0;
        int result = 10 / denominator;
    }

    public static void main(String[] args) {
        try {
            first();
        } catch (ArithmeticException e) {
            System.out.println("C");
        }

        System.out.println("D");
    }
}
```

## Expected Output
```text
A
B
C
D
```

## Concepts Covered
- Multiple methods
- Exception propagation
- Call stack
- Exception handling in calling method

---

# Question 17: Finally Execution During Exception Propagation

## Problem Statement
Predict the output when an exception propagates through nested try-finally blocks.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            try {
                System.out.println("B");

                int denominator = 0;
                int result = 10 / denominator;

            } finally {
                System.out.println("C");
            }

        } catch (ArithmeticException e) {
            System.out.println("D");
        } finally {
            System.out.println("E");
        }

        System.out.println("F");
    }
}
```

## Expected Output
```text
A
B
C
D
E
F
```

## Concepts Covered
- Nested try-finally
- Exception propagation
- Finally execution order
- Outer catch block

---

# Question 18: Multiple Catch With Finally

## Problem Statement
Predict the output when multiple catch blocks and a finally block are used together.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int denominator = 0;
            int result = 10 / denominator;

            System.out.println("B");

        } catch (NullPointerException e) {
            System.out.println("C");

        } catch (ArithmeticException e) {
            System.out.println("D");

        } finally {
            System.out.println("F");
        }
    }
}
```

## Expected Output
```text
A
D
F
```

## Concepts Covered
- Multiple catch blocks
- Matching exception
- Finally block
- Exception handling flow

---

# Question 19: Unhandled Array Exception

## Problem Statement
Predict the output when an array exception is generated but the available catch block handles a different exception type.

## Code
```java
public class Main {
    public static void main(String[] args) {
        int[] nums = {10, 20};

        try {
            System.out.println("A");
            System.out.println(nums[5]);

        } catch (ArithmeticException e) {
            System.out.println("B");
        }

        System.out.println("C");
    }
}
```

## Expected Output
```text
A
```

Runtime Exception: ArrayIndexOutOfBoundsException is propagated because the catch block handles only ArithmeticException. Statement C is not executed.

## Concepts Covered
- ArrayIndexOutOfBoundsException
- Mismatched catch block
- Unhandled exception
- Exception propagation

---

# Question 20: Nested Try-Catch-Finally

## Problem Statement
Predict the output when nested try-catch-finally blocks are used together.

## Code
```java
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            try {
                System.out.println("B");

                int denominator = 0;
                int result = 10 / denominator;

            } catch (NullPointerException e) {
                System.out.println("C");

            } finally {
                System.out.println("D");
            }

        } catch (ArithmeticException e) {
            System.out.println("E");

        } finally {
            System.out.println("F");
        }
    }
}
```

## Expected Output
```text
A
B
D
E
F
```

# Java Exception Handling – Output-Based Questions with Answers

**Total Questions:** 20  
**Difficulty:** Easy to Advanced

---

# Section 1: Basic Exception Handling

## Question 1: Basic try-catch

```java
public class Main {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }

        System.out.println("Program Ended");
    }
}
```

### Expected Output

```text
Arithmetic Exception
Program Ended
```

### Explanation

- `10 / 0` throws an `ArithmeticException`.
- The remaining statements inside the try block are skipped.
- The matching catch block handles the exception.
- Execution continues after the catch block.

---

## Question 2: Code After Exception

```java
public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Start");

            int result = 10 / 0;

            System.out.println("End");
        }
        catch (ArithmeticException e) {
            System.out.println("Exception Handled");
        }
    }
}
```

### Expected Output

```text
Start
Exception Handled
```

### Explanation

- `"Start"` is printed first.
- Division by zero throws an exception.
- `"End"` is skipped because the exception interrupts normal execution.
- The catch block handles the exception.

---

## Question 3: Multiple Catch Blocks

```java
public class Main {
    public static void main(String[] args) {

        try {
            int[] nums = new int[3];

            System.out.println(nums[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception");
        }
        catch (Exception e) {
            System.out.println("General Exception");
        }
    }
}
```

### Expected Output

```text
Array Exception
```

### Explanation

- The array has indexes from `0` to `2`.
- Accessing index `5` throws `ArrayIndexOutOfBoundsException`.
- The second catch block handles it.
- Only one matching catch block executes.

---

## Question 4: Finally Block

```java
public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Inside Try");
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Inside Catch");
        }
        finally {
            System.out.println("Inside Finally");
        }

        System.out.println("Program Ended");
    }
}
```

### Expected Output

```text
Inside Try
Inside Catch
Inside Finally
Program Ended
```

### Explanation

- The try block starts execution.
- Division by zero throws an exception.
- The catch block handles it.
- The finally block executes after try-catch.
- Execution continues after finally.

---

## Question 5: Return with Finally

```java
public class Main {

    static int test() {

        try {
            return 10;
        }
        finally {
            System.out.println("Finally Executed");
        }
    }

    public static void main(String[] args) {
        System.out.println(test());
    }
}
```

### Expected Output

```text
Finally Executed
10
```

### Explanation

- The try block prepares to return `10`.
- Before the method actually returns, finally executes.
- Finally prints its message.
- The method then returns `10`.
- Main prints the returned value.

---

# Section 2: Intermediate Exception Handling

## Question 6: NullPointerException

```java
public class Main {
    public static void main(String[] args) {

        String str = null;

        try {
            System.out.println(str.length());
        }
        catch (NullPointerException e) {
            System.out.println("Null Value Found");
        }

        System.out.println("Completed");
    }
}
```

### Expected Output

```text
Null Value Found
Completed
```

### Explanation

- `str` contains null.
- Calling `length()` on a null reference throws `NullPointerException`.
- The catch block handles it.
- The program continues normally.

---

## Question 7: Nested Try-Catch

```java
public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Outer Try");

            try {
                int result = 10 / 0;
            }
            catch (ArithmeticException e) {
                System.out.println("Inner Catch");
            }

            System.out.println("Outer Try Continued");
        }
        catch (Exception e) {
            System.out.println("Outer Catch");
        }
    }
}
```

### Expected Output

```text
Outer Try
Inner Catch
Outer Try Continued
```

### Explanation

- The outer try block begins.
- The inner try throws `ArithmeticException`.
- The inner catch handles it.
- Execution returns to the outer try block.
- The outer catch does not execute because the exception was already handled.

---

## Question 8: Exception Propagation

```java
public class Main {

    static void method1() {
        int result = 10 / 0;
    }

    static void method2() {
        method1();
    }

    public static void main(String[] args) {

        try {
            method2();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception Handled in Main");
        }
    }
}
```

### Expected Output

```text
Exception Handled in Main
```

### Explanation

- `method1()` generates an ArithmeticException.
- `method1()` does not handle it.
- The exception propagates to `method2()`.
- `method2()` also does not handle it.
- The exception reaches main.
- The catch block in main handles it.

---

## Question 9: Throw Keyword

```java
public class Main {
    public static void main(String[] args) {

        try {
            throw new ArithmeticException("Invalid Calculation");
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Finished");
    }
}
```

### Expected Output

```text
Invalid Calculation
Finished
```

### Explanation

- `throw` explicitly creates and throws an exception.
- The exception message is `"Invalid Calculation"`.
- `getMessage()` returns that message.
- The catch block handles the exception.

---

## Question 10: Exception in Finally

```java
public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Try Block");
        }
        finally {
            System.out.println("Finally Block");
        }

        System.out.println("End");
    }
}
```

### Expected Output

```text
Try Block
Finally Block
End
```

### Explanation

- The try block executes normally.
- Finally executes whether or not an exception occurs.
- Execution continues after finally.

---

# Section 3: Advanced Exception Handling

## Question 11: Parent and Child Exception

```java
public class Main {
    public static void main(String[] args) {

        try {
            throw new NullPointerException();
        }
        catch (RuntimeException e) {
            System.out.println("Runtime Exception");
        }
        catch (Exception e) {
            System.out.println("General Exception");
        }
    }
}
```

### Expected Output

```text
Runtime Exception
```

### Explanation

- `NullPointerException` is a subclass of `RuntimeException`.
- The first compatible catch block handles it.
- The general Exception catch block is skipped.

---

## Question 12: Catch Block Order

```java
public class Main {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
        }
        catch (Exception e) {
            System.out.println("Exception");
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
    }
}
```

### Expected Result

```text
Compilation Error
```

### Explanation

- `ArithmeticException` is a subclass of `Exception`.
- The first catch block already catches all Exception types, including ArithmeticException.
- The second catch block becomes unreachable.
- Java does not allow a child exception catch block after its parent catch block.

**Rule:** Always write specific catch blocks before general catch blocks.

---

## Question 13: Return in Try and Finally

```java
public class Main {

    static int test() {

        try {
            return 10;
        }
        finally {
            return 20;
        }
    }

    public static void main(String[] args) {
        System.out.println(test());
    }
}
```

### Expected Output

```text
20
```

### Explanation

- The try block prepares to return `10`.
- The finally block executes before the method returns.
- Finally also contains a return statement.
- Its return value overrides the pending return from try.

**Important:** Returning from finally is bad practice because it can hide exceptions and overwrite earlier return values.

---

## Question 14: ClassCastException

```java
public class Main {
    public static void main(String[] args) {

        try {
            Object obj = "Java";

            Integer num = (Integer) obj;

            System.out.println(num);
        }
        catch (ClassCastException e) {
            System.out.println("Invalid Type Casting");
        }
    }
}
```

### Expected Output

```text
Invalid Type Casting
```

### Explanation

- `obj` refers to a String object.
- The program attempts to cast it into Integer.
- This invalid cast throws `ClassCastException`.
- The catch block handles it.

---

## Question 15: Exception in Method

```java
public class Main {

    static void display() {
        try {
            int[] nums = {10, 20, 30};

            System.out.println(nums[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Index");
        }
        finally {
            System.out.println("Display Completed");
        }
    }

    public static void main(String[] args) {
        display();
        System.out.println("Main Completed");
    }
}
```

### Expected Output

```text
Invalid Index
Display Completed
Main Completed
```

### Explanation

- The array contains three elements.
- Index `5` is invalid.
- The catch block handles the exception.
- Finally executes.
- Control returns to main.
- The final statement executes.

---

# Section 4: Tricky Output Questions

## Question 16: Finally with Exception

```java
public class Main {
    public static void main(String[] args) {

        try {
            throw new ArithmeticException();
        }
        catch (ArithmeticException e) {
            System.out.println("Caught");
            return;
        }
        finally {
            System.out.println("Finally");
        }
    }
}
```

### Expected Output

```text
Caught
Finally
```

### Explanation

- The exception is thrown.
- The catch block handles it.
- The return statement starts method termination.
- Before the method exits, finally executes.
- Finally prints its message.

---

## Question 17: Unreachable Code

```java
public class Main {
    public static void main(String[] args) {

        try {
            throw new RuntimeException();
            // System.out.println("After Throw");
        }
        catch (RuntimeException e) {
            System.out.println("Handled");
        }
    }
}
```

### Expected Result

```text
Handled
```

### Explanation

- The RuntimeException is explicitly thrown.
- The catch block handles it.
- The program prints `"Handled"`.

**If the commented statement is uncommented:**

```java
throw new RuntimeException();
System.out.println("After Throw");
```

The program produces a compilation error because the print statement is unreachable.

---

## Question 18: Multiple Exceptions

```java
public class Main {
    public static void main(String[] args) {

        try {
            String str = null;
            System.out.println(str.length());

            int result = 10 / 0;
        }
        catch (NullPointerException e) {
            System.out.println("Null Pointer");
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic");
        }
    }
}
```

### Expected Output

```text
Null Pointer
```

### Explanation

- `str.length()` executes first.
- Since str is null, it throws NullPointerException.
- The remaining statements in the try block are skipped.
- Therefore, division by zero is never executed.
- The NullPointerException catch block handles the error.

---

## Question 19: Try-Catch-Finally with Return

```java
public class Main {

    static String test() {

        try {
            return "Try";
        }
        catch (Exception e) {
            return "Catch";
        }
        finally {
            System.out.println("Finally");
        }
    }

    public static void main(String[] args) {
        System.out.println(test());
    }
}
```

### Expected Output

```text
Finally
Try
```

### Explanation

- The try block prepares to return `"Try"`.
- No exception occurs, so catch is skipped.
- Finally executes before the method returns.
- The method returns `"Try"`.
- Main prints the returned value.

---

## Question 20: Try-with-Resources

```java
class MyResource implements AutoCloseable {

    public void use() {
        System.out.println("Resource Used");
    }

    public void close() {
        System.out.println("Resource Closed");
    }
}

public class Main {
    public static void main(String[] args) {

        try (MyResource resource = new MyResource()) {
            resource.use();

            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Exception Handled");
        }

        System.out.println("Program Ended");
    }
}
```

### Expected Output

```text
Resource Used
Resource Closed
Exception Handled
Program Ended
```

### Explanation

- The resource is created.
- `use()` prints `"Resource Used"`.
- Division by zero throws ArithmeticException.
- Before entering catch, Java automatically calls `close()`.
- The catch block handles ArithmeticException.
- The program continues after try-catch.

---

# Important Concepts to Remember

1. Code after an exception inside try is skipped.
2. Only the first matching catch block executes.
3. Specific catch blocks must come before general catch blocks.
4. Finally normally executes whether an exception occurs or not.
5. Finally executes before a pending return from try or catch.
6. A return statement in finally can override an earlier return.
7. Unhandled exceptions propagate up the call stack.
8. `throw` explicitly throws an exception.
9. `try-with-resources` automatically closes AutoCloseable resources.
10. Unreachable code causes a compilation error.

---

# End of Output-Based Questions