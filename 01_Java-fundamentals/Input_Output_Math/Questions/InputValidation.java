import java.util.Scanner;

public class InputValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Validate name input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
        } else {

            // Validate age input
            System.out.print("Enter your age: ");

            if (sc.hasNextInt()) {
                int age = sc.nextInt();

                if (age > 0) {

                    // Validate marks input
                    System.out.print("Enter your marks: ");

                    if (sc.hasNextDouble()) {
                        double marks = sc.nextDouble();

                        if (marks >= 0 && marks <= 100) {

                            // Display validated student details
                            System.out.println("\n----- Student Details -----");
                            System.out.println("Name: " + name);
                            System.out.println("Age: " + age);
                            System.out.println("Marks: " + marks);

                        } else {
                            System.out.println("Marks must be between 0 and 100.");
                        }

                    } else {
                        System.out.println("Please enter valid numeric marks.");
                    }

                } else {
                    System.out.println("Age must be greater than 0.");
                }

            } else {
                System.out.println("Please enter a valid integer for age.");
            }
        }

        sc.close();
    }
}

/*
Expected Output:

Enter your name: Tanisha
Enter your age: 18
Enter your marks: 87.5

----- Student Details -----
Name: Tanisha
Age: 18
Marks: 87.5

Note:
This is one valid-input example.
The program also handles invalid name, age, and marks inputs.
*/