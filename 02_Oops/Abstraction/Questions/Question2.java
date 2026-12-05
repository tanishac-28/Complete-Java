package Abstraction.Questions;

// Topic: Abstract Class with Abstract and Concrete Methods

public class Question2 {

    public static void main(String[] args) {

        Car car = new Car();

        car.start();
        car.stop();

    }
}

abstract class Vehicle {

    // Abstract method
    abstract void start();

    // Concrete method
    void stop() {
        System.out.println("Vehicle stopped.");
    }
}

class Car extends Vehicle {

    // Implementing the abstract method
    @Override
    void start() {
        System.out.println("Car started.");
    }
}

/*
Expected Output:

Car started.
Vehicle stopped.
*/