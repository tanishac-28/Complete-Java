package Inheritance.Questions;

// Topic: Dynamic Method Dispatch in Inheritance

public class Question15 {

    public static void main(String[] args) {

        // Parent class reference pointing to Dog object
        Animal animal = new Dog();

        // Runtime decides which overridden method to execute
        animal.makeSound();

        // Parent reference now points to Cat object
        animal = new Cat();

        // Runtime decides which overridden method to execute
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