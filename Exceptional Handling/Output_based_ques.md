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

## Concepts Covered
- Nested try-catch-finally
- Exception propagation
- Matching and non-matching catch blocks
- Inner finally execution
- Outer catch execution
- Outer finally execution

---

# Important Concepts to Remember

| Concept | Description |
|---|---|
| try | Contains code that may generate an exception. |
| catch | Handles a matching exception. |
| finally | Executes during normal and exceptional completion, barring abnormal JVM termination. |
| throw | Explicitly throws an exception. |
| throws | Declares exceptions that a method may propagate. |
| Exception Propagation | Transfers an exception to the calling method when not handled locally. |
| Multiple Catch | Uses multiple catch blocks for different exception types. |
| Nested Try | Places one try block inside another try block. |

---

# Practice Instructions

1. Read the problem statement carefully.
2. Dry-run the code step by step.
3. Identify the exception type.
4. Track the execution order of try, catch, and finally.
5. Write the expected output before running the program.
6. Execute the program in VS Code and verify your answer.

---

# Important Notes

- After an exception occurs inside try, the remaining statements in that try block are skipped.
- Only a matching catch block handles an exception.
- Finally normally executes whether an exception occurs or not.
- An exception inside a catch block needs its own handling or propagates to the caller.
- A return statement in finally can override a pending return value. Avoid this practice in production code.
- Runtime exception stack traces and line numbers depend on the execution environment.