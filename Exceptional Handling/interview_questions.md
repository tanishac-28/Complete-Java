# Exception Handling in Java — Interview Questions

## Section 1: Exception Fundamentals

### Q1. What is an exception in Java?
An exception is an unwanted event that occurs during program execution and disrupts the normal flow of instructions.

### Q2. What is exception handling?
Exception handling is a mechanism used to detect and handle runtime problems so that a program can continue executing when recovery is possible.

### Q3. Why is exception handling important?
- Prevents unexpected termination when an exception can be handled.
- Maintains normal program flow.
- Separates error-handling logic from normal logic.
- Improves application reliability.

### Q4. What is the difference between an exception and an error?
An Exception generally represents a condition an application may handle, whereas an Error represents a serious JVM or system-level problem that applications generally should not attempt to recover from.

### Q5. What is the root class of Java's exception hierarchy?
`Throwable` is the root class of Java's exception and error hierarchy.

### Q6. What are the main subclasses of Throwable?
- Error
- Exception

### Q7. What happens when an exception is not handled?
The exception propagates through the call stack. If no matching handler is found, the thread terminates.

---

## Section 2: Checked and Unchecked Exceptions

### Q8. What are checked exceptions?
Checked exceptions are checked by the compiler. They must be caught or declared using `throws`.

Examples:
- IOException
- SQLException
- FileNotFoundException
- ClassNotFoundException

### Q9. What are unchecked exceptions?
Unchecked exceptions are not subject to the compiler's catch-or-declare requirement. They are subclasses of RuntimeException.

Examples:
- NullPointerException
- ArithmeticException
- NumberFormatException
- ClassCastException

### Q10. What is the difference between checked and unchecked exceptions?

| Checked | Unchecked |
|---|---|
| Compiler enforces handling | Compiler does not enforce handling |
| Must be caught or declared | Catching or declaring is optional |
| Exception subclasses excluding RuntimeException and its subclasses | RuntimeException and its subclasses |

### Q11. Is NullPointerException checked or unchecked?
It is unchecked because it extends RuntimeException.

### Q12. Is IOException checked or unchecked?
IOException is a checked exception.

### Q13. Are Errors checked exceptions?
No. Error is a separate branch under Throwable.

---

## Section 3: Common Runtime Exceptions

### Q14. What causes NullPointerException?
It occurs when code attempts to use a null reference in a way that requires an actual object.

### Q15. What causes ArithmeticException?
It can occur during illegal integer arithmetic, such as integer division by zero.

### Q16. What causes NumberFormatException?
It occurs when a string cannot be converted into the requested numeric representation.

### Q17. What causes ArrayIndexOutOfBoundsException?
It occurs when an array is accessed using an invalid index.

### Q18. What causes ClassCastException?
It occurs when an object is cast to an incompatible type at runtime.

### Q19. What is the difference between ArrayIndexOutOfBoundsException and IndexOutOfBoundsException?
ArrayIndexOutOfBoundsException is specific to arrays. IndexOutOfBoundsException is a broader superclass used by several indexed data structures.

---

## Section 4: try-catch

### Q20. What is the purpose of the try block?
It contains code that may throw an exception.

### Q21. What is the purpose of the catch block?
It handles an exception whose type matches the catch parameter.

### Q22. Can we write multiple catch blocks?
Yes. A single try block can have multiple catch blocks to handle different exception types.

### Q23. Can we write a try block without catch?
Yes, if it is followed by a finally block or if it is a valid try-with-resources statement with an appropriate handler or propagation.

### Q24. What happens to the remaining statements inside try after an exception occurs?
They are skipped, and control moves to a matching catch block or the finally block.

### Q25. Why should specific exceptions be caught before general exceptions?
A superclass catch block would otherwise catch the subclass exception first, making the later subclass catch unreachable.

### Q26. What happens if no catch block matches the exception?
The exception propagates to the caller.

### Q27. What are getMessage(), toString(), and printStackTrace()?
- getMessage(): Returns the exception message.
- toString(): Returns the exception class name and message.
- printStackTrace(): Prints exception details and stack trace.

---

## Section 5: Nested try-catch and Multi-catch

### Q28. What is nested try-catch?
A try-catch structure placed inside another try or catch block is called nested try-catch.

### Q29. Why do we use nested try-catch?
It allows separate exception handling for different sections of code.

### Q30. What is multi-catch?
Multi-catch allows multiple unrelated exception types to be handled in one catch block using the | operator.

### Q31. In which Java version was multi-catch introduced?
Java 7.

### Q32. Can we write catch(Exception | ArithmeticException e)?
No. ArithmeticException is a subclass of Exception, so the alternatives are related by inheritance.

### Q33. Can the exception variable in multi-catch be reassigned?
No. A multi-catch parameter is implicitly final.

---

## Section 6: finally Block

