package Polymorphism.Questions;

// Topic: Dynamic Method Dispatch

public class Question10 {

    public static void main(String[] args) {

        // Parent reference holding a Child object
        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();

        animal = new Lion();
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

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows.");
    }
}

class Lion extends Animal {

    @Override
    void sound() {
        System.out.println("Lion roars.");
    }
}

/*
Expected Output:

Dog barks.
Cat meows.
Lion roars.
*/