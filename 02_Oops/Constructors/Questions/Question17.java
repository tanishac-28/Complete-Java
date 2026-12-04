package Constructors.Questions;


// Topic: Singleton Class Using a Private Constructor

class Singleton {

    // Static variable to store the single object
    private static Singleton instance;

    // Private constructor prevents external object creation
    private Singleton() {
        System.out.println("Singleton object created.");
    }

    // Static method to provide access to the single object
    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }

    void displayMessage() {
        System.out.println("Singleton instance accessed.");
    }
}

public class Question17 {

    public static void main(String[] args) {

        Singleton object1 = Singleton.getInstance();

        Singleton object2 = Singleton.getInstance();

        object1.displayMessage();

        // Checking whether both references point to the same object
        System.out.println("Are both objects same? " + (object1 == object2));
    }
}

/*
Expected Output:

Singleton object created.
Singleton instance accessed.
Are both objects same? true
*/