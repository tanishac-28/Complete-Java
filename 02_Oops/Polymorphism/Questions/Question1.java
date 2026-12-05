package Polymorphism.Questions;

// Topic: Compile-Time Polymorphism Using Method Overloading

public class Question1 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        // Calling overloaded methods
        System.out.println("Addition of two numbers: " + calculator.add(10, 20));

        System.out.println("Addition of three numbers: " + calculator.add(10, 20, 30));
    }
}

// Calculator class
class Calculator {

    // Method with two parameters
    int add(int a, int b) {
        return a + b;
    }

    // Overloaded method with three parameters
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

/*
Expected Output:

Addition of two numbers: 30
Addition of three numbers: 60
*/