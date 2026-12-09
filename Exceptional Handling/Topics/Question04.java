package Topics;

// Topic: Custom Unchecked Exception

// Question 4:
// Write a Java program to validate a bank account withdrawal
// using a custom unchecked exception.
//
// Requirements:
// 1. Create InsufficientBalanceException.
// 2. Extend RuntimeException.
// 3. Create withdraw(double balance, double amount).
// 4. Throw the exception if the withdrawal amount exceeds the balance.
// 5. Otherwise, deduct the amount from the balance.
// 6. Handle the exception using try-catch in main().
// 7. Display the remaining balance after a successful withdrawal.

class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Question04 {

    static double withdraw(double balance, double amount) {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient balance for withdrawal."
            );
        }

        return balance - amount;
    }

    public static void main(String[] args) {

        double balance = 5000.0;
        double amount = 2000.0;

        try {
            double remainingBalance = withdraw(balance, amount);

            System.out.println("Withdrawal successful.");
            System.out.println("Remaining Balance: " + remainingBalance);

        } catch (InsufficientBalanceException e) {
            System.out.println(
                "InsufficientBalanceException: " + e.getMessage()
            );
        }
    }
}

/*
Expected Output:

Case 1:
Withdrawal successful.
Remaining Balance: 3000.0

Case 2:
InsufficientBalanceException: Insufficient balance for withdrawal.

To test Case 2:
Change amount = 2000.0 to amount = 6000.0.
*/