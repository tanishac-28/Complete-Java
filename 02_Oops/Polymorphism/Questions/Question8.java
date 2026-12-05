package Polymorphism.Questions;

// Topic: Method Overloading Ambiguity

public class Question8 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        // Both methods are equally suitable for null.
        // Uncommenting the line below will cause a compilation error.

        // calculator.display(null);

        calculator.display("Java");

    }
}

class Calculator {

    // Method accepting String
    void display(String value) {
        System.out.println("String method called: " + value);
    }

    // Overloaded method accepting Integer
    void display(Integer value) {
        System.out.println("Integer method called: " + value);
    }
}

/*
Expected Output:

String method called: Java

Note:
Calling calculator.display(null) causes a compilation error
because String and Integer are unrelated reference types.
The compiler cannot decide which overloaded method to call.
*/