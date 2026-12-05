package Polymorphism.Questions;

// Topic: Covariant Return Types

public class Question15 {

    public static void main(String[] args) {

        Animal animal = new Animal();

        Animal result1 = animal.getAnimal();
        System.out.println("Parent method returned: " + result1.getClass().getSimpleName());

        Dog dog = new Dog();

        Dog result2 = dog.getAnimal();
        System.out.println("Child method returned: " + result2.getClass().getSimpleName());

    }
}

class Animal {

    Animal getAnimal() {
        return new Animal();
    }
}

class Dog extends Animal {

    // Returning Dog instead of Animal is allowed
    @Override
    Dog getAnimal() {
        return new Dog();
    }
}

/*
Expected Output:

Parent method returned: Animal
Child method returned: Dog

Note:
A child class can override a parent method
with a more specific return type.

This is called a covariant return type.
*/