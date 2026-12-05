package Inheritance.Questions;

// Topic: Runtime Polymorphism Using Method Overriding

public class Question11 {

    public static void main(String[] args) {

        // Parent class reference pointing to child class object
        Animal animal = new Dog();

        // Method call resolved at runtime
        animal.makeSound();

        // Another child class object
        animal = new Cat();

        // Method call resolved at runtime
        animal.makeSound();
    }
}

// Parent class
class Animal {

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

// First child class
class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}

// Second child class
class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat meows.");
    }
}

/*
Expected Output:

Dog barks.
Cat meows.
*/