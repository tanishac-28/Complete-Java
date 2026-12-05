package Interfaces.Questions;

// Topic: Runtime Polymorphism Using an Interface

public class Question11 {

    public static void main(String[] args) {

        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();

    }
}

interface Animal {

    void sound();

}

class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks.");
    }

}

class Cat implements Animal {

    @Override
    public void sound() {
        System.out.println("Cat meows.");
    }

}

/*
Expected Output:

Dog barks.
Cat meows.
*/