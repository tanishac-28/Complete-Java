package Polymorphism.Questions;

// Topic: Polymorphism Using an Animal Class

public class Question12 {

    public static void main(String[] args) {

        Animal[] animals = {
            new Dog(),
            new Cat(),
            new Cow()
        };

        // Same method call behaves differently for each object
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}

class Animal {

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat meows.");
    }
}

class Cow extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cow moos.");
    }
}

/*
Expected Output:

Dog barks.
Cat meows.
Cow moos.
*/