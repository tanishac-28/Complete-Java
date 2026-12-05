package Interfaces.Questions;

// Topic: Interface with Multiple Abstract Methods

public class Question2 {

    public static void main(String[] args) {

        Calculator calculator = new BasicCalculator();

        calculator.add();
        calculator.subtract();

    }
}

interface Calculator {

    void add();

    void subtract();

}

class BasicCalculator implements Calculator {

    @Override
    public void add() {
        int a = 20;
        int b = 10;

        System.out.println("Addition: " + (a + b));
    }

    @Override
    public void subtract() {
        int a = 20;
        int b = 10;

        System.out.println("Subtraction: " + (a - b));
    }

}

/*
Expected Output:

Addition: 30
Subtraction: 10
*/