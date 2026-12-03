import java.util.Scanner;

public class MathOperations {

    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Take two numbers as input
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Perform mathematical operations
        System.out.println("\n----- Mathematical Operations -----");

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));

        // Check division by zero
        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
            System.out.println("Remainder: " + (num1 % num2));
        } else {
            System.out.println("Division: Not possible (division by zero)");
            System.out.println("Remainder: Not possible (division by zero)");
        }

        sc.close();
    }
}

/*
Expected Output:

Enter first number: 20
Enter second number: 5

----- Mathematical Operations -----
Addition: 25.0
Subtraction: 15.0
Multiplication: 100.0
Division: 4.0
Remainder: 0.0
*/