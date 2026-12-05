package Abstraction.Questions;

// Topic: Abstract Class Cannot Be Instantiated

public class Question3 {

    public static void main(String[] args) {

        // Creating an abstract class reference
        Animal animal;

        // Creating a child class object
        animal = new Dog();

        animal.sound();

        // Animal obj = new Animal();
        // Compilation error: Abstract class cannot be instantiated.

    }
}

abstract class Animal {

    abstract void sound();

}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}

/*
Expected Output:

Dog barks.

Note:
An abstract class cannot be instantiated directly.
However, its reference can hold an object of a concrete child class.
*/