package Encapsulation.Questions;

// Topic: Encapsulation Using Validation for User Registration Details

public class Question17 {

    public static void main(String[] args) {

        User user = new User();

        // Setting valid registration details
        user.setName("Tanisha");
        user.setEmail("tanisha@gmail.com");
        user.setAge(18);

        System.out.println("\nRegistered User Details:");
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Age: " + user.getAge());

        // Attempting to set invalid details
        user.setEmail("tanisha123");
        user.setAge(15);

        System.out.println("\nAfter Invalid Updates:");
        System.out.println("Email: " + user.getEmail());
        System.out.println("Age: " + user.getAge());
    }
}

class User {

    private String name;
    private String email;
    private int age;

    // Setter: Sets the user's name after validation
    public void setName(String name) {

        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
            System.out.println("Name updated successfully.");
        } else {
            System.out.println("Invalid name.");
        }
    }

    // Getter: Retrieves the user's name
    public String getName() {
        return name;
    }

    // Setter: Sets the user's email after basic validation
    public void setEmail(String email) {

        if (email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            this.email = email;
            System.out.println("Email updated successfully.");
        } else {
            System.out.println("Invalid email address.");
        }
    }

    // Getter: Retrieves the user's email
    public String getEmail() {
        return email;
    }

    // Setter: Sets the user's age after validation
    public void setAge(int age) {

        if (age >= 18 && age <= 100) {
            this.age = age;
            System.out.println("Age updated successfully.");
        } else {
            System.out.println("Invalid age. Age must be between 18 and 100.");
        }
    }

    // Getter: Retrieves the user's age
    public int getAge() {
        return age;
    }
}

/*
Expected Output:

Name updated successfully.
Email updated successfully.
Age updated successfully.

Registered User Details:
Name: Tanisha
Email: tanisha@gmail.com
Age: 18
Invalid email address.
Invalid age. Age must be between 18 and 100.

After Invalid Updates:
Email: tanisha@gmail.com
Age: 18
*/