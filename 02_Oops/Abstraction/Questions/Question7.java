package Abstraction.Questions;

// Topic: Implementing Multiple Abstract Methods

public class Question7 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        calculator.add();
        calculator.subtract();
        calculator.multiply();

    }
}

abstract class MathOperations {

    abstract void add();

    abstract void subtract();

    abstract void multiply();

}

class Calculator extends MathOperations {

    @Override
    void add() {

        int result = 10 + 5;

        System.out.println("Addition: " + result);
    }

    @Override
    void subtract() {

        int result = 10 - 5;

        System.out.println("Subtraction: " + result);
    }

    @Override
    void multiply() {

        int result = 10 * 5;

        System.out.println("Multiplication: " + result);
    }
}

/*
Expected Output:

Addition: 15
Subtraction: 5
Multiplication: 50
*/