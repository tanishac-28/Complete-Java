package Polymorphism.Questions;

// Topic: Method Overloading Using Different Data Types

public class Question3 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println("Integer addition: " + calculator.add(10, 20));

        System.out.println("Double addition: " + calculator.add(10.5, 20.5));

        System.out.println("Float addition: " + calculator.add(5.5f, 4.5f));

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

    // Overloaded method with float parameters
    float add(float a, float b) {
        return a + b;
    }
}

/*
Expected Output:

Integer addition: 30
Double addition: 31.0
Float addition: 10.0
*/