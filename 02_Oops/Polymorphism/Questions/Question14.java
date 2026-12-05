package Polymorphism.Questions;

// Topic: Static Method Hiding vs Method Overriding

public class Question14 {

    public static void main(String[] args) {

        Parent parent = new Child();

        // Static method: resolved using reference type
        parent.display();

        // Instance method: resolved using actual object type
        parent.show();

        Child child = new Child();

        child.display();
        child.show();
    }
}

class Parent {

    static void display() {
        System.out.println("Static method of Parent");
    }

    void show() {
        System.out.println("Instance method of Parent");
    }
}

class Child extends Parent {

    // Static method hiding
    static void display() {
        System.out.println("Static method of Child");
    }

    // Instance method overriding
    @Override
    void show() {
        System.out.println("Instance method of Child");
    }
}

/*
Expected Output:

Static method of Parent
Instance method of Child
Static method of Child
Instance method of Child

Note:
Static methods are hidden, not overridden.
Instance methods can be overridden.
*/