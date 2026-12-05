package Abstraction.Questions;

// Topic: Real-World Vehicle Abstraction

public class Question8 {

    public static void main(String[] args) {

        Vehicle car = new Car();
        Vehicle bike = new Bike();

        car.start();
        car.stop();

        bike.start();
        bike.stop();

    }
}

abstract class Vehicle {

    // Abstract methods
    abstract void start();

    abstract void stop();

}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts using an ignition key.");
    }

    @Override
    void stop() {
        System.out.println("Car stops using brakes.");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts using a self-start button.");
    }

    @Override
    void stop() {
        System.out.println("Bike stops using hand brakes.");
    }
}

/*
Expected Output:

Car starts using an ignition key.
Car stops using brakes.
Bike starts using a self-start button.
Bike stops using hand brakes.
*/