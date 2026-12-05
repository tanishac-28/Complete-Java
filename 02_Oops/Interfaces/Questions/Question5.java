package Interfaces.Questions;

// Topic: Implementing One Interface Using Multiple Classes

public class Question5 {

    public static void main(String[] args) {

        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.sound();
        cat.sound();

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