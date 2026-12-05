package Inheritance.Questions;

// Topic: Hierarchical Inheritance Using a Parent Class and Multiple Child Classes

public class Question4 {

    public static void main(String[] args) {

        // Creating objects of both child classes
        Dog dog = new Dog();
        Cat cat = new Cat();

        // Calling the inherited parent method
        dog.eat();
        cat.eat();

        // Calling individual child methods
        dog.bark();
        cat.meow();
    }
}

// Parent class
class Animal {

    void eat() {
        System.out.println("Animal is eating.");
    }
}

// First child class
class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking.");
    }
}

// Second child class
class Cat extends Animal {

    void meow() {
        System.out.println("Cat is meowing.");
    }
}

/*
Expected Output:

Animal is eating.
Animal is eating.
Dog is barking.
Cat is meowing.
*/