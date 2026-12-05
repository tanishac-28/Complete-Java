package Interfaces.Questions;

// Topic: Static Methods in an Interface

public class Question7 {

    public static void main(String[] args) {

        Calculator.add(20, 10);
        Calculator.subtract(20, 10);

    }
}

interface Calculator {

    static void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }

    static void subtract(int a, int b) {
        System.out.println("Subtraction: " + (a - b));
    }

}

/*
Expected Output:

Addition: 30
Subtraction: 10
*/