### Q34. What is the purpose of finally?
The finally block is normally used for cleanup operations after try-catch processing.

### Q35. Does finally execute when an exception occurs?
Normally, yes, before control leaves the try-catch structure.

### Q36. Does finally execute when an exception is not handled?
Normally, yes. It executes before the exception propagates to the caller.

### Q37. Can we write try-finally without catch?
Yes.

### Q38. Can finally fail to execute?
Yes. For example, if the JVM terminates abruptly through System.exit(), crashes, or the process is forcibly terminated.

### Q39. What happens if we return from finally?
A return inside finally can override a return from try or catch and can suppress a pending exception. Avoid this practice.

### Q40. What is the difference between final, finally, and finalize()?

| Keyword / Method | Purpose |
|---|---|
| final | Restricts reassignment, overriding, or inheritance depending on usage |
| finally | Cleanup block in exception handling |
| finalize() | Legacy garbage-collection-related method, deprecated for removal |

---

## Section 7: throw and throws

### Q41. What is the throw keyword?
throw explicitly throws an exception object.

### Q42. What is the throws keyword?
throws declares exception types that a method may pass to its caller.

### Q43. What is the difference between throw and throws?

| throw | throws |
|---|---|
| Throws an exception object | Declares possible exceptions |
| Used inside method or block | Used in method declaration |
| Followed by an object | Followed by exception class names |
| One exception per statement | Can declare multiple exception types |

### Q44. Can throw be used with unchecked exceptions?
Yes. Unchecked exceptions can be explicitly thrown.

### Q45. Is throws mandatory for unchecked exceptions?
No. The compiler does not require unchecked exceptions to be declared.

### Q46. Is throws mandatory for checked exceptions?
A checked exception must be caught or declared when it can escape the method.

### Q47. Can throw and throws be used together?
Yes. A method can declare an exception using throws and explicitly throw it using throw.

---

## Section 8: Exception Propagation

### Q48. What is exception propagation?
Exception propagation is the process of an exception moving up the method call stack until a matching handler is found.

### Q49. In which direction does exception propagation occur?
It moves upward through the call stack, from the method where the exception occurs toward its callers.

### Q50. Can a calling method handle an exception thrown by another method?
Yes. A caller can handle an exception if it has a matching catch block.

### Q51. Does every method need a catch block?
No. A method can allow an exception to propagate. Checked exceptions must still be caught or declared.

### Q52. What happens if an exception remains uncaught?
The thread terminates after its uncaught-exception handler is invoked.

---

## Section 9: Custom Exceptions

### Q53. What is a custom exception?
A custom exception is a user-defined exception class created to represent application-specific failure conditions.

### Q54. How do we create a checked custom exception?
Extend the Exception class.

### Q55. How do we create an unchecked custom exception?
Extend RuntimeException.

### Q56. Why do we create custom exceptions?
To represent meaningful application-specific problems and provide clearer error handling.

### Q57. What is the difference between checked and unchecked custom exceptions?
A checked custom exception extends Exception, while an unchecked custom exception extends RuntimeException.

---

## Section 10: Exception Chaining

### Q58. What is exception chaining?
Exception chaining associates an exception with its original cause so that the underlying failure is preserved.

### Q59. Why is exception chaining useful?
It preserves debugging information while allowing a higher application layer to expose a more meaningful exception.

### Q60. Which method retrieves the original cause?
getCause().

---

## Section 11: Try-with-resources

### Q61. What is try-with-resources?
It is a Java construct that automatically closes declared resources when the try block completes.

### Q62. In which Java version was try-with-resources introduced?
Java 7.

### Q63. What is the main advantage of try-with-resources?
It reduces resource leaks and eliminates much manual cleanup code.

### Q64. Which interface must a resource implement?
AutoCloseable, directly or indirectly.

### Q65. When are resources closed?
They are closed automatically when control exits the try-with-resources statement, including when an exception occurs.

### Q66. Can try-with-resources have catch and finally blocks?
Yes. They are allowed after the resource declaration and try body.

---

## Section 12: AutoCloseable and Closeable

### Q67. What is AutoCloseable?
AutoCloseable is an interface that defines the close() method for resources that need automatic cleanup.

### Q68. What is Closeable?
Closeable is an interface in java.io that extends AutoCloseable and is designed for I/O resources.

### Q69. What is the difference between AutoCloseable and Closeable?

| AutoCloseable | Closeable |
|---|---|
| Introduced in Java 7 | Available since Java 5 |
| close() may throw Exception | close() declares IOException |
| General resource cleanup | Primarily I/O resources |
| Parent interface | Extends AutoCloseable |

---

## Section 13: Suppressed Exceptions

### Q70. What is a suppressed exception?
A suppressed exception is an additional exception that occurs while another exception is already being propagated.

