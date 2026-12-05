package Interfaces.Questions;

// Topic: Creating and Implementing a Simple Interface

public class Question1 {

    public static void main(String[] args) {

        Animal animal = new Dog();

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

/*
Expected Output:

Dog barks.
*/