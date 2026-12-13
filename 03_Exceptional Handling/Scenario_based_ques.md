# Day 1 – Scenario-Based Coding Questions
## Java Exception Handling

**Total Questions:** 10  
**Difficulty:** Easy to Medium  
**Focus:** Real-world scenarios + Java coding

---

# Question 1: ATM Withdrawal System

## Scenario
An ATM allows users to withdraw money from their bank account.

If the withdrawal amount is greater than the available balance, the program must generate an exception.

## Requirements
1. Create a custom exception named `InsufficientBalanceException`.
2. Create a bank account with an initial balance.
3. Accept a withdrawal amount.
4. Throw the custom exception if the amount exceeds the balance.
5. Handle the exception using try-catch.

---

# Question 2: Student Marks Validation

## Scenario
A student management system accepts marks between 0 and 100.

If the user enters marks outside this range, the program must generate an exception.

## Requirements
1. Create a custom unchecked exception named `InvalidMarksException`.
2. Create a method to validate marks.
3. Throw the exception if marks are less than 0 or greater than 100.
4. Handle the exception using try-catch.
5. Print a suitable error message.

---

# Question 3: Login Attempt System

## Scenario
A login system allows users only three incorrect password attempts.

After three failed attempts, the system must stop further login attempts.

## Requirements
1. Store the correct password.
2. Track the number of incorrect attempts.
3. Generate an exception after three failed attempts.
4. Handle the exception.
5. Print an appropriate message.

---

# Question 4: Product Price Calculation

## Scenario
An e-commerce application calculates the price of a product after applying a discount.

The discount percentage must be between 0 and 100.

## Requirements
1. Accept product price and discount percentage.
2. Validate the discount percentage.
3. Generate an exception for an invalid discount.
4. Handle the exception.
5. Calculate and display the final price for valid input.

---

# Question 5: File Upload Validation

## Scenario
A website allows users to upload files.

If the requested file does not exist, the application must handle the error properly.

## Requirements
1. Accept a file path.
2. Attempt to open the file.
3. Handle `FileNotFoundException`.
4. Display a meaningful error message.
5. Ensure the program terminates gracefully.

---

# Question 6: Employee Age Validation

## Scenario
An employee management system requires an employee to be at least 18 years old.

If the entered age is below 18, the application must reject the registration.

## Requirements
1. Create a custom checked exception named `InvalidAgeException`.
2. Create a method to validate age.
3. Use the `throws` keyword where required.
4. Throw the exception for an age below 18.
5. Handle the exception in the calling method.

---

# Question 7: Array-Based Inventory System

## Scenario
An inventory system stores the quantities of five products in an array.

If the application tries to access an invalid product position, it must handle the error.

## Requirements
1. Create an integer array of five elements.
2. Accept an index from the user.
3. Access the array element.
4. Handle `ArrayIndexOutOfBoundsException`.
5. Print a meaningful error message.

---

# Question 8: Payment Processing

## Scenario
An online payment application processes a transaction.

If an unexpected exception occurs during payment processing, the application must ensure that a transaction completion message is displayed.

## Requirements
1. Create a payment processing method.
2. Use try-catch-finally.
3. Simulate an exception during payment.
4. Handle the exception.
5. Display a transaction cleanup message using finally.

---

# Question 9: Multiple File Processing

## Scenario
An application processes multiple files.

If an exception occurs while processing one file, the application should still attempt to process the remaining files.

## Requirements
1. Create a method to process a file.
2. Process multiple file paths using a loop.
3. Handle exceptions separately for each file.
4. Do not terminate the entire loop when one file fails.
5. Display the processing status of every file.

---

# Question 10: Database Connection Simulation

## Scenario
An application opens a database connection and performs an operation.

The connection must be closed even if an exception occurs during the operation.

## Requirements
1. Create a resource class implementing `AutoCloseable`.
2. Open the resource using try-with-resources.
3. Simulate an exception during the operation.
4. Handle the exception.
5. Verify that the resource is closed automatically.

