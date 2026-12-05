package Inheritance.Questions;

// Topic: Comparing Inheritance and Composition

public class Question18 {

    public static void main(String[] args) {

        // Inheritance example
        Car car = new Car();

        System.out.println("Inheritance Example:");
        car.start();
        car.drive();

        // Composition example
        Computer computer = new Computer();

        System.out.println("\nComposition Example:");
        computer.startComputer();
    }
}

// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting.");
    }
}

// Inheritance: Car IS-A Vehicle
class Car extends Vehicle {

    void drive() {
        System.out.println("Car is driving.");
    }
}

// Separate component class
class Processor {

    void process() {
        System.out.println("Processor is processing data.");
    }
}

// Composition: Computer HAS-A Processor
class Computer {

    // Computer contains a Processor object
    private Processor processor = new Processor();

    void startComputer() {
        processor.process();
        System.out.println("Computer is running.");
    }
}

/*
Expected Output:

Inheritance Example:
Vehicle is starting.
Car is driving.

Composition Example:
Processor is processing data.
Computer is running.
*/