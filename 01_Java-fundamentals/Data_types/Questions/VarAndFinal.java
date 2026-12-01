public class VarAndFinal {
    public static void main(String[] args) {

        // Example 1: var with different data types
        var age = 18;       // Automatically inferred as int
        var name = "Java";  // Automatically inferred as String
        var salary = 45000.50; // Automatically inferred as double

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);

        // Example 2: var with calculations
        var a = 10;
        var b = 20;
        var sum = a + b;

        System.out.println("Sum: " + sum);

        // Example 3: final variable
        // Its value cannot be reassigned.
        final int MAX_AGE = 100;

        System.out.println("Maximum Age: " + MAX_AGE);

        // Example 4: final String
        final String LANGUAGE = "Java";

        System.out.println("Language: " + LANGUAGE);

        // Example 5: final reference with mutable object
        // Reference stays the same, but object content can change.
        final StringBuilder message = new StringBuilder("Hello");

        message.append(" Java");

        System.out.println("Message: " + message);
    }
}

/*
Expected Output:

Age: 18
Name: Java
Salary: 45000.5
Sum: 30
Maximum Age: 100
Language: Java
Message: Hello Java
*/