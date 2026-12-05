package Interfaces.Questions;

// Topic: Creating and Implementing a Functional Interface

public class Question12 {

    public static void main(String[] args) {

        Greeting greeting = new WelcomeMessage();

        greeting.sayHello();

    }
}

// Functional Interface: Contains exactly one abstract method.
@FunctionalInterface
interface Greeting {

    void sayHello();

}

class WelcomeMessage implements Greeting {

    @Override
    public void sayHello() {
        System.out.println("Hello! Welcome to Java.");
    }

}

/*
Expected Output:

Hello! Welcome to Java.
*/