---

## Advanced Practical Scenarios

This document contains 20 scenario-based questions covering all 10 advanced topics of Java Exception Handling.

---

# Section 1: throw vs throws

## Question 1: Manually Throwing an Exception

A banking application allows users to withdraw money. If the withdrawal amount is greater than the available balance, the application must throw an exception manually.

**Question:** Which keyword should be used to explicitly throw the exception?

**Answer:** `throw`

**Explanation:** The `throw` keyword is used to explicitly throw an exception object.

---

## Question 2: Declaring Multiple Exceptions

A method performs file operations and database operations. It may propagate both IOException and SQLException.

**Question:** Which keyword should be used to declare both exceptions in the method signature?

**Answer:** `throws`

**Example:**

```java
void processData() throws IOException, SQLException {
}
```

**Explanation:** The `throws` keyword can declare multiple exception types separated by commas.

---

# Section 2: Advanced Exception Propagation

## Question 3: Exception Passing Through Multiple Methods

A method named `method3()` throws ArithmeticException. It is called by `method2()`, which is called by `method1()`. Finally, `main()` calls `method1()` and contains a matching catch block.

**Question:** Where will the exception be handled?

**Answer:** In the catch block inside `main()`.

**Explanation:** The exception propagates through the call stack until a matching catch block is found.

---

## Question 4: Unhandled Checked Exception

A method declares `throws IOException`. Another method calls it without using try-catch or declaring IOException.

**Question:** What happens?

**Answer:** Compile-time error.

**Explanation:** Checked exceptions must be caught or declared by the calling method.

---

# Section 3: Custom Checked and Unchecked Exceptions

## Question 5: Invalid Age in Registration

A registration system must reject users below 18 years of age. The development team wants to create a custom checked exception named `InvalidAgeException`.

**Question:** Which class should InvalidAgeException extend?

**Answer:** `Exception`

**Explanation:** A custom checked exception is created by extending the Exception class.

---

## Question 6: Invalid Account Balance

A banking application must throw a custom unchecked exception when an invalid account balance is detected.

**Question:** Which class should the custom exception extend?

**Answer:** `RuntimeException`

**Explanation:** RuntimeException is the parent class for unchecked exceptions.

---

# Section 4: Exception Chaining and Wrapping

## Question 7: Preserving Original Exception

An application receives a NumberFormatException while converting user input into an integer. The developer wants to throw an IllegalArgumentException while preserving the original exception.

**Question:** How should the original exception be preserved?

**Answer:** Pass the original exception as the cause to the new exception constructor.

**Example:**

```java
catch (NumberFormatException e) {
    throw new IllegalArgumentException("Invalid input", e);
}
```

**Explanation:** This is called exception wrapping or exception chaining.

---

## Question 8: Retrieving the Original Cause

A service layer throws a custom exception that wraps an SQLException.

**Question:** Which method should be called to retrieve the original SQLException?

**Answer:** `getCause()`

**Explanation:** The getCause() method returns the original cause of an exception.

---

# Section 5: try-with-resources

## Question 9: File Resource Not Closing

A developer opens a FileReader but forgets to close it manually. Repeated file operations may cause resource leaks.

**Question:** Which Java feature should be used to automatically close the FileReader?

**Answer:** try-with-resources.

**Explanation:** Try-with-resources automatically closes resources that implement AutoCloseable.

---

## Question 10: Multiple Resources

An application opens a FileReader and a BufferedReader in the same try-with-resources statement.

**Question:** In which order will the resources close?

**Answer:** In reverse order of declaration.

**Explanation:** Resources follow the Last In, First Out (LIFO) closing order.

---

# Section 6: AutoCloseable vs Closeable

## Question 11: Custom Resource Management

A developer creates a custom database-like resource class and wants it to work with try-with-resources.

**Question:** Which interface should the class implement?

**Answer:** `AutoCloseable`

**Explanation:** AutoCloseable allows a class to define its own resource-closing behavior through the close() method.

