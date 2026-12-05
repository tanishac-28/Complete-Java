package Abstraction.Questions;


// Topic: Constructors in an Abstract Class

public class Question4 {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.sound();

    }
}

abstract class Animal {

    // Constructor of abstract class
    Animal() {
        System.out.println("Animal constructor called.");
    }

    abstract void sound();

}

class Dog extends Animal {

    Dog() {
        System.out.println("Dog constructor called.");
    }

    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}

/*
Expected Output:

Animal constructor called.
Dog constructor called.
Dog barks.
*/