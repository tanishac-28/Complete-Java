package Abstraction.Questions;

// Topic: Runtime Polymorphism Using an Abstract Class

public class Question9 {

    public static void main(String[] args) {

        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();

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

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows.");
    }
}

/*
Expected Output:

Dog barks.
Cat meows.
*/