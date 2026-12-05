package Inheritance.Questions;

// Topic: Method Overriding in Inheritance

public class Question10 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Dog dog = new Dog();

        // Calling the overridden method
        dog.makeSound();
    }
}

// Parent class
class Animal {

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

// Child class overriding the parent method
class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}

/*
Expected Output:

Dog barks.
*/