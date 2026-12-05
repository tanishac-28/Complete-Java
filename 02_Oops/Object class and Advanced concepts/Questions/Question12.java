// Topic: Demonstrating Object Type Casting

class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Question12 {

    public static void main(String[] args) {

        // Upcasting: Converting child object reference into parent reference.
        Animal animal = new Dog();

        animal.eat();

        // Downcasting: Converting parent reference back into child reference.
        Dog dog = (Dog) animal;

        dog.eat();
        dog.bark();

        System.out.println("Downcasting successful");

    }
}

/*
Expected Output:

Animal is eating
Animal is eating
Dog is barking
Downcasting successful
*/