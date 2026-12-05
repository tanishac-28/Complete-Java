package Inheritance.Questions;

// Topic: Single Inheritance Using Vehicle and Car Classes

public class Question2 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Car car = new Car();

        // Calling the inherited parent class method
        car.start();

        // Calling the child class method
        car.drive();
    }
}

// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting.");
    }
}

// Child class inheriting Vehicle
class Car extends Vehicle {

    void drive() {
        System.out.println("Car is driving.");
    }
}

/*
Expected Output:

Vehicle is starting.
Car is driving.
*/