// Topic: Demonstrating Runtime Polymorphism Using Object References

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Question18 {

    public static void main(String[] args) {

        // Object reference of Object class.
        Object obj1 = new Dog();
        Object obj2 = new Cat();

        // Downcasting Object references to Animal references.
        Animal animal1 = (Animal) obj1;
        Animal animal2 = (Animal) obj2;

        // Runtime polymorphism: Methods are selected based on actual objects.
        animal1.sound();
        animal2.sound();

    }
}

/*
Expected Output:

Dog barks
Cat meows
*/