package Topics;

// Topic: Exception Propagation

// Question 5:
// Write a Java program to demonstrate how an exception
// propagates from one method to another until it is handled.
//
// Requirements:
// 1. Create method1(), method2(), and method3().
// 2. Call method2() from method1().
// 3. Call method3() from method2().
// 4. Generate ArithmeticException inside method3().
// 5. Do not handle the exception inside method3() or method2().
// 6. Handle the exception in main() using try-catch.
// 7. Print messages to demonstrate execution flow.

public class Question05 {

    static void method1() {
        System.out.println("Inside method1()");
        method2();
    }

    static void method2() {
        System.out.println("Inside method2()");
        method3();
    }

    static void method3() {
        System.out.println("Inside method3()");

        int result = 10 / 0;
    }

    public static void main(String[] args) {

        try {
            method1();

        } catch (ArithmeticException e) {
            System.out.println(
                "Exception handled in main(): " + e.getMessage()
            );
        }

        System.out.println("Program continues...");
    }
}

/*
Expected Output:

Inside method1()
Inside method2()
Inside method3()
Exception handled in main(): / by zero
Program continues...
*/