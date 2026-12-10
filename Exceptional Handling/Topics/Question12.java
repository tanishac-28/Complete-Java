package Topics; 
// Topic: Uncaught Exception Handling in a Thread
// Question 12:
// Demonstrate how UncaughtExceptionHandler handles
// an exception thrown by a thread.
//
// Requirements:
// 1. Create a thread using Thread class.
// 2. Set an UncaughtExceptionHandler.
// 3. Generate ArithmeticException inside the thread.
// 4. Override uncaughtException().
// 5. Display exception type and message.
// 6. Start the thread.

public class Question12 {
    public static void main(String[] args) {

        Thread thread = new Thread(() -> {
            int denominator = 0;
            int result = 10 / denominator;
        });

        thread.setUncaughtExceptionHandler((t, e) -> {
            System.out.println(
                "Exception Type: " +
                e.getClass().getSimpleName()
            );

            System.out.println(
                "Exception Message: " + e.getMessage()
            );
        });

        thread.start();
    }
}

/*
Expected Output:
Exception Type: ArithmeticException
Exception Message: / by zero
*/