package Topics;

// Topic: Exception Handling with ExecutorService and Future
// Question 11:
// Demonstrate exception handling when a task executed
// by ExecutorService throws an exception.
//
// Requirements:
// 1. Create an ExecutorService.
// 2. Submit a task using submit().
// 3. Generate ArithmeticException inside the task.
// 4. Store the result in a Future.
// 5. Handle ExecutionException.
// 6. Display the original cause.
// 7. Shut down ExecutorService.

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;

public class Question11 {
    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newSingleThreadExecutor();

        try {
            Future<Integer> future = executor.submit(() -> {
                int denominator = 0;
                int result = 10 / denominator;
                return result;
            });

            try {
                future.get();

            } catch (ExecutionException e) {
                Throwable cause = e.getCause();

                System.out.println(
                    "Exception Type: " +
                    cause.getClass().getSimpleName()
                );

                System.out.println(
                    "Exception Message: " + cause.getMessage()
                );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Task was interrupted.");
            }

        } finally {
            executor.shutdown();
            System.out.println("ExecutorService shut down.");
        }
    }
}

/*
Expected Output:
Exception Type: ArithmeticException
Exception Message: / by zero
ExecutorService shut down.
*/