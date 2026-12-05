package Polymorphism.Questions;

// Topic: Runtime Polymorphism Using Method Overriding

public class Question4 {

    public static void main(String[] args) {

        Animal animal = new Animal();

        animal.sound();

        Dog dog = new Dog();

        dog.sound();

    }
}

class Animal {

    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {

    // Overriding the parent class method
    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}

/*
Expected Output:

Animal makes a sound.
Dog barks.
*/