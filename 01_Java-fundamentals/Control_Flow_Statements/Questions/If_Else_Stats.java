public class If_Else_Stats {

    public static void main(String[] args) {

        // 1. if Statement
        int age = 20;

        if (age >= 18) {
            System.out.println("Eligible to vote");
        }

        // 2. if-else Statement
        int number = 7;

        if (number % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }

        // 3. else-if Ladder
        int marks = 85;

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }

        // 4. Nested if Statement
        int studentAge = 22;
        boolean hasLicense = true;

        if (studentAge >= 18) {

            if (hasLicense) {
                System.out.println("Can drive");
            }
        }
    }
}

/*
Expected Output:

Eligible to vote
Odd Number
Grade B
Can drive
*/