---

## Question 12: FileReader Interface

A developer uses FileReader inside try-with-resources.

**Question:** Which interface makes FileReader eligible for automatic closing?

**Answer:** `Closeable`

**Explanation:** FileReader implements Closeable, and Closeable extends AutoCloseable.

---

# Section 7: Suppressed Exceptions

## Question 13: Exception During Resource Closing

A try-with-resources block throws IOException. During automatic resource closing, the close() method also throws another exception.

**Question:** Which exception becomes the primary exception?

**Answer:** The IOException thrown inside the try block.

**Explanation:** The exception from resource closing is added as a suppressed exception.

---

## Question 14: Finding Suppressed Exceptions

A developer wants to inspect all exceptions that occurred during resource closing.

**Question:** Which method should be used?

**Answer:** `getSuppressed()`

**Explanation:** It returns an array of suppressed exceptions of type Throwable[].

---

# Section 8: Stack Trace and Debugging

## Question 15: Finding the Exact Error Location

An application crashes because of an ArithmeticException. A developer wants to identify the class, method, and line number where the exception occurred.

**Question:** Which method can provide stack trace elements programmatically?

**Answer:** `getStackTrace()`

**Explanation:** It returns an array of StackTraceElement objects containing stack frame details.

---

## Question 16: Printing Complete Exception Details

A developer catches an exception but wants to print the exception type, message, and complete stack trace for debugging.

**Question:** Which method should be used?

**Answer:** `printStackTrace()`

**Explanation:** It prints exception details and the stack trace.

---

# Section 9: UncaughtExceptionHandler

## Question 17: Unhandled Exception in a Thread

A background thread throws an ArithmeticException. There is no matching catch block inside that thread.

The application wants to log the exception and the thread name.

**Question:** Which mechanism should be used?

**Answer:** `UncaughtExceptionHandler`

**Explanation:** It receives the thread and uncaught exception, allowing the application to report the failure.

---

## Question 18: Global Uncaught Exception Reporting

An application has multiple worker threads. The developer wants to configure a default handler for threads that do not have their own handler.

**Question:** Which method should be used?

**Answer:** `Thread.setDefaultUncaughtExceptionHandler()`

**Explanation:** It sets the default uncaught exception handler for threads without a specific handler.

---

# Section 10: Exception Handling in Method Overriding and Constructors

## Question 19: Broader Checked Exception in Overriding

A parent method declares:

```java
void read() throws IOException
```

The child class overrides it and declares:

```java
void read() throws Exception
```

**Question:** Will the code compile?

**Answer:** No. Compile-time error.

**Explanation:** An overriding method cannot declare a broader checked exception than the parent method.

---

## Question 20: Parent Constructor Throws Exception

A parent constructor declares:

```java
Parent() throws IOException
```

A child class extends Parent and calls its constructor using `super()`.

**Question:** What must the child constructor do?

**Answer:** It must either handle IOException or declare it using throws.

**Explanation:** Checked exceptions from the parent constructor must be handled or declared by the child constructor.

---

# Final Revision Checklist

- [ ] Q1–Q2: throw vs throws
- [ ] Q3–Q4: Exception Propagation
- [ ] Q5–Q6: Custom Exceptions
- [ ] Q7–Q8: Exception Chaining
- [ ] Q9–Q10: try-with-resources
- [ ] Q11–Q12: AutoCloseable vs Closeable
- [ ] Q13–Q14: Suppressed Exceptions
- [ ] Q15–Q16: Stack Trace and Debugging
- [ ] Q17–Q18: UncaughtExceptionHandler
- [ ] Q19–Q20: Overriding and Constructors

---

# Conclusion

These 20 scenarios cover practical applications of advanced Java Exception Handling concepts.

Practice identifying:
- The correct exception mechanism.
- The correct Java keyword or method.
- Compile-time versus runtime behavior.
- Resource management rules.
- Exception propagation and debugging behavior.