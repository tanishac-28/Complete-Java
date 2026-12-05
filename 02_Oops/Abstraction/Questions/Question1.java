package Abstraction.Questions;

// Topic: Abstract Class with One Abstract Method

public class Question1 {

    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.sound();

    }
}

// Abstract function
abstract class Animal {

    // Abstract method
    abstract void sound();

}

class Dog extends Animal {

    // Implementing the abstract method
    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}

/*
Expected Output:

Dog barks.
*/