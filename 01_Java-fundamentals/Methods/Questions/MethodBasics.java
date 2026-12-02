public class MethodBasics {

    // Method declaration and definition
    static void greet() {
        System.out.println("Hello, Java!");
    }

    // Another method
    static void displayMessage() {
        System.out.println("Welcome to Java Methods");
    }

    // Method calling another method
    static void startProgram() {
        System.out.println("Program Started");

        greet();
        displayMessage();
    }

    public static void main(String[] args) {

        // Calling methods
        greet();

        // Calling the same method again
        greet();

        displayMessage();

        // Calling another method
        startProgram();
    }
}

/*
Expected Output:

Hello, Java!
Hello, Java!
Welcome to Java Methods
Program Started
Hello, Java!
Welcome to Java Methods
*/