package Topics;

// Topic: Exception Chaining
// Question 9:
// Write a Java program to demonstrate exception chaining
// by wrapping an existing exception inside a custom exception.
//
// Requirements:
// 1. Create a custom exception named DataProcessingException.
// 2. Extend the Exception class.
// 3. Create a constructor accepting a message and Throwable cause.
// 4. Create a method named processData().
// 5. Generate ArithmeticException inside processData().
// 6. Catch the original exception.
// 7. Wrap it inside DataProcessingException.
// 8. Handle the custom exception in main().
// 9. Use getCause() to display the original exception.

class DataProcessingException extends Exception {

    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class Question09 {

    static void processData() throws DataProcessingException {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {

            throw new DataProcessingException(
                "Data processing failed.", e
            );
        }
    }

    public static void main(String[] args) {

        try {
            processData();

        } catch (DataProcessingException e) {

            System.out.println("Exception: " + e.getMessage());

            System.out.println(
                "Original Cause: " + e.getCause().getMessage()
            );
        }
    }
}

/*
Expected Output:
Exception: Data processing failed.
Original Cause: / by zero
*/