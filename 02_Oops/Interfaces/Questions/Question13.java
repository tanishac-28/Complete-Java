package Interfaces.Questions;

// Topic: Lambda Expression Using a Functional Interface

public class Question13 {

    public static void main(String[] args) {

        Greeting greeting = () -> {
            System.out.println("Hello! Welcome to Java.");
        };

        greeting.sayHello();

    }
}

@FunctionalInterface
interface Greeting {

    void sayHello();

}

/*
Expected Output:

Hello! Welcome to Java.
*/