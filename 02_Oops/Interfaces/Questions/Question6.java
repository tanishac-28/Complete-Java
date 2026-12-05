package Interfaces.Questions;

// Topic: Default Methods in an Interface

public class Question6 {

    public static void main(String[] args) {

        Vehicle car = new Car();

        car.start();
        car.stop();

    }
}

interface Vehicle {

    // Abstract method
    void start();

    // Default method
    default void stop() {
        System.out.println("Vehicle is stopping.");
    }

}

class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car is starting.");
    }

}

/*
Expected Output:

Car is starting.
Vehicle is stopping.
*/