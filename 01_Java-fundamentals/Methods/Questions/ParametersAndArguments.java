public class ParametersAndArguments {

    // Method with two integer parameters
    static void add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }

    // Method with a String parameter
    static void greet(String name) {
        System.out.println("Hello, " + name);
    }

    // Method with different parameter types
    static void studentDetails(String name, int age, double marks) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }

    // Method with multiple arguments
    static void multiply(int a, int b, int c) {
        System.out.println("Product: " + (a * b * c));
    }

    public static void main(String[] args) {

        // Passing arguments
        add(10, 20);

        greet("Tanisha");

        studentDetails("Rahul", 20, 85.5);

        multiply(2, 3, 4);
    }
}

/*
Expected Output:

Sum: 30
Hello, Tanisha
Name: Rahul
Age: 20
Marks: 85.5
Product: 24
*/