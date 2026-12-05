package Polymorphism.Questions;

// Topic: Method Overloading with Type Promotion

public class Question6 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        // int arguments call the int method
        System.out.println("Integer result: " + calculator.add(10, 20));

        // char arguments are promoted to int
        System.out.println("Character result: " + calculator.add('A', 'B'));

        // byte arguments are promoted to int
        byte a = 10;
        byte b = 20;

        System.out.println("Byte result: " + calculator.add(a, b));

    }
}

class Calculator {

    // Method with int parameters
    int add(int a, int b) {
        return a + b;
    }

    // Overloaded method with double parameters
    double add(double a, double b) {
        return a + b;
    }
}

/*
Expected Output:

Integer result: 30
Character result: 131
Byte result: 30
*/