package Polymorphism.Questions;

// Topic: Method Overloading with Different Numbers of Parameters

public class Question2 {

    public static void main(String[] args) {

        Greeting greeting = new Greeting();

        greeting.display();
        greeting.display("Tanisha");
        greeting.display("Tanisha", "Good Morning");

    }
}

class Greeting {

    // Method with no parameters
    void display() {
        System.out.println("Hello!");
    }

    // Overloaded method with one parameter
    void display(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // Overloaded method with two parameters
    void display(String name, String message) {
        System.out.println(message + ", " + name + "!");
    }
}

/*
Expected Output:

Hello!
Hello, Tanisha!
Good Morning, Tanisha!
*/