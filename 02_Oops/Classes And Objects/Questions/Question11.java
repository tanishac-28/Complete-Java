// Topic: Class Attributes and Behaviors

class Car {

    // Attributes (Instance Variables).
    String brand;
    String color;
    int speed;

    // Behavior (Instance Method).
    void start() {
        System.out.println(brand + " car is starting.");
    }

    void accelerate() {
        speed = speed + 20;
        System.out.println("Current Speed: " + speed + " km/h");
    }

    void stop() {
        speed = 0;
        System.out.println(brand + " car has stopped.");
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed + " km/h");
    }
}

public class Question11 {

    public static void main(String[] args) {

        // Creating a Car object.
        Car car1 = new Car();

        // Assigning values to attributes.
        car1.brand = "BMW";
        car1.color = "Black";
        car1.speed = 0;

        // Calling behaviors.
        car1.start();
        car1.accelerate();
        car1.accelerate();

        System.out.println();

        car1.displayDetails();

        car1.stop();
    }
}

/*
Expected Output:

BMW car is starting.
Current Speed: 20 km/h
Current Speed: 40 km/h

Brand: BMW
Color: Black
Speed: 40 km/h
BMW car has stopped.
*/