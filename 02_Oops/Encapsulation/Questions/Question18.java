package Encapsulation.Questions;

// Topic: Encapsulation Using Data Consistency and Validation

public class Question18 {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Tanisha", 10000);

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: " + account.getBalance());

        // Depositing a valid amount
        account.deposit(5000);

        // Withdrawing a valid amount
        account.withdraw(3000);

        // Attempting to withdraw more than the available balance
        account.withdraw(20000);

        // Attempting to deposit a negative amount
        account.deposit(-500);

        // Displaying final account details
        System.out.println("\nFinal Account Details:");
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Final Balance: " + account.getBalance());
    }
}

class BankAccount {

    private String accountHolder;
    private double balance;

    // Constructor: Initializes account details with valid values
    public BankAccount(String accountHolder, double balance) {

        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            this.accountHolder = "Unknown";
        }

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Getter: Retrieves the account holder's name
    public String getAccountHolder() {
        return accountHolder;
    }

    // Getter: Retrieves the current account balance
    public double getBalance() {
        return balance;
    }

    // Deposit: Adds money only when the amount is positive
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit. Amount must be positive.");
        }
    }

    // Withdrawal: Deducts money only when sufficient balance is available
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Transaction denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }
}

/*
Expected Output:

Account Holder: Tanisha
Initial Balance: 10000.0
Deposit successful.
Withdrawal successful.
Insufficient balance. Transaction denied.
Invalid deposit. Amount must be positive.

Final Account Details:
Account Holder: Tanisha
Final Balance: 12000.0
*/