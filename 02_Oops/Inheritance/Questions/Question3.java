package Inheritance.Questions;

// Topic: Multilevel Inheritance Using Three Classes

public class Question3 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Dog dog = new Dog();

        // Calling methods from all three levels
        dog.eat();
        dog.walk();
        dog.bark();
    }
}

// Grandparent class
class Animal {

    void eat() {
        System.out.println("Animal is eating.");
    }
}

// Parent class inheriting Animal
class Mammal extends Animal {

    void walk() {
        System.out.println("Mammal is walking.");
    }
}

// Child class inheriting Mammal
class Dog extends Mammal {

    void bark() {
        System.out.println("Dog is barking.");
    }
}

/*
Expected Output:

Animal is eating.
Mammal is walking.
Dog is barking.
*/