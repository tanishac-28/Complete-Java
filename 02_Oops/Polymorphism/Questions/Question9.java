package Polymorphism.Questions;

// Topic: Method Overriding with Covariant Return Types

public class Question9 {

    public static void main(String[] args) {

        Animal animal = new Animal();

        System.out.println(animal.getAnimal());

        Dog dog = new Dog();

        System.out.println(dog.getAnimal());

    }
}

class Animal {

    // Parent method returns Animal type
    Animal getAnimal() {
        return new Animal();
    }
}

class Dog extends Animal {

    // Overriding method returns a subtype: Dog
    @Override
    Dog getAnimal() {
        return new Dog();
    }
}

/*
Expected Output:

Animal@<some-hash>
Dog@<some-hash>

Note:
The hash values will vary between executions.
Dog is a subclass of Animal, so returning Dog
instead of Animal is allowed.

This is called a covariant return type.
*/