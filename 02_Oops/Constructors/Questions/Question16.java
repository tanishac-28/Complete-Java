package Constructors.Questions;

// Topic: Constructor Chaining in Inheritance

class Grandparent {

    Grandparent() {
        System.out.println("Grandparent constructor called.");
    }
}

class Parent extends Grandparent {

    Parent() {
        System.out.println("Parent constructor called.");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child constructor called.");
    }
}

public class Question16 {

    public static void main(String[] args) {

        Child child = new Child();
    }
}

/*
Expected Output:

Grandparent constructor called.
Parent constructor called.
Child constructor called.
*/