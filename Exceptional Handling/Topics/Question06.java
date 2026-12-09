package Topics;

// Topic: finally Block Execution

// Question 6:
// Write a Java program to demonstrate that the finally block
// executes whether an exception occurs or not.
//
// Requirements:
// 1. Create a method that performs division of two integers.
// 2. Use a try block for division.
// 3. Handle ArithmeticException using catch.
// 4. Add a finally block that prints "Finally block executed.".
// 5. Test successful division and division by zero.
// 6. Print "Program completed." after try-catch-finally.

public class Question06 {

    static void divide(int numerator, int denominator) {

        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");

        } finally {
            System.out.println("Finally block executed.");
        }
    }

    public static void main(String[] args) {

        divide(10, 2);

        System.out.println("Program completed.");
    }
}

/*
Expected Output:

Case 1:
Result: 5
Finally block executed.
Program completed.

Case 2:
Cannot divide by zero.
Finally block executed.
Program completed.

To test Case 2:
Change divide(10, 2) to divide(10, 0).
*/