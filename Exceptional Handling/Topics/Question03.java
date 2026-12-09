package Topics;


// Topic: Custom Checked Exception

// Question 3:
// Write a Java program to validate a user's age using
// a custom checked exception.
//
// Requirements:
// 1. Create a custom exception class named InvalidAgeException.
// 2. Extend the Exception class.
// 3. Create a method validateAge(int age).
// 4. If age is less than 18, throw InvalidAgeException.
// 5. Use throws in the method declaration.
// 6. Handle the exception using try-catch in main().
// 7. Print appropriate messages for valid and invalid ages.

class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

public class Question03 {

    static void validateAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("Age is valid. Eligible to vote.");
    }

    public static void main(String[] args) {

        int age = 16;

        try {
            validateAge(age);

        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        }
    }
}

/*
Expected Output:

Case 1:
Age is valid. Eligible to vote.

Case 2:
InvalidAgeException: Age must be 18 or above.

To test Case 1:
Change age = 16 to age = 20.

To test Case 2:
Keep age = 16.
*/