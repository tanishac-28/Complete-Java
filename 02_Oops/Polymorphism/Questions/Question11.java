package Polymorphism.Questions;

// Topic: Runtime Polymorphism Using Upcasting

public class Question11 {

    public static void main(String[] args) {

        // Upcasting: Child object assigned to Parent reference
        Animal animal = new Dog();

        // Calls the overridden Dog method at runtime
        animal.sound();

    }
}

class Animal {

    void sound() {
        System.out.println("Animal makes a sound.");
    }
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
*/