package Abstraction.Questions;



// Topic: Multilevel Inheritance Using Abstract Classes

public class Question6 {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.eat();
        dog.walk();
        dog.sound();

    }
}

// Abstract fuction
abstract class Animal {

    abstract void sound();

    void eat() {
        System.out.println("Animal is eating.");
    }
}

abstract class Mammal extends Animal {

    void walk() {
        System.out.println("Mammal is walking.");
    }
}

class Dog extends Mammal {

    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}

/*
Expected Output:

Animal is eating.
Mammal is walking.
Dog barks.
*/