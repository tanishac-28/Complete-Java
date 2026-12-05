package Encapsulation.Questions;

// Topic: Encapsulation Using Write-Only Properties and Setter Methods

public class Question10 {

    public static void main(String[] args) {

        User user = new User();

        // Setting the password using setter method
        user.setPassword("Tanisha@123");

        // Password cannot be accessed directly
        // System.out.println(user.password); // Compilation error
    }
}

class User {

    private String password;

    // Setter: Used to set or modify the password
    public void setPassword(String password) {

        if (password != null && !password.isEmpty()) {
            this.password = password;
            System.out.println("Password set successfully.");
        } else {
            System.out.println("Invalid password.");
        }
    }
}

/*
Expected Output:

Password set successfully.
*/