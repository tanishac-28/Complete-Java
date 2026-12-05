package Inheritance.Questions;

// Topic: Access Modifiers in Inheritance

public class Question14 {

    public static void main(String[] args) {

        // Creating an object of the child class
        Child child = new Child();

        // Accessing public variable
        System.out.println("Public: " + child.publicVariable);

        // Accessing protected variable through child method
        child.displayProtected();

        // Accessing default variable
        System.out.println("Default: " + child.defaultVariable);

        // Accessing private variable through parent getter
        System.out.println("Private: " + child.getPrivateVariable());
    }
}

// Parent class
class Parent {

    public String publicVariable = "Public Variable";

    protected String protectedVariable = "Protected Variable";

    String defaultVariable = "Default Variable";

    private String privateVariable = "Private Variable";

    // Getter method to access private variable
    public String getPrivateVariable() {
        return privateVariable;
    }
}

// Child class
class Child extends Parent {

    void displayProtected() {
        System.out.println("Protected: " + protectedVariable);
    }
}

/*
Expected Output:

Public: Public Variable
Protected: Protected Variable
Default: Default Variable
Private: Private Variable
*/