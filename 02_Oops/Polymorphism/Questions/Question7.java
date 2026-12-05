package Polymorphism.Questions;

// Topic: Method Overloading Using Varargs

public class Question7 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println("Sum of two numbers: " + calculator.add(10, 20));

        System.out.println("Sum of multiple numbers: " + calculator.add(10, 20, 30, 40));

    }
}

class Calculator {

    // Method with two fixed parameters
    int add(int a, int b) {
        return a + b;
    }

    // Overloaded method using varargs
    int add(int... numbers) {

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}

/*
Expected Output:

Sum of two numbers: 30
Sum of multiple numbers: 100
*/