### Q71. When do suppressed exceptions commonly occur?
They commonly occur when a resource's close() method throws an exception during try-with-resources processing.

### Q72. Which method retrieves suppressed exceptions?
getSuppressed().

### Q73. What is the primary exception?
It is the main exception thrown from the try block in the common try-with-resources suppression scenario.

---

## Section 14: Stack Trace and Debugging

### Q74. What is a stack trace?
A stack trace shows the exception details and the sequence of method calls leading to the exception.

### Q75. What information does a stack trace provide?
- Exception type
- Exception message
- Class name
- Method name
- Source file
- Line number
- Method call sequence

### Q76. Why is printStackTrace() useful?
It prints exception details and stack trace information, helping developers identify the source of a failure.

---

## Section 15: Uncaught Exception Handler

### Q77. What is an uncaught exception handler?
It is a handler invoked when a thread is about to terminate due to an uncaught exception.

### Q78. Which interface supports uncaught exception handling?
Thread.UncaughtExceptionHandler.

### Q79. What is the purpose of setDefaultUncaughtExceptionHandler()?
It sets a default uncaught exception handler for threads that do not have their own handler.

---

## Section 16: Exception Handling in Method Overriding

### Q80. Can an overriding method throw a broader checked exception?
No. It cannot declare a broader checked exception than the overridden method.

### Q81. Can an overriding method throw a narrower checked exception?
Yes.

### Q82. Can an overriding method throw unchecked exceptions?
Yes. Unchecked exceptions are not restricted by the checked-exception overriding rules.

### Q83. Why are checked exceptions restricted in method overriding?
To preserve the contract of the parent method so callers do not unexpectedly need to handle broader checked exceptions.

---

## Section 17: Exception Handling in Constructors

### Q84. Can constructors throw exceptions?
Yes. Constructors can throw checked and unchecked exceptions.

### Q85. Can constructors declare throws?
Yes. A constructor can declare exceptions using throws.

### Q86. Can constructors use try-catch?
Yes. A constructor can handle exceptions internally using try-catch.

---

## Section 18: Exception Handling in Threads

### Q87. Do exceptions in one thread normally propagate to the thread that started it?
No. An exception in a thread does not normally propagate to its creator thread.

### Q88. How can we handle uncaught exceptions in a thread?
Using Thread.UncaughtExceptionHandler.

### Q89. What happens when an exception is not caught inside a thread?
That thread terminates, and its uncaught exception handler is invoked.

---

## Section 19: CompletableFuture Exception Handling

### Q90. What is exceptionally()?
It handles exceptional completion and can provide a fallback result.

### Q91. What is handle()?
It processes either the successful result or the exception and can transform the outcome.

### Q92. What is whenComplete()?
It observes the result or exception when the future completes, normally without changing the result itself.

### Q93. What is the difference between exceptionally(), handle(), and whenComplete()?

| Method | Purpose |
|---|---|
| exceptionally() | Handles failure and can recover |
| handle() | Processes both success and failure |
| whenComplete() | Observes success or failure |

---

## Section 20: Best Practices

### Q94. Why should we avoid empty catch blocks?
They silently hide failures and make debugging difficult.

### Q95. Why should we catch specific exceptions?
Specific catches make error handling clearer and prevent unrelated failures from being hidden.

### Q96. Should we catch Error?
Generally no. Errors represent serious JVM or system-level conditions and should not be caught for ordinary application recovery.

### Q97. Should exceptions be used for normal program flow?
No. Use normal conditions for expected outcomes and exceptions for exceptional situations.

### Q98. Why should we preserve the original exception cause?
It retains the underlying failure information and helps debugging.

### Q99. Why should we use try-with-resources?
It ensures resources are closed automatically and reduces resource leaks.

### Q100. What are the best practices for exception handling?
- Catch specific exceptions.
- Avoid empty catch blocks.
- Use meaningful messages.
- Preserve original causes.
- Use try-with-resources.
- Avoid using exceptions for normal flow.
- Log useful diagnostic information.
- Avoid catching Error for routine recovery.

---

# Final Interview Preparation Checklist

- [ ] Exception fundamentals
- [ ] Exception vs Error
- [ ] Checked vs Unchecked Exceptions
- [ ] Common Runtime Exceptions
- [ ] try-catch
- [ ] Nested try-catch
- [ ] Multi-catch
- [ ] finally
- [ ] throw vs throws
- [ ] Exception propagation
- [ ] Custom Exceptions
- [ ] Exception Chaining
- [ ] Try-with-resources
- [ ] AutoCloseable vs Closeable
- [ ] Suppressed Exceptions
- [ ] Stack Trace and Debugging
- [ ] Uncaught Exception Handler
- [ ] Exception in Method Overriding
- [ ] Exception in Constructors
- [ ] Exception Handling in Threads
- [ ] CompletableFuture Exception Handling
- [ ] Exception Handling Best Practices
