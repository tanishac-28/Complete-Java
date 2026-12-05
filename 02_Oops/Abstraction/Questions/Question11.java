package Abstraction.Questions;

// Topic: Instance Variables and Constructors in an Abstract Class

public class Question11 {

    public static void main(String[] args) {

        Car car = new Car("Toyota", 2025);

        car.displayDetails();
        car.start();

    }
}

abstract class Vehicle {

    String brand;
    int year;

    // Constructor of abstract class
    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Concrete method
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    // Abstract method
    abstract void start();

}

class Car extends Vehicle {

    Car(String brand, int year) {
        super(brand, year);
    }

    @Override
    void start() {
        System.out.println("Car starts with an ignition key.");
    }
}

/*
Expected Output:

Brand: Toyota
Year: 2025
Car starts with an ignition key.
*/