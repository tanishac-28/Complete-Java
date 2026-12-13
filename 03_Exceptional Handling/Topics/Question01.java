package Topics;

// Topic: Handle ArithmeticException Using try-catch

// Question 1:
// Write a Java program to divide two integers and handle
// ArithmeticException when the denominator is zero.
//
// Requirements:
// 1. Declare two integer variables: numerator and denominator.
// 2. Perform division inside a try block.
// 3. Catch ArithmeticException.
// 4. Print a meaningful error message.
// 5. Print "Program continues..." after exception handling.

public class Question01 {

    public static void main(String[] args) {

        int numerator = 10;
        int denominator = 2;

        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        System.out.println("Program continues...");
    }
}

/*
Expected Output:

Case 1:
Result: 5
Program continues...

Case 2:
Cannot divide by zero.
Program continues...

To test Case 2, change denominator = 2 to denominator = 0.
*/