package Topics;

// Topic: Suppressed Exceptions
// Question 8:
// Write a Java program to demonstrate how Java handles exceptions
// thrown from both the try block and a resource's close() method.
//
// Requirements:
// 1. Create a custom resource class named MyResource.
// 2. Implement AutoCloseable.
// 3. Override close() and throw IOException.
// 4. Use try-with-resources.
// 5. Throw ArithmeticException inside the try block.
// 6. Catch the primary exception.
// 7. Use getSuppressed() to display the suppressed exception.

import java.io.IOException;

class MyResource implements AutoCloseable {

    @Override
    public void close() throws IOException {
        throw new IOException("Resource closing failed.");
    }
}

public class Question08 {

    public static void main(String[] args) throws IOException {

        try (MyResource resource = new MyResource()) {

            int result = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Primary Exception: " + e.getMessage());

            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println(
                    "Suppressed Exception: " + suppressed.getMessage()
                );
            }
        }
    }
}

/*
Expected Output:
Primary Exception: / by zero
Suppressed Exception: Resource closing failed